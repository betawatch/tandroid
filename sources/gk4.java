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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class gk4 extends ii0 {
    public static Pattern M;
    public static volatile iv3 N = new iv3("fileUploadQueue");
    public static SparseArray O = null;
    public static final gk4[] P = new gk4[4];
    public static final yj4 Q = new yj4();
    public final HashMap H;
    public vy5 I;
    public int J;
    public final ConcurrentHashMap K;
    public final zj4 L;
    public int a;
    public final ik4[] b;
    public final ik4[] c;
    public final tk4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public gk4(int i) {
        super(i);
        this.b = new ik4[5];
        this.c = new ik4[5];
        this.e = new LinkedList();
        this.f = new LinkedList();
        this.h = new ConcurrentHashMap();
        this.n = new ConcurrentHashMap();
        this.r = 0;
        this.s = 0;
        this.w = new ConcurrentHashMap();
        this.x = new ConcurrentHashMap(10, 1.0f, 2);
        this.y = new HashMap();
        this.H = new HashMap();
        this.I = null;
        this.K = new ConcurrentHashMap();
        this.L = new zj4(this, (byte) 0);
        this.d = new tk4(i);
        int i2 = 0;
        while (true) {
            ik4[] ik4VarArr = this.b;
            if (i2 >= ik4VarArr.length) {
                break;
            }
            ik4VarArr[i2] = new ik4(i, 0, N);
            this.c[i2] = new ik4(i, 1, N);
            i2++;
        }
        if (z31.a) {
            N.a(this.L);
            N.c(this.L, 10000L);
        }
    }

    public static File B(int i) {
        File file = (File) O.get(i);
        if (file == null && i != 4) {
            file = (File) O.get(4);
        }
        if (z31.b && file != null) {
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

    public static sk4 G(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof hh7)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                sk4 sk4Var = new sk4();
                sk4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                sk4Var.c = 23;
                return sk4Var;
            }
            hh7 hh7Var = (hh7) obj;
            sk4 sk4Var2 = new sk4();
            sk4Var2.b = hh7Var.i1();
            sk4Var2.a = hh7.E0(hh7Var.k);
            sk4Var2.c = hh7Var.D;
            sk4Var2.d = hh7Var.Z1();
            return sk4Var2;
        }
        String str = (String) obj;
        if (!str.startsWith("sent_")) {
            return null;
        }
        Pattern pattern = M;
        if (pattern == null) {
            pattern = Pattern.compile("sent_.*_([0-9]+)_([0-9]+)_([0-9]+)_([0-9]+)");
            M = pattern;
        }
        try {
            Matcher matcher = pattern.matcher(str);
            if (!matcher.matches()) {
                return null;
            }
            sk4 sk4Var3 = new sk4();
            sk4Var3.b = Integer.parseInt(matcher.group(1));
            sk4Var3.a = Long.parseLong(matcher.group(2));
            sk4Var3.c = Integer.parseInt(matcher.group(3));
            sk4Var3.d = Long.parseLong(matcher.group(4));
            return sk4Var3;
        } catch (Exception e) {
            lk4.g(e, true);
            return null;
        }
    }

    public static gk4 I(int i) {
        gk4 gk4Var;
        gk4[] gk4VarArr = P;
        gk4 gk4Var2 = gk4VarArr[i];
        if (gk4Var2 != null) {
            return gk4Var2;
        }
        synchronized (gk4.class) {
            gk4Var = gk4VarArr[i];
            if (gk4Var == null) {
                gk4Var = new gk4(i);
                gk4VarArr[i] = gk4Var;
            }
        }
        return gk4Var;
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
                int i7 = document.key == null ? hh7.c5(document) ? 1 : hh7.W4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                B = B(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return M(y(((TLRPC.Photo) tLObject).sizes, an.b1(true), false, null, false), str, false, z2);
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
                } else if (tLObject instanceof b3f) {
                    b3f b3fVar = (b3f) tLObject;
                    B = b3fVar.e.startsWith("image/") ? B(0) : b3fVar.e.startsWith("audio/") ? B(1) : b3fVar.e.startsWith("video/") ? B(2) : B(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof nfa)) {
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
            return B != null ? new File("") : (j == 0 || (g = I(aee.w0).d.g(i, i2, j, z2)) == null) ? new File(B, t(str, tLObject)) : new File(g);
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
                if (arrayList.size() > 0 && (y3 = y(arrayList, an.b1(false), false, null, false)) != null) {
                    return M(y3, null, z, z2);
                }
            }
        } else {
            if (hh7.r1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return M(hh7.r1(message).document, null, z || hh7.r1(message).ttl_seconds != 0, z2);
            }
            if (hh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = hh7.r1(message).photo.sizes;
                if (arrayList2.size() > 0 && (y2 = y(arrayList2, an.b1(true), false, null, true)) != null) {
                    return M(y2, null, z || hh7.r1(message).ttl_seconds != 0, z2);
                }
            } else if (hh7.r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (hh7.r1(message).webpage.document != null) {
                    return M(hh7.r1(message).webpage.document, null, z, z2);
                }
                if (hh7.r1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = hh7.r1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (y = y(arrayList3, an.b1(false), false, null, false)) != null) {
                        return M(y, null, z, z2);
                    }
                }
            } else if (hh7.r1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return M(((TLRPC.TL_messageMediaInvoice) hh7.r1(message)).photo, null, true, z2);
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
            lk4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) O.get(i);
    }

    public static boolean o(int i, long j) {
        boolean p = aee.h(k5.a(i).a).p();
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
        N.b(new vj4(arrayList, i));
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
                return cz6.q(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof nfa) {
            TLRPC.TL_secureFile tL_secureFile = ((nfa) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return cz6.q(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return cz6.q(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof b3f) {
            b3f b3fVar = (b3f) tLObject;
            return Utilities.a(b3fVar.a) + "." + lz5.x(b3fVar.a, J(b3fVar.e));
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
        arrayList.addAll(getDownloadController().K);
        for (int i = 0; i < arrayList.size(); i++) {
            ((hh7) arrayList.get(i)).Q = true;
        }
    }

    public final int H(Object obj) {
        int i = this.J;
        this.J = i + 1;
        this.K.put(Integer.valueOf(i), obj);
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
        arrayList.addAll(getDownloadController().L);
        for (int i = 0; i < arrayList.size(); i++) {
            ((hh7) arrayList.get(i)).Q = true;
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
        return this.H.containsKey(sb.toString());
    }

    public final void Y(mz5 mz5Var, Object obj, String str, int i, int i2) {
        if (mz5Var == null) {
            return;
        }
        Z(mz5Var.i, mz5Var.h, mz5Var.v, mz5Var.f, mz5Var, obj, str, mz5Var.r(), i, (i2 != 0 || (mz5Var.c == null && (mz5Var.k == null || mz5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, xj4] */
    public final void Z(final TLRPC.Document document, final nfa nfaVar, final b3f b3fVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final mz5 mz5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = t(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = t(null, document);
            } else if (b3fVar != null) {
                str2 = t(null, b3fVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: xj4
            @Override // java.lang.Runnable
            public final void run() {
                gk4.this.b0(document, nfaVar, b3fVar, tL_fileLocationToBeDeprecated, mz5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            fk4 fk4Var = new fk4();
            fk4Var.a = r0;
            this.x.put(str3, fk4Var);
        }
        N.b(r0);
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
        N.b(new an7((Object) this, z, (Object) str, (byte) 19));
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
    public final qj4 b0(TLRPC.Document document, nfa nfaVar, b3f b3fVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, mz5 mz5Var, Object obj, String str, long j, int i, rj4 rj4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        qj4 qj4Var;
        int i6;
        qj4 qj4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File B;
        String str3;
        File file2;
        boolean z2;
        sk4 G;
        File file3;
        hh7 hh7Var;
        String str4;
        boolean z3;
        hh7 hh7Var2;
        File B2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String t = tL_fileLocationToBeDeprecated != null ? t(str, tL_fileLocationToBeDeprecated) : nfaVar != null ? t(null, nfaVar) : document != null ? t(null, document) : b3fVar != null ? t(null, b3fVar) : null;
        if (t == null || t.contains("-2147483648")) {
            return null;
        }
        if (t.startsWith("0_0")) {
            lk4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(t) || t.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(t, new fk4());
        }
        if (document != null && (obj instanceof hh7)) {
            hh7 hh7Var3 = (hh7) obj;
            if (hh7Var3.P && !hh7Var3.W2()) {
                bx3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document I0 = hh7Var3.I0();
                if (I0 != null) {
                    an.h3(new yw3(downloadController, I0, hh7Var3, (byte) 0));
                }
            }
        }
        qj4 qj4Var3 = (qj4) concurrentHashMap.get(t);
        int R = R(i);
        if (qj4Var3 != null) {
            if (i2 != 10 && qj4Var3.z) {
                qj4Var3.o(false);
            }
            qj4Var3.W0 = R > 0 ? i3 : 0;
            qj4Var3.b = rj4Var;
            qj4Var3.d = j2;
            qj4Var3.c = z;
            Utilities.d.b(new hj4(qj4Var3, rj4Var, (byte) 0));
            if (qj4Var3.X0 != R) {
                qj4Var3.X0 = R;
            } else {
                i3 = 0;
            }
            qj4Var3.f1.a(qj4Var3);
            ek4 ek4Var = qj4Var3.h0;
            if (ek4Var != null) {
                long j6 = qj4Var3.b0;
                long j7 = qj4Var3.c0;
                if (j6 != j7 && j7 > 0) {
                    ek4Var.a(qj4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                qj4Var3.f1.b(false);
            }
            return qj4Var3;
        }
        File B3 = B(4);
        int i9 = 3;
        if (nfaVar != null) {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            qj4Var = new qj4(nfaVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            qj4Var = new qj4(mz5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            if (document != null) {
                qj4Var2 = new qj4(obj2, document);
                if (hh7.c5(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean W4 = hh7.W4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (W4) {
                        i9 = 2;
                    }
                }
                if (!hh7.t4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    qj4Var = qj4Var2;
                }
            } else {
                if (b3fVar != null) {
                    qj4Var2 = new qj4(this.currentAccount, b3fVar);
                    if (b3fVar.b != null) {
                        i6 = 4;
                        qj4Var = qj4Var2;
                    } else if (b3fVar.e.equals("audio/ogg")) {
                        qj4Var = qj4Var2;
                        i6 = i3;
                    } else {
                        if (b3fVar.e.startsWith("video/")) {
                            qj4Var = qj4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!hh7.D3(b3fVar) && b3fVar.e.startsWith("image/")) {
                            qj4Var = qj4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    qj4Var = qj4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            qj4Var = qj4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(qj4Var.V - 1, i5, 0);
        boolean z5 = obj2 instanceof TL_stories.StoryItem;
        ik4 ik4Var = (qj4Var.c0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                qj4Var.o0 = i3;
                qj4Var.p0 = false;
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
                            if ((i6 == 0 || i6 == 2) && !z31.b && (G = G(obj2)) != null) {
                                long j10 = G.a;
                                if (!getMessagesController().I2(j10) && !cm3.B(j10)) {
                                    if (obj2 instanceof hh7) {
                                        hh7 hh7Var4 = (hh7) obj2;
                                        if (!hh7Var4.s4()) {
                                            file3 = B;
                                            if (!hh7.d5(hh7Var4.k) && !hh7Var4.W2() && !hh7Var4.k.noforwards) {
                                                hh7Var = hh7Var4;
                                                if (u4h.d(j10 < 0 ? 1 : xg2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, hh7Var, this.currentAccount)) {
                                                    B = i6 == 0 ? B(100) : B(101);
                                                    if (B == null) {
                                                        B = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(D(document)) && (obj2 instanceof hh7)) {
                                                hh7Var2 = (hh7) obj2;
                                                if (hh7Var2.g3() && !hh7Var2.s4() && !hh7.d5(hh7Var2.k)) {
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
                                                        qj4Var.d1 = new xz(j5, i10, i6);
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
                                            hh7Var = null;
                                            if (u4h.d(j10 < 0 ? 1 : xg2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, hh7Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(D(document))) {
                                            hh7Var2 = (hh7) obj2;
                                            if (hh7Var2.g3()) {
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
        qj4Var.U0 = B;
        qj4Var.V0 = file;
        qj4Var.S = i12;
        String str5 = str2;
        qj4Var.s = str5;
        qj4Var.t = str3;
        qj4Var.f1 = ik4Var;
        if (i2 == 10) {
            qj4Var.o(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        qj4Var.h0 = new ek4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, qj4Var);
        int i13 = i4;
        qj4Var.X0 = i13;
        rj4 rj4Var2 = rj4Var == null ? (rj4) tl4.L.get(Long.valueOf(j5)) : rj4Var;
        if (rj4Var2 != null) {
            qj4Var.b = rj4Var2;
            qj4Var.d = j2;
            qj4Var.c = z;
            Utilities.d.b(new hj4(qj4Var, rj4Var2, b));
        }
        ik4Var.a(qj4Var);
        ik4Var.b((!qj4Var.j || i13 < 1048576) ? false : z4);
        if (z31.a) {
            StringBuilder p = g09.p("create load operation fileName=", str5, " documentName=");
            p.append(D(document));
            p.append(" size=");
            p.append(an.j0(qj4Var.c0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) qj4Var.f1.d).indexOf(qj4Var));
            p.append(" account=");
            rw2.w(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(qj4Var.X0);
            p.append(" stream=");
            p.append(rj4Var2);
            lk4.b(p.toString());
        }
        return qj4Var;
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            fk4 fk4Var = (fk4) this.x.get(str);
            xj4 xj4Var = fk4Var != null ? fk4Var.a : null;
            if (xj4Var != null) {
                N.a(xj4Var);
            }
            N.b(new wj4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            an.h3(new ak4(this, document, z, (byte) 1));
        } else {
            d0(document, z);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder s = jl4.s(t);
        s.append(z ? "p" : "");
        if (this.H.remove(s.toString()) != null) {
            getNotificationCenter().k(q28.j1, t);
        }
    }

    public final void e(TLRPC.Document document, nfa nfaVar, b3f b3fVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && b3fVar == null && nfaVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        xj4 xj4Var = null;
        if (fileLocation != null) {
            str2 = t(str, fileLocation);
        } else if (document != null) {
            str2 = t(null, document);
        } else if (nfaVar != null) {
            str2 = t(null, nfaVar);
        } else if (b3fVar != null) {
            str2 = t(null, b3fVar);
        }
        fk4 fk4Var = (fk4) this.x.remove(str2);
        byte b = 1;
        if (fk4Var != null) {
            xj4Var = fk4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (xj4Var != null) {
            N.a(xj4Var);
        }
        N.b(new wj4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        an.h3(new zj4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            an.h3(new ak4(this, document, z, (byte) 0));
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
            StringBuilder s = jl4.s(t);
            s.append(z ? "" : "p");
            String sb = s.toString();
            HashMap hashMap = this.H;
            if (hashMap.containsKey(sb)) {
                StringBuilder s2 = jl4.s(t);
                s2.append(z ? "p" : "");
                hashMap.put(s2.toString(), Boolean.TRUE);
                getNotificationCenter().k(q28.j1, t);
            }
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder s = jl4.s(t);
        s.append(z ? "p" : "");
        this.H.put(s.toString(), Boolean.TRUE);
        getNotificationCenter().k(q28.j1, t);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        tk4 tk4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? hh7.c5(document) ? 1 : hh7.W4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            tk4Var.getClass();
            tk4Var.i(new qk4(tk4Var, j, i2, i, str, 1));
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
            tk4Var.getClass();
            tk4Var.i(new qk4(tk4Var, j2, i3, r9, str, 1));
        }
    }

    public final void i(int i, TLRPC.Document document, nfa nfaVar, b3f b3fVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && b3fVar == null && nfaVar == null) {
            return;
        }
        N.b(new bk4((Object) this, (Object) (fileLocation != null ? t(str, fileLocation) : document != null ? t(null, document) : nfaVar != null ? t(null, nfaVar) : b3fVar != null ? t(null, b3fVar) : null), i, (byte) 0));
    }

    public final void i0(final ege egeVar, final String str) {
        final d34 d34Var = new d34(this, r0, (byte) 21);
        m28[] m28VarArr = {new m28() { // from class: uj4
            @Override // m28
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = q28.W1;
                String str2 = str;
                ege egeVar2 = egeVar;
                d34 d34Var2 = d34Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        egeVar2.a((TLRPC.InputFile) objArr[1]);
                        d34Var2.run();
                        return;
                    }
                    return;
                }
                if (i == q28.X1 && objArr[0] == str2) {
                    egeVar2.a(null);
                    d34Var2.run();
                }
            }
        }};
        getNotificationCenter().a(m28VarArr[0], q28.W1);
        getNotificationCenter().a(m28VarArr[0], q28.X1);
        k0(false, 67108864, str, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().L);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((hh7) arrayList2.get(i)).L(true);
            if (((hh7) arrayList2.get(i)).z0) {
                arrayList.add((hh7) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        an.h3(new d34(this, arrayList, (byte) 23));
    }

    public final void j0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        N.b(new Runnable() { // from class: ck4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                gk4 gk4Var = gk4.this;
                HashMap hashMap = gk4Var.y;
                ConcurrentHashMap concurrentHashMap = gk4Var.h;
                ConcurrentHashMap concurrentHashMap2 = gk4Var.n;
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
                zl4 zl4Var = new zl4(gk4Var.currentAccount, i, j2, str3, z4);
                vy5 vy5Var = gk4Var.I;
                if (vy5Var != null && j3 != 0) {
                    vy5Var.a(zl4Var, str3, 0L, j3, z4);
                    zl4Var = zl4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, zl4Var);
                } else {
                    concurrentHashMap.put(str3, zl4Var);
                }
                if (z3) {
                    zl4Var.E = true;
                }
                boolean z5 = z2;
                zl4Var.o = new dk4(gk4Var, z4, str3, z5);
                if (z5) {
                    int i2 = gk4Var.s;
                    if (i2 >= 1) {
                        gk4Var.f.add(zl4Var);
                        return;
                    } else {
                        gk4Var.s = i2 + 1;
                        zl4Var.c();
                        return;
                    }
                }
                int i3 = gk4Var.r;
                if (i3 >= 1) {
                    gk4Var.e.add(zl4Var);
                } else {
                    gk4Var.r = i3 + 1;
                    zl4Var.c();
                }
            }
        });
    }

    public final void k0(boolean z, int i, String str, boolean z2) {
        j0(str, z, z2, 0L, i, false);
    }

    public final int l(String str) {
        qj4 qj4Var;
        int i = 0;
        if (str != null && (qj4Var = (qj4) this.w.get(str)) != null && qj4Var.l) {
            qj4Var.l = false;
            i = 1;
            if (!qj4Var.m && qj4Var.c0 >= 10485760) {
                qj4Var.m = true;
                return 2;
            }
        }
        return i;
    }

    public final void m(ArrayList arrayList) {
        tk4 tk4Var = this.d;
        tk4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        wq1 wq1Var = new wq1(tk4Var, arrayList2, jArr, countDownLatch, (byte) 15);
        tk4Var.d();
        iv3 iv3Var = tk4Var.a;
        Handler handler = iv3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(wq1Var);
        } else {
            synchronized (iv3Var.b) {
                ArrayList arrayList3 = iv3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new hv3(1, 0L, wq1Var));
                } else {
                    iv3Var.a.postAtFrontOfQueue(wq1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            lk4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        g09.r(jArr[0], sb);
        boolean z = z31.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            lk4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final int n(String str) {
        zl4 zl4Var;
        int i = 0;
        if (str != null && (zl4Var = (zl4) this.h.get(str)) != null && zl4Var.T) {
            zl4Var.T = false;
            i = 1;
            if (!zl4Var.U && Math.max(zl4Var.t, zl4Var.G) >= 10485760) {
                zl4Var.U = true;
                return 2;
            }
        }
        return i;
    }

    public final void p(String str, boolean z, long j, long j2, Float f) {
        N.b(new tj4(this, z, str, j, j2, f));
    }

    public final float v(String str, float f) {
        qj4 qj4Var;
        if (!TextUtils.isEmpty(str) && (qj4Var = (qj4) this.w.get(str)) != null) {
            ArrayList arrayList = qj4Var.O;
            if (qj4Var.c0 != 0 && arrayList != null) {
                return (qj4Var.f((int) (r5 * f), r5, arrayList) / qj4Var.c0) + f;
            }
        }
        return 0.0f;
    }
}
