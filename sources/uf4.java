// default package

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class uf4 extends zg0 {
    public static Pattern J;
    public static volatile wr3 K = new wr3("fileUploadQueue");
    public static SparseArray L = null;
    public static final uf4[] M = new uf4[4];
    public static final mf4 N = new mf4();
    public final HashMap E;
    public pt5 F;
    public int G;
    public final ConcurrentHashMap H;
    public final nf4 I;
    public int a;
    public final wf4[] b;
    public final wf4[] c;
    public final gg4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public uf4(int i) {
        super(i);
        this.b = new wf4[5];
        this.c = new wf4[5];
        this.e = new LinkedList();
        this.f = new LinkedList();
        this.h = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.r = 0;
        this.s = 0;
        this.w = new ConcurrentHashMap();
        this.x = new ConcurrentHashMap(10, 1.0f, 2);
        this.y = new HashMap();
        this.E = new HashMap();
        this.F = null;
        this.H = new ConcurrentHashMap();
        this.I = new nf4(this, (byte) 0);
        this.d = new gg4(i);
        int i2 = 0;
        while (true) {
            wf4[] wf4VarArr = this.b;
            if (i2 >= wf4VarArr.length) {
                break;
            }
            wf4VarArr[i2] = new wf4(i, 0, K);
            this.c[i2] = new wf4(i, 1, K);
            i2++;
        }
        if (l21.a) {
            K.a(this.I);
            K.c(this.I, 10000L);
        }
    }

    public static File B(int i) {
        File file = (File) L.get(i);
        if (file == null && i != 4) {
            file = (File) L.get(4);
        }
        if (l21.b && file != null) {
            try {
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
            } catch (Exception unused) {
            }
        }
        return file;
    }

    public static String C(TLRPC.Document document) {
        String D = D(document);
        int lastIndexOf = D.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? D.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = document.mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public static String D(TLRPC.Document document) {
        String str = null;
        if (document == null) {
            return null;
        }
        String str2 = document.file_name_fixed;
        if (str2 != null) {
            return str2;
        }
        String str3 = document.file_name;
        if (str3 == null) {
            for (int i = 0; i < document.attributes.size(); i++) {
                TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeFilename) {
                    str = documentAttribute.file_name;
                }
            }
            str3 = str;
        }
        String s = s(str3);
        return s != null ? s : "";
    }

    public static String E(String str) {
        if (str == null) {
            return "";
        }
        switch (str) {
            case "audio/ogg":
                return ".ogg";
            case "video/mp4":
                return ".mp4";
            case "video/x-matroska":
                return ".mkv";
            default:
                return "";
        }
    }

    public static String F(File file) {
        String name = file.getName();
        try {
            return name.substring(name.lastIndexOf(46) + 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static fg4 G(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof fc7)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                fg4 fg4Var = new fg4();
                fg4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                fg4Var.c = 23;
                return fg4Var;
            }
            fc7 fc7Var = (fc7) obj;
            fg4 fg4Var2 = new fg4();
            fg4Var2.b = fc7Var.i1();
            fg4Var2.a = fc7.E0(fc7Var.k);
            fg4Var2.c = fc7Var.D;
            fg4Var2.d = fc7Var.W1();
            return fg4Var2;
        }
        String str = (String) obj;
        if (!str.startsWith("sent_")) {
            return null;
        }
        Pattern pattern = J;
        if (pattern == null) {
            pattern = Pattern.compile("sent_.*_([0-9]+)_([0-9]+)_([0-9]+)_([0-9]+)");
            J = pattern;
        }
        try {
            Matcher matcher = pattern.matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            fg4 fg4Var3 = new fg4();
            fg4Var3.b = Integer.parseInt(matcher.group(1));
            fg4Var3.a = Long.parseLong(matcher.group(2));
            fg4Var3.c = Integer.parseInt(matcher.group(3));
            fg4Var3.d = Long.parseLong(matcher.group(4));
            return fg4Var3;
        } catch (Exception e) {
            zf4.g(e, true);
            return null;
        }
    }

    public static uf4 I(int i) {
        uf4 uf4Var;
        uf4[] uf4VarArr = M;
        uf4 uf4Var2 = uf4VarArr[i];
        if (uf4Var2 != null) {
            return uf4Var2;
        }
        synchronized (uf4.class) {
            uf4Var = uf4VarArr[i];
            if (uf4Var == null) {
                uf4Var = new uf4(i);
                uf4VarArr[i] = uf4Var;
            }
        }
        return uf4Var;
    }

    public static String J(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        return lastIndexOf != -1 ? str.substring(lastIndexOf + 1) : "";
    }

    public static File K(String str, TLObject tLObject, boolean z) {
        return M(tLObject, str, false, z);
    }

    public static File L(TLObject tLObject) {
        return M(tLObject, null, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File M(TLObject tLObject, String str, boolean z, boolean z2) {
        File B;
        int i;
        int i2;
        long j;
        long j2;
        int i3;
        File B2;
        long j3;
        int i4;
        int i5;
        String g;
        int i6 = 0;
        if (!z) {
            if (tLObject instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) tLObject;
                if (!TextUtils.isEmpty(document.localPath)) {
                    return new File(document.localPath);
                }
                int i7 = document.key == null ? fc7.a5(document) ? 1 : fc7.U4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                B = B(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return M(y(((TLRPC.Photo) tLObject).sizes, bm.b1(true), false, null, false), str, false, z2);
                }
                if (tLObject instanceof TLRPC.PhotoSize) {
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
                    if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                        B2 = null;
                    } else {
                        TLRPC.FileLocation fileLocation = photoSize.location;
                        if (fileLocation == null || fileLocation.key != null || ((fileLocation.volume_id == -2147483648L && fileLocation.local_id < 0) || photoSize.size < 0)) {
                            i6 = 4;
                            B2 = B(4);
                        } else {
                            B2 = B(0);
                        }
                    }
                    TLRPC.FileLocation fileLocation2 = photoSize.location;
                    j3 = fileLocation2.volume_id;
                    i4 = fileLocation2.dc_id;
                    i5 = fileLocation2.local_id;
                } else if (tLObject instanceof TLRPC.TL_videoSize) {
                    TLRPC.TL_videoSize tL_videoSize = (TLRPC.TL_videoSize) tLObject;
                    TLRPC.FileLocation fileLocation3 = tL_videoSize.location;
                    if (fileLocation3 == null || fileLocation3.key != null || ((fileLocation3.volume_id == -2147483648L && fileLocation3.local_id < 0) || tL_videoSize.size < 0)) {
                        i6 = 4;
                        B2 = B(4);
                    } else {
                        B2 = B(0);
                    }
                    TLRPC.FileLocation fileLocation4 = tL_videoSize.location;
                    j3 = fileLocation4.volume_id;
                    i4 = fileLocation4.dc_id;
                    i5 = fileLocation4.local_id;
                } else if (tLObject instanceof TLRPC.FileLocation) {
                    TLRPC.FileLocation fileLocation5 = (TLRPC.FileLocation) tLObject;
                    if (fileLocation5.key == null) {
                        j2 = fileLocation5.volume_id;
                        if (j2 != -2147483648L || fileLocation5.local_id >= 0) {
                            i3 = fileLocation5.dc_id + (fileLocation5.local_id << 16);
                            B = B(0);
                            j = j2;
                            i = i3;
                            i2 = i6;
                        }
                    }
                    B = B(4);
                    j2 = 0;
                    i3 = 0;
                    j = j2;
                    i = i3;
                    i2 = i6;
                } else if ((tLObject instanceof TLRPC.UserProfilePhoto) || (tLObject instanceof TLRPC.ChatPhoto)) {
                    B = "s".equals("s") ? B(4) : B(0);
                } else if (tLObject instanceof vbd) {
                    vbd vbdVar = (vbd) tLObject;
                    B = vbdVar.e.startsWith("image/") ? B(0) : vbdVar.e.startsWith("audio/") ? B(1) : vbdVar.e.startsWith("video/") ? B(2) : B(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof i9a)) {
                    B = B(4);
                } else {
                    i = 0;
                    i2 = 0;
                    B = null;
                    j = 0;
                }
                int i8 = (i5 << 16) + i4;
                j = j3;
                i = i8;
                B = B2;
                i2 = i6;
            }
            return B != null ? new File("") : (j == 0 || (g = I(znc.t0).d.g(i, i2, j, z2)) == null) ? new File(B, t(str, tLObject)) : new File(g);
        }
        B = B(4);
        j = 0;
        i = 0;
        i2 = 0;
        if (B != null) {
        }
    }

    public static File N(TLObject tLObject, boolean z) {
        return M(tLObject, null, z, true);
    }

    public static File O(TLRPC.Message message) {
        return P(message, false, true);
    }

    public static File P(TLRPC.Message message, boolean z, boolean z2) {
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (message == null) {
            return new File("");
        }
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.Photo photo = message.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (y3 = y(arrayList, bm.b1(false), false, null, false)) != null) {
                    return M(y3, null, z, z2);
                }
            }
        } else {
            if (fc7.r1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return M(fc7.r1(message).document, null, z || fc7.r1(message).ttl_seconds != 0, z2);
            }
            if (fc7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = fc7.r1(message).photo.sizes;
                if (arrayList2.size() > 0 && (y2 = y(arrayList2, bm.b1(true), false, null, true)) != null) {
                    return M(y2, null, z || fc7.r1(message).ttl_seconds != 0, z2);
                }
            } else if (fc7.r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (fc7.r1(message).webpage.document != null) {
                    return M(fc7.r1(message).webpage.document, null, z, z2);
                }
                if (fc7.r1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = fc7.r1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (y = y(arrayList3, bm.b1(false), false, null, false)) != null) {
                        return M(y, null, z, z2);
                    }
                }
            } else if (fc7.r1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return M(((TLRPC.TL_messageMediaInvoice) fc7.r1(message)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File Q(TLRPC.Message message) {
        return P(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize T(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) arrayList.get(i);
            if (photoSize instanceof TLRPC.TL_photoStrippedSize) {
                return (TLRPC.TL_photoStrippedSize) photoSize;
            }
        }
        return null;
    }

    public static TLRPC.VideoSize U(TLRPC.Photo photo) {
        if (photo != null && photo.video_sizes != null) {
            for (int i = 0; i < photo.video_sizes.size(); i++) {
                TLRPC.VideoSize videoSize = photo.video_sizes.get(i);
                if ((videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) || (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    return videoSize;
                }
            }
        }
        return null;
    }

    public static boolean X(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
        if (tL_fileLocationToBeDeprecated != null && (photo instanceof TLRPC.TL_photo)) {
            int size = photo.sizes.size();
            for (int i = 0; i < size; i++) {
                TLRPC.FileLocation fileLocation = photo.sizes.get(i).location;
                if (fileLocation != null && fileLocation.local_id == tL_fileLocationToBeDeprecated.local_id && fileLocation.volume_id == tL_fileLocationToBeDeprecated.volume_id) {
                    return true;
                }
            }
            if ((-tL_fileLocationToBeDeprecated.volume_id) == photo.id) {
                return true;
            }
        }
        return false;
    }

    public static void a(CountDownLatch countDownLatch, boolean z) {
        try {
            countDownLatch.await();
        } catch (Exception e) {
            zf4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) L.get(i);
    }

    public static boolean o(int i, long j) {
        boolean p = znc.h(k5.a(i).a).p();
        if (j >= 2097152000) {
            return j < 4194304000L && p;
        }
        return true;
    }

    public static void q(GZIPInputStream gZIPInputStream, File file) {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        byte[] bArr = new byte[TLObject.FLAG_12];
        int i = 0;
        do {
            int read = gZIPInputStream.read(bArr);
            if (read <= 0) {
                break;
            }
            Thread.yield();
            fileOutputStream.write(bArr, 0, read);
            i += read;
        } while (i < 2097152);
        fileOutputStream.getFD().sync();
        fileOutputStream.close();
    }

    public static void r(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        K.b(new jf4(arrayList, i));
    }

    public static String s(String str) {
        return str != null ? str.replaceAll("[\u0001-\u001f<>\u202e:\"/\\\\|?*\u007f]+", "").trim() : str;
    }

    public static String t(String str, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            String D = D(document);
            int lastIndexOf = D.lastIndexOf(46);
            String substring = lastIndexOf != -1 ? D.substring(lastIndexOf) : "";
            if (substring.length() <= 1) {
                substring = E(document.mime_type);
            }
            int length = substring.length();
            int i = document.dc_id;
            if (length > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                return j47.p(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof i9a) {
            TLRPC.TL_secureFile tL_secureFile = ((i9a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return j47.p(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return j47.p(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof vbd) {
            vbd vbdVar = (vbd) tLObject;
            return Utilities.a(vbdVar.a) + "." + fu5.x(vbdVar.a, J(vbdVar.e));
        }
        if (tLObject instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
            TLRPC.FileLocation fileLocation = photoSize.location;
            if (fileLocation != null && !(fileLocation instanceof TLRPC.TL_fileLocationUnavailable)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(photoSize.location.volume_id);
                sb4.append("_");
                sb4.append(photoSize.location.local_id);
                sb4.append(".");
                if (str == null) {
                    str = "jpg";
                }
                sb4.append(str);
                return sb4.toString();
            }
        } else if (tLObject instanceof TLRPC.TL_videoSize) {
            TLRPC.TL_videoSize tL_videoSize = (TLRPC.TL_videoSize) tLObject;
            TLRPC.FileLocation fileLocation2 = tL_videoSize.location;
            if (fileLocation2 != null && !(fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(tL_videoSize.location.volume_id);
                sb5.append("_");
                sb5.append(tL_videoSize.location.local_id);
                sb5.append(".");
                if (str == null) {
                    str = "mp4";
                }
                sb5.append(str);
                return sb5.toString();
            }
        } else if (tLObject instanceof TLRPC.FileLocation) {
            if (!(tLObject instanceof TLRPC.TL_fileLocationUnavailable)) {
                TLRPC.FileLocation fileLocation3 = (TLRPC.FileLocation) tLObject;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(fileLocation3.volume_id);
                sb6.append("_");
                sb6.append(fileLocation3.local_id);
                sb6.append(".");
                if (str == null) {
                    str = "jpg";
                }
                sb6.append(str);
                return sb6.toString();
            }
        } else {
            if (tLObject instanceof TLRPC.UserProfilePhoto) {
                TLRPC.UserProfilePhoto userProfilePhoto = (TLRPC.UserProfilePhoto) tLObject;
                if (userProfilePhoto.photo_small != null) {
                    return "s".equals("s") ? t(str, userProfilePhoto.photo_small) : t(str, userProfilePhoto.photo_big);
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(userProfilePhoto.photo_id);
                sb7.append("_s.");
                if (str == null) {
                    str = "jpg";
                }
                sb7.append(str);
                return sb7.toString();
            }
            if (tLObject instanceof TLRPC.ChatPhoto) {
                TLRPC.ChatPhoto chatPhoto = (TLRPC.ChatPhoto) tLObject;
                if (chatPhoto.photo_small != null) {
                    return "s".equals(null) ? t(str, chatPhoto.photo_small) : t(str, chatPhoto.photo_big);
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(chatPhoto.photo_id);
                sb8.append("_null.");
                if (str == null) {
                    str = "jpg";
                }
                sb8.append(str);
                return sb8.toString();
            }
        }
        return "";
    }

    public static String u(TLObject tLObject) {
        return t(null, tLObject);
    }

    public static TLRPC.PhotoSize w(int i, ArrayList arrayList) {
        return y(arrayList, i, false, null, false);
    }

    public static TLRPC.PhotoSize x(int i, ArrayList arrayList, boolean z) {
        return y(arrayList, i, z, null, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0041, code lost:
    
        if (r5.dc_id != Integer.MIN_VALUE) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x005e, code lost:
    
        if (r5.dc_id != Integer.MIN_VALUE) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static TLRPC.PhotoSize y(ArrayList arrayList, int i, boolean z, TLRPC.PhotoSize photoSize, boolean z2) {
        int max;
        TLRPC.PhotoSize photoSize2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.PhotoSize photoSize3 = (TLRPC.PhotoSize) arrayList.get(i3);
                if (photoSize3 != null && photoSize3 != photoSize && !(photoSize3 instanceof TLRPC.TL_photoSizeEmpty) && !(photoSize3 instanceof TLRPC.TL_photoPathSize) && (!z2 || !(photoSize3 instanceof TLRPC.TL_photoStrippedSize))) {
                    if (z) {
                        max = Math.min(photoSize3.h, photoSize3.w);
                        if (photoSize2 != null) {
                            if (i > 100) {
                                TLRPC.FileLocation fileLocation = photoSize2.location;
                                if (fileLocation != null) {
                                }
                            }
                            if (!(photoSize3 instanceof TLRPC.TL_photoCachedSize)) {
                                if (i > i2) {
                                    if (i2 >= max) {
                                    }
                                }
                            }
                        }
                        photoSize2 = photoSize3;
                        i2 = max;
                    } else {
                        max = Math.max(photoSize3.w, photoSize3.h);
                        if (photoSize2 != null) {
                            if (i > 100) {
                                TLRPC.FileLocation fileLocation2 = photoSize2.location;
                                if (fileLocation2 != null) {
                                }
                            }
                            if (!(photoSize3 instanceof TLRPC.TL_photoCachedSize)) {
                                if (max <= i) {
                                    if (i2 >= max) {
                                    }
                                }
                            }
                        }
                        photoSize2 = photoSize3;
                        i2 = max;
                    }
                }
            }
        }
        return photoSize2;
    }

    public static TLRPC.VideoSize z(int i, ArrayList arrayList) {
        TLRPC.FileLocation fileLocation;
        TLRPC.VideoSize videoSize = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                TLRPC.VideoSize videoSize2 = (TLRPC.VideoSize) arrayList.get(i3);
                if (videoSize2 != null && !(videoSize2 instanceof TLRPC.TL_videoSizeEmojiMarkup) && !(videoSize2 instanceof TLRPC.TL_videoSizeStickerMarkup)) {
                    int max = Math.max(videoSize2.w, videoSize2.h);
                    if (videoSize == null || ((i > 100 && (fileLocation = videoSize.location) != null && fileLocation.dc_id == Integer.MIN_VALUE) || (max <= i && i2 < max))) {
                        videoSize = videoSize2;
                        i2 = max;
                    }
                }
            }
        }
        return videoSize;
    }

    public final void A(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().H);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fc7) arrayList.get(i)).Q = true;
        }
    }

    public final int H(Object obj) {
        int i = this.G;
        this.G = i + 1;
        this.H.put(Integer.valueOf(i), obj);
        return i;
    }

    public final int R(int i) {
        int i2;
        int i3;
        if (i == 4) {
            return ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (i == 3) {
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 1048577;
        } else {
            if (i != 2) {
                return i == 1 ? 65536 : 0;
            }
            i2 = this.a;
            this.a = i2 + 1;
            i3 = 65537;
        }
        return i2 + i3;
    }

    public final void S(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().I);
        for (int i = 0; i < arrayList.size(); i++) {
            ((fc7) arrayList.get(i)).Q = true;
        }
    }

    public final boolean V(String str) {
        return str != null && this.x.containsKey(str);
    }

    public final boolean W(TLRPC.Document document, boolean z) {
        if (document == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(t(null, document));
        sb.append(z ? "p" : "");
        return this.E.containsKey(sb.toString());
    }

    public final void Y(gu5 gu5Var, Object obj, String str, int i, int i2) {
        if (gu5Var == null) {
            return;
        }
        Z(gu5Var.i, gu5Var.h, gu5Var.v, gu5Var.f, gu5Var, obj, str, gu5Var.r(), i, (i2 != 0 || (gu5Var.c == null && (gu5Var.k == null || gu5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, lf4] */
    public final void Z(final TLRPC.Document document, final i9a i9aVar, final vbd vbdVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final gu5 gu5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = t(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = t(null, document);
            } else if (vbdVar != null) {
                str2 = t(null, vbdVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: lf4
            @Override // java.lang.Runnable
            public final void run() {
                uf4.this.b0(document, i9aVar, vbdVar, tL_fileLocationToBeDeprecated, gu5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            tf4 tf4Var = new tf4();
            tf4Var.a = r0;
            this.x.put(str3, tf4Var);
        }
        K.b(r0);
    }

    public final void a0(TLRPC.Document document, Object obj, int i, int i2) {
        if (document == null) {
            return;
        }
        Z(document, null, null, null, null, obj, null, 0L, i, (i2 != 0 || document.key == null) ? i2 : 1);
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        K.b(new vh7((Object) this, z, (Object) str, (byte) 18));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0254  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ef4 b0(TLRPC.Document document, i9a i9aVar, vbd vbdVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, gu5 gu5Var, Object obj, String str, long j, int i, ff4 ff4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        ef4 ef4Var;
        int i6;
        ef4 ef4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File B;
        String str3;
        File file2;
        boolean z2;
        fg4 G;
        File file3;
        fc7 fc7Var;
        String str4;
        boolean z3;
        fc7 fc7Var2;
        File B2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String t = tL_fileLocationToBeDeprecated != null ? t(str, tL_fileLocationToBeDeprecated) : i9aVar != null ? t(null, i9aVar) : document != null ? t(null, document) : vbdVar != null ? t(null, vbdVar) : null;
        if (t == null || t.contains("-2147483648")) {
            return null;
        }
        if (t.startsWith("0_0")) {
            zf4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(t) || t.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(t, new tf4());
        }
        if (document != null && (obj instanceof fc7)) {
            fc7 fc7Var3 = (fc7) obj;
            if (fc7Var3.P && !fc7Var3.S2()) {
                ot3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document I0 = fc7Var3.I0();
                if (I0 != null) {
                    bm.g3(new lt3(downloadController, I0, fc7Var3, (byte) 0));
                }
            }
        }
        ef4 ef4Var3 = (ef4) concurrentHashMap.get(t);
        int R = R(i);
        if (ef4Var3 != null) {
            if (i2 != 10 && ef4Var3.z) {
                ef4Var3.o(false);
            }
            ef4Var3.W0 = R > 0 ? i3 : 0;
            ef4Var3.b = ff4Var;
            ef4Var3.d = j2;
            ef4Var3.c = z;
            Utilities.d.b(new ve4(ef4Var3, ff4Var, (byte) 0));
            if (ef4Var3.X0 != R) {
                ef4Var3.X0 = R;
            } else {
                i3 = 0;
            }
            ef4Var3.f1.a(ef4Var3);
            sf4 sf4Var = ef4Var3.h0;
            if (sf4Var != null) {
                long j6 = ef4Var3.b0;
                long j7 = ef4Var3.c0;
                if (j6 != j7 && j7 > 0) {
                    sf4Var.a(ef4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                ef4Var3.f1.b(false);
            }
            return ef4Var3;
        }
        File B3 = B(4);
        int i9 = 3;
        if (i9aVar != null) {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            ef4Var = new ef4(i9aVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            ef4Var = new ef4(gu5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            if (document != null) {
                ef4Var2 = new ef4(obj2, document);
                if (fc7.a5(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean U4 = fc7.U4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (U4) {
                        i9 = 2;
                    }
                }
                if (!fc7.r4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    ef4Var = ef4Var2;
                }
            } else {
                if (vbdVar != null) {
                    ef4Var2 = new ef4(this.currentAccount, vbdVar);
                    if (vbdVar.b != null) {
                        i6 = 4;
                        ef4Var = ef4Var2;
                    } else if (vbdVar.e.equals("audio/ogg")) {
                        ef4Var = ef4Var2;
                        i6 = i3;
                    } else {
                        if (vbdVar.e.startsWith("video/")) {
                            ef4Var = ef4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!fc7.B3(vbdVar) && vbdVar.e.startsWith("image/")) {
                            ef4Var = ef4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    ef4Var = ef4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            ef4Var = ef4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(ef4Var.V - 1, i5, 0);
        boolean z5 = obj2 instanceof TL_stories.StoryItem;
        wf4 wf4Var = (ef4Var.c0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                ef4Var.o0 = i3;
                ef4Var.p0 = false;
            }
            str3 = str2;
            B = file;
            j5 = j3;
        } else if (j3 != 0) {
            String g = this.d.g(i7, i6, j3, true);
            int i10 = i7;
            j5 = j3;
            if (g != null) {
                File file4 = new File(g);
                if (file4.exists()) {
                    String name = file4.getName();
                    file2 = file4.getParentFile();
                    str3 = name;
                    z2 = true;
                    if (z2) {
                        B = B(i6);
                        if (z5) {
                            File B4 = B(6);
                            if (B4 != null) {
                                B = B4;
                                z3 = true;
                            }
                            z3 = false;
                        } else {
                            if ((i6 == 0 || i6 == 2) && !l21.b && (G = G(obj2)) != null) {
                                long j10 = G.a;
                                if (!getMessagesController().F2(j10) && !qi3.B(j10)) {
                                    if (obj2 instanceof fc7) {
                                        fc7 fc7Var4 = (fc7) obj2;
                                        if (!fc7Var4.q4()) {
                                            file3 = B;
                                            if (!fc7.b5(fc7Var4.k) && !fc7Var4.S2() && !fc7Var4.k.noforwards) {
                                                fc7Var = fc7Var4;
                                                if (ycf.d(j10 < 0 ? 1 : bf2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, G, fc7Var, this.currentAccount)) {
                                                    B = i6 == 0 ? B(100) : B(101);
                                                    if (B == null) {
                                                        B = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(D(document)) && (obj2 instanceof fc7)) {
                                                fc7Var2 = (fc7) obj2;
                                                if (fc7Var2.e3() && !fc7Var2.q4() && !fc7.b5(fc7Var2.k)) {
                                                    String D = D(document);
                                                    B2 = B(5);
                                                    str4 = D;
                                                    if (B2 == null) {
                                                        B = B2;
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                        B = file3;
                                                    }
                                                    if (z3) {
                                                        ef4Var.d1 = new uy(j5, i10, i6);
                                                    }
                                                    str3 = str4;
                                                }
                                            }
                                            B = file3;
                                            str4 = str2;
                                            z3 = false;
                                            if (z3) {
                                            }
                                            str3 = str4;
                                        }
                                    } else {
                                        file3 = B;
                                        int i11 = G.c;
                                        if (i11 != 5 && i11 != 13 && i11 != 2) {
                                            fc7Var = null;
                                            if (ycf.d(j10 < 0 ? 1 : bf2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, G, fc7Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(D(document))) {
                                            fc7Var2 = (fc7) obj2;
                                            if (fc7Var2.e3()) {
                                                String D2 = D(document);
                                                B2 = B(5);
                                                str4 = D2;
                                                if (B2 == null) {
                                                }
                                                if (z3) {
                                                }
                                                str3 = str4;
                                            }
                                        }
                                        B = file3;
                                        str4 = str2;
                                        z3 = false;
                                        if (z3) {
                                        }
                                        str3 = str4;
                                    }
                                }
                            }
                            file3 = B;
                            if (!TextUtils.isEmpty(D(document))) {
                            }
                            B = file3;
                            str4 = str2;
                            z3 = false;
                            if (z3) {
                            }
                            str3 = str4;
                        }
                        str4 = str2;
                        if (z3) {
                        }
                        str3 = str4;
                    } else {
                        B = file2;
                    }
                }
            }
            str3 = str2;
            file2 = file;
            z2 = false;
            if (z2) {
            }
        } else {
            j5 = j3;
            B = B(i6);
            str3 = str2;
        }
        int i12 = this.currentAccount;
        ef4Var.U0 = B;
        ef4Var.V0 = file;
        ef4Var.S = i12;
        String str5 = str2;
        ef4Var.s = str5;
        ef4Var.t = str3;
        ef4Var.f1 = wf4Var;
        if (i2 == 10) {
            ef4Var.o(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        ef4Var.h0 = new sf4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, ef4Var);
        int i13 = i4;
        ef4Var.X0 = i13;
        ff4 ff4Var2 = ff4Var == null ? (ff4) fh4.I.get(Long.valueOf(j5)) : ff4Var;
        if (ff4Var2 != null) {
            ef4Var.b = ff4Var2;
            ef4Var.d = j2;
            ef4Var.c = z;
            Utilities.d.b(new ve4(ef4Var, ff4Var2, b));
        }
        wf4Var.a(ef4Var);
        wf4Var.b((!ef4Var.j || i13 < 1048576) ? false : z4);
        if (l21.a) {
            StringBuilder p = vu8.p("create load operation fileName=", str5, " documentName=");
            p.append(D(document));
            p.append(" size=");
            p.append(bm.j0(ef4Var.c0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) ef4Var.f1.d).indexOf(ef4Var));
            p.append(" account=");
            xu2.v(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(ef4Var.X0);
            p.append(" stream=");
            p.append(ff4Var2);
            zf4.b(p.toString());
        }
        return ef4Var;
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            tf4 tf4Var = (tf4) this.x.get(str);
            lf4 lf4Var = tf4Var != null ? tf4Var.a : null;
            if (lf4Var != null) {
                K.a(lf4Var);
            }
            K.b(new kf4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            bm.g3(new of4(this, document, z, (byte) 1));
        } else {
            d0(document, z);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder r = ho4.r(t);
        r.append(z ? "p" : "");
        if (this.E.remove(r.toString()) != null) {
            getNotificationCenter().k(xw7.j1, t);
        }
    }

    public final void e(TLRPC.Document document, i9a i9aVar, vbd vbdVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && vbdVar == null && i9aVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        lf4 lf4Var = null;
        if (fileLocation != null) {
            str2 = t(str, fileLocation);
        } else if (document != null) {
            str2 = t(null, document);
        } else if (i9aVar != null) {
            str2 = t(null, i9aVar);
        } else if (vbdVar != null) {
            str2 = t(null, vbdVar);
        }
        tf4 tf4Var = (tf4) this.x.remove(str2);
        byte b = 1;
        if (tf4Var != null) {
            lf4Var = tf4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (lf4Var != null) {
            K.a(lf4Var);
        }
        K.b(new kf4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        bm.g3(new nf4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            bm.g3(new of4(this, document, z, (byte) 0));
        } else {
            g0(document, z);
        }
    }

    public final void f(TLRPC.PhotoSize photoSize) {
        e(null, null, null, photoSize.location, null, null);
    }

    public final void f0(TLRPC.Document document, boolean z) {
        if (document != null) {
            String t = t(null, document);
            StringBuilder r = ho4.r(t);
            r.append(z ? "" : "p");
            String sb = r.toString();
            HashMap hashMap = this.E;
            if (hashMap.containsKey(sb)) {
                StringBuilder r2 = ho4.r(t);
                r2.append(z ? "p" : "");
                hashMap.put(r2.toString(), Boolean.TRUE);
                getNotificationCenter().k(xw7.j1, t);
            }
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder r = ho4.r(t);
        r.append(z ? "p" : "");
        this.E.put(r.toString(), Boolean.TRUE);
        getNotificationCenter().k(xw7.j1, t);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        gg4 gg4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? fc7.a5(document) ? 1 : fc7.U4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            gg4Var.getClass();
            gg4Var.i(new dg4(gg4Var, j, i2, i, str, 1));
            return;
        }
        if (tLObject instanceof TLRPC.PhotoSize) {
            TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
            if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                return;
            }
            TLRPC.FileLocation fileLocation = photoSize.location;
            if (fileLocation != null && fileLocation.key == null && ((fileLocation.volume_id != -2147483648L || fileLocation.local_id >= 0) && photoSize.size >= 0)) {
                r9 = 0;
            }
            long j2 = fileLocation.volume_id;
            int i3 = fileLocation.dc_id + (fileLocation.local_id << 16);
            gg4Var.getClass();
            gg4Var.i(new dg4(gg4Var, j2, i3, r9, str, 1));
        }
    }

    public final void i(int i, TLRPC.Document document, i9a i9aVar, vbd vbdVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && vbdVar == null && i9aVar == null) {
            return;
        }
        K.b(new pf4((Object) this, (Object) (fileLocation != null ? t(str, fileLocation) : document != null ? t(null, document) : i9aVar != null ? t(null, i9aVar) : vbdVar != null ? t(null, vbdVar) : null), i, (byte) 0));
    }

    public final void i0(final cqc cqcVar, final String str) {
        final z24 z24Var = new z24(this, r0, (byte) 17);
        tw7[] tw7VarArr = {new tw7() { // from class: if4
            @Override // tw7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = xw7.W1;
                String str2 = str;
                cqc cqcVar2 = cqcVar;
                z24 z24Var2 = z24Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        cqcVar2.a((TLRPC.InputFile) objArr[1]);
                        z24Var2.run();
                        return;
                    }
                    return;
                }
                if (i == xw7.X1 && objArr[0] == str2) {
                    cqcVar2.a(null);
                    z24Var2.run();
                }
            }
        }};
        getNotificationCenter().a(tw7VarArr[0], xw7.W1);
        getNotificationCenter().a(tw7VarArr[0], xw7.X1);
        k0(false, 67108864, str, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().I);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((fc7) arrayList2.get(i)).L(true);
            if (((fc7) arrayList2.get(i)).z0) {
                arrayList.add((fc7) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        bm.g3(new z24(this, arrayList, (byte) 19));
    }

    public final void j0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        K.b(new Runnable() { // from class: qf4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                uf4 uf4Var = uf4.this;
                HashMap hashMap = uf4Var.y;
                ConcurrentHashMap concurrentHashMap = uf4Var.h;
                ConcurrentHashMap concurrentHashMap2 = uf4Var.n;
                boolean z4 = z;
                String str2 = str;
                if (z4) {
                    if (concurrentHashMap2.containsKey(str2)) {
                        return;
                    }
                } else if (concurrentHashMap.containsKey(str2)) {
                    return;
                }
                long j3 = j;
                if (j3 == 0 || ((Long) hashMap.get(str2)) == null) {
                    j2 = j3;
                } else {
                    hashMap.remove(str2);
                    j2 = 0;
                }
                String str3 = str2;
                lh4 lh4Var = new lh4(uf4Var.currentAccount, i, j2, str3, z4);
                pt5 pt5Var = uf4Var.F;
                if (pt5Var != null && j3 != 0) {
                    pt5Var.a(lh4Var, str3, 0L, j3, z4);
                    lh4Var = lh4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, lh4Var);
                } else {
                    concurrentHashMap.put(str3, lh4Var);
                }
                if (z3) {
                    lh4Var.E = true;
                }
                boolean z5 = z2;
                lh4Var.o = new rf4(uf4Var, z4, str3, z5);
                if (z5) {
                    int i2 = uf4Var.s;
                    if (i2 >= 1) {
                        uf4Var.f.add(lh4Var);
                        return;
                    } else {
                        uf4Var.s = i2 + 1;
                        lh4Var.c();
                        return;
                    }
                }
                int i3 = uf4Var.r;
                if (i3 >= 1) {
                    uf4Var.e.add(lh4Var);
                } else {
                    uf4Var.r = i3 + 1;
                    lh4Var.c();
                }
            }
        });
    }

    public final void k0(boolean z, int i, String str, boolean z2) {
        j0(str, z, z2, 0L, i, false);
    }

    public final int l(String str) {
        ef4 ef4Var;
        int i = 0;
        if (str != null && (ef4Var = (ef4) this.w.get(str)) != null && ef4Var.l) {
            ef4Var.l = false;
            i = 1;
            if (!ef4Var.m && ef4Var.c0 >= 10485760) {
                ef4Var.m = true;
                return 2;
            }
        }
        return i;
    }

    public final void m(ArrayList arrayList) {
        gg4 gg4Var = this.d;
        gg4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        hp1 hp1Var = new hp1(gg4Var, arrayList2, jArr, countDownLatch, (byte) 15);
        gg4Var.d();
        wr3 wr3Var = gg4Var.a;
        Handler handler = wr3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(hp1Var);
        } else {
            synchronized (wr3Var.b) {
                ArrayList arrayList3 = wr3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new vr3(1, 0L, hp1Var));
                } else {
                    wr3Var.a.postAtFrontOfQueue(hp1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            zf4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        vu8.r(jArr[0], sb);
        boolean z = l21.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            zf4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final int n(String str) {
        lh4 lh4Var;
        int i = 0;
        if (str != null && (lh4Var = (lh4) this.h.get(str)) != null && lh4Var.T) {
            lh4Var.T = false;
            i = 1;
            if (!lh4Var.U && Math.max(lh4Var.t, lh4Var.G) >= 10485760) {
                lh4Var.U = true;
                return 2;
            }
        }
        return i;
    }

    public final void p(String str, boolean z, long j, long j2, Float f) {
        K.b(new hf4(this, z, str, j, j2, f));
    }

    public final float v(String str, float f) {
        ef4 ef4Var;
        if (!TextUtils.isEmpty(str) && (ef4Var = (ef4) this.w.get(str)) != null) {
            ArrayList arrayList = ef4Var.O;
            if (ef4Var.c0 != 0 && arrayList != null) {
                return (ef4Var.f((int) (r5 * f), r5, arrayList) / ef4Var.c0) + f;
            }
        }
        return 0.0f;
    }
}
