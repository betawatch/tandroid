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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ud4 extends bg0 {
    public static Pattern J;
    public static volatile zp3 K = new zp3("fileUploadQueue");
    public static SparseArray L = null;
    public static final ud4[] M = new ud4[4];
    public static final md4 N = new md4();
    public final HashMap E;
    public rp5 F;
    public int G;
    public final ConcurrentHashMap H;
    public final nd4 I;
    public int a;
    public final wd4[] b;
    public final wd4[] c;
    public final fe4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public ud4(int i) {
        super(i);
        this.b = new wd4[5];
        this.c = new wd4[5];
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
        this.I = new nd4(this, (byte) 0);
        this.d = new fe4(i);
        int i2 = 0;
        while (true) {
            wd4[] wd4VarArr = this.b;
            if (i2 >= wd4VarArr.length) {
                break;
            }
            wd4VarArr[i2] = new wd4(i, 0, K);
            this.c[i2] = new wd4(i, 1, K);
            i2++;
        }
        if (r11.a) {
            K.a(this.I);
            K.d(this.I, 10000L);
        }
    }

    public static File A(int i) {
        File file = (File) L.get(i);
        if (file == null && i != 4) {
            file = (File) L.get(4);
        }
        if (r11.b && file != null) {
            try {
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
            } catch (Exception unused) {
            }
        }
        return file;
    }

    public static String B(TLRPC.Document document) {
        String C = C(document);
        int lastIndexOf = C.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? C.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = document.mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public static String C(TLRPC.Document document) {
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
        String r = r(str3);
        return r != null ? r : "";
    }

    public static String D(String str) {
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

    public static String E(File file) {
        String name = file.getName();
        try {
            return name.substring(name.lastIndexOf(46) + 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static ee4 F(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof z77)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                ee4 ee4Var = new ee4();
                ee4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                ee4Var.c = 23;
                return ee4Var;
            }
            z77 z77Var = (z77) obj;
            ee4 ee4Var2 = new ee4();
            ee4Var2.b = z77Var.e1();
            ee4Var2.a = z77.B0(z77Var.k);
            ee4Var2.c = z77Var.D;
            ee4Var2.d = z77Var.S1();
            return ee4Var2;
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
            ee4 ee4Var3 = new ee4();
            ee4Var3.b = Integer.parseInt(matcher.group(1));
            ee4Var3.a = Long.parseLong(matcher.group(2));
            ee4Var3.c = Integer.parseInt(matcher.group(3));
            ee4Var3.d = Long.parseLong(matcher.group(4));
            return ee4Var3;
        } catch (Exception e) {
            zd4.g(e, true);
            return null;
        }
    }

    public static ud4 H(int i) {
        ud4 ud4Var;
        ud4[] ud4VarArr = M;
        ud4 ud4Var2 = ud4VarArr[i];
        if (ud4Var2 != null) {
            return ud4Var2;
        }
        synchronized (ud4.class) {
            ud4Var = ud4VarArr[i];
            if (ud4Var == null) {
                ud4Var = new ud4(i);
                ud4VarArr[i] = ud4Var;
            }
        }
        return ud4Var;
    }

    public static String I(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        return lastIndexOf != -1 ? str.substring(lastIndexOf + 1) : "";
    }

    public static File J(TLObject tLObject) {
        return L(tLObject, null, false, true);
    }

    public static File K(TLObject tLObject, String str, boolean z) {
        return L(tLObject, str, false, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File L(TLObject tLObject, String str, boolean z, boolean z2) {
        File A;
        int i;
        int i2;
        long j;
        long j2;
        int i3;
        File A2;
        long j3;
        int i4;
        int i5;
        String f;
        int i6 = 0;
        if (!z) {
            if (tLObject instanceof TLRPC.Document) {
                TLRPC.Document document = (TLRPC.Document) tLObject;
                if (!TextUtils.isEmpty(document.localPath)) {
                    return new File(document.localPath);
                }
                int i7 = document.key == null ? z77.P4(document) ? 1 : z77.J4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                A = A(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return L(x(((TLRPC.Photo) tLObject).sizes, gl.Z0(true), false, null, false), str, false, z2);
                }
                if (tLObject instanceof TLRPC.PhotoSize) {
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
                    if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                        A2 = null;
                    } else {
                        TLRPC.FileLocation fileLocation = photoSize.location;
                        if (fileLocation == null || fileLocation.key != null || ((fileLocation.volume_id == -2147483648L && fileLocation.local_id < 0) || photoSize.size < 0)) {
                            i6 = 4;
                            A2 = A(4);
                        } else {
                            A2 = A(0);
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
                        A2 = A(4);
                    } else {
                        A2 = A(0);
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
                            A = A(0);
                            j = j2;
                            i = i3;
                            i2 = i6;
                        }
                    }
                    A = A(4);
                    j2 = 0;
                    i3 = 0;
                    j = j2;
                    i = i3;
                    i2 = i6;
                } else if ((tLObject instanceof TLRPC.UserProfilePhoto) || (tLObject instanceof TLRPC.ChatPhoto)) {
                    A = "s".equals("s") ? A(4) : A(0);
                } else if (tLObject instanceof c3d) {
                    c3d c3dVar = (c3d) tLObject;
                    A = c3dVar.e.startsWith("image/") ? A(0) : c3dVar.e.startsWith("audio/") ? A(1) : c3dVar.e.startsWith("video/") ? A(2) : A(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof j3a)) {
                    A = A(4);
                } else {
                    i = 0;
                    i2 = 0;
                    A = null;
                    j = 0;
                }
                int i8 = (i5 << 16) + i4;
                j = j3;
                i = i8;
                A = A2;
                i2 = i6;
            }
            return A != null ? new File("") : (j == 0 || (f = H(dgc.t0).d.f(i, i2, j, z2)) == null) ? new File(A, s(str, tLObject)) : new File(f);
        }
        A = A(4);
        j = 0;
        i = 0;
        i2 = 0;
        if (A != null) {
        }
    }

    public static File M(TLObject tLObject, boolean z) {
        return L(tLObject, null, z, true);
    }

    public static File N(TLRPC.Message message) {
        return O(message, false, true);
    }

    public static File O(TLRPC.Message message, boolean z, boolean z2) {
        TLRPC.PhotoSize x;
        TLRPC.PhotoSize x2;
        TLRPC.PhotoSize x3;
        if (message == null) {
            return new File("");
        }
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.Photo photo = message.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (x3 = x(arrayList, gl.Z0(false), false, null, false)) != null) {
                    return L(x3, null, z, z2);
                }
            }
        } else {
            if (z77.n1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return L(z77.n1(message).document, null, z || z77.n1(message).ttl_seconds != 0, z2);
            }
            if (z77.n1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = z77.n1(message).photo.sizes;
                if (arrayList2.size() > 0 && (x2 = x(arrayList2, gl.Z0(true), false, null, true)) != null) {
                    return L(x2, null, z || z77.n1(message).ttl_seconds != 0, z2);
                }
            } else if (z77.n1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (z77.n1(message).webpage.document != null) {
                    return L(z77.n1(message).webpage.document, null, z, z2);
                }
                if (z77.n1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = z77.n1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (x = x(arrayList3, gl.Z0(false), false, null, false)) != null) {
                        return L(x, null, z, z2);
                    }
                }
            } else if (z77.n1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return L(((TLRPC.TL_messageMediaInvoice) z77.n1(message)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File P(TLRPC.Message message) {
        return O(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize S(ArrayList arrayList) {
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

    public static TLRPC.VideoSize T(TLRPC.Photo photo) {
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

    public static boolean W(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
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
            zd4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) L.get(i);
    }

    public static boolean n(int i, long j) {
        boolean p = dgc.h(k5.a(i).a).p();
        if (j >= 2097152000) {
            return j < 4194304000L && p;
        }
        return true;
    }

    public static void p(GZIPInputStream gZIPInputStream, File file) {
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

    public static void q(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        K.c(new jd4(arrayList, i));
    }

    public static String r(String str) {
        return str != null ? str.replaceAll("[\u0001-\u001f<>\u202e:\"/\\\\|?*\u007f]+", "").trim() : str;
    }

    public static String s(String str, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            String C = C(document);
            int lastIndexOf = C.lastIndexOf(46);
            String substring = lastIndexOf != -1 ? C.substring(lastIndexOf) : "";
            if (substring.length() <= 1) {
                substring = D(document.mime_type);
            }
            int length = substring.length();
            int i = document.dc_id;
            if (length > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                return rw6.q(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof j3a) {
            TLRPC.TL_secureFile tL_secureFile = ((j3a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return rw6.q(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return rw6.q(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof c3d) {
            c3d c3dVar = (c3d) tLObject;
            return Utilities.a(c3dVar.a) + "." + hq5.x(c3dVar.a, I(c3dVar.e));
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
                    return "s".equals("s") ? s(str, userProfilePhoto.photo_small) : s(str, userProfilePhoto.photo_big);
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
                    return "s".equals(null) ? s(str, chatPhoto.photo_small) : s(str, chatPhoto.photo_big);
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

    public static String t(TLObject tLObject) {
        return s(null, tLObject);
    }

    public static TLRPC.PhotoSize v(int i, ArrayList arrayList) {
        return x(arrayList, i, false, null, false);
    }

    public static TLRPC.PhotoSize w(int i, ArrayList arrayList, boolean z) {
        return x(arrayList, i, z, null, false);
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
    public static TLRPC.PhotoSize x(ArrayList arrayList, int i, boolean z, TLRPC.PhotoSize photoSize, boolean z2) {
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

    public static TLRPC.VideoSize y(int i, ArrayList arrayList) {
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

    public final int G(Object obj) {
        int i = this.G;
        this.G = i + 1;
        this.H.put(Integer.valueOf(i), obj);
        return i;
    }

    public final int Q(int i) {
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

    public final void R(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().I);
        for (int i = 0; i < arrayList.size(); i++) {
            ((z77) arrayList.get(i)).Q = true;
        }
    }

    public final boolean U(String str) {
        return str != null && this.x.containsKey(str);
    }

    public final boolean V(TLRPC.Document document, boolean z) {
        if (document == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(s(null, document));
        sb.append(z ? "p" : "");
        return this.E.containsKey(sb.toString());
    }

    public final void X(iq5 iq5Var, Object obj, String str, int i, int i2) {
        if (iq5Var == null) {
            return;
        }
        Y(iq5Var.i, iq5Var.h, iq5Var.v, iq5Var.f, iq5Var, obj, str, iq5Var.r(), i, (i2 != 0 || (iq5Var.c == null && (iq5Var.k == null || iq5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, ld4] */
    public final void Y(final TLRPC.Document document, final j3a j3aVar, final c3d c3dVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final iq5 iq5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = s(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = s(null, document);
            } else if (c3dVar != null) {
                str2 = s(null, c3dVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: ld4
            @Override // java.lang.Runnable
            public final void run() {
                ud4.this.a0(document, j3aVar, c3dVar, tL_fileLocationToBeDeprecated, iq5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            td4 td4Var = new td4();
            td4Var.a = r0;
            this.x.put(str3, td4Var);
        }
        K.c(r0);
    }

    public final void Z(TLRPC.Document document, Object obj, int i, int i2) {
        if (document == null) {
            return;
        }
        Y(document, null, null, null, null, obj, null, 0L, i, (i2 != 0 || document.key == null) ? i2 : 1);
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
    public final ed4 a0(TLRPC.Document document, j3a j3aVar, c3d c3dVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, iq5 iq5Var, Object obj, String str, long j, int i, fd4 fd4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        ed4 ed4Var;
        int i6;
        ed4 ed4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File A;
        String str3;
        File file2;
        boolean z2;
        ee4 F;
        File file3;
        z77 z77Var;
        String str4;
        boolean z3;
        z77 z77Var2;
        File A2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String s = tL_fileLocationToBeDeprecated != null ? s(str, tL_fileLocationToBeDeprecated) : j3aVar != null ? s(null, j3aVar) : document != null ? s(null, document) : c3dVar != null ? s(null, c3dVar) : null;
        if (s == null || s.contains("-2147483648")) {
            return null;
        }
        if (s.startsWith("0_0")) {
            zd4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(s) || s.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(s, new td4());
        }
        if (document != null && (obj instanceof z77)) {
            z77 z77Var3 = (z77) obj;
            if (z77Var3.P && !z77Var3.M2()) {
                sr3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document F0 = z77Var3.F0();
                if (F0 != null) {
                    gl.d3(new pr3(downloadController, F0, z77Var3, (byte) 0));
                }
            }
        }
        ed4 ed4Var3 = (ed4) concurrentHashMap.get(s);
        int Q = Q(i);
        if (ed4Var3 != null) {
            if (i2 != 10 && ed4Var3.y) {
                ed4Var3.o(false);
            }
            ed4Var3.V0 = Q > 0 ? i3 : 0;
            ed4Var3.b = fd4Var;
            ed4Var3.d = j2;
            ed4Var3.c = z;
            Utilities.d.c(new vc4(ed4Var3, fd4Var, (byte) 0));
            if (ed4Var3.W0 != Q) {
                ed4Var3.W0 = Q;
            } else {
                i3 = 0;
            }
            ed4Var3.e1.a(ed4Var3);
            sd4 sd4Var = ed4Var3.g0;
            if (sd4Var != null) {
                long j6 = ed4Var3.a0;
                long j7 = ed4Var3.b0;
                if (j6 != j7 && j7 > 0) {
                    sd4Var.a(ed4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                ed4Var3.e1.b(false);
            }
            return ed4Var3;
        }
        File A3 = A(4);
        int i9 = 3;
        if (j3aVar != null) {
            obj2 = obj;
            i4 = Q;
            i5 = 4;
            str2 = s;
            file = A3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            ed4Var = new ed4(j3aVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = Q;
            i5 = 4;
            str2 = s;
            file = A3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            ed4Var = new ed4(iq5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = Q;
            i5 = 4;
            str2 = s;
            file = A3;
            if (document != null) {
                ed4Var2 = new ed4(obj2, document);
                if (z77.P4(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean J4 = z77.J4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (J4) {
                        i9 = 2;
                    }
                }
                if (!z77.h4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    ed4Var = ed4Var2;
                }
            } else {
                if (c3dVar != null) {
                    ed4Var2 = new ed4(this.currentAccount, c3dVar);
                    if (c3dVar.b != null) {
                        i6 = 4;
                        ed4Var = ed4Var2;
                    } else if (c3dVar.e.equals("audio/ogg")) {
                        ed4Var = ed4Var2;
                        i6 = i3;
                    } else {
                        if (c3dVar.e.startsWith("video/")) {
                            ed4Var = ed4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!z77.r3(c3dVar) && c3dVar.e.startsWith("image/")) {
                            ed4Var = ed4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    ed4Var = ed4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            ed4Var = ed4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(ed4Var.U - 1, i5, 0);
        boolean z5 = obj2 instanceof TL_stories.StoryItem;
        wd4 wd4Var = (ed4Var.b0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                ed4Var.n0 = i3;
                ed4Var.o0 = false;
            }
            str3 = str2;
            A = file;
            j5 = j3;
        } else if (j3 != 0) {
            String f = this.d.f(i7, i6, j3, true);
            int i10 = i7;
            j5 = j3;
            if (f != null) {
                File file4 = new File(f);
                if (file4.exists()) {
                    String name = file4.getName();
                    file2 = file4.getParentFile();
                    str3 = name;
                    z2 = true;
                    if (z2) {
                        A = A(i6);
                        if (z5) {
                            File A4 = A(6);
                            if (A4 != null) {
                                A = A4;
                                z3 = true;
                            }
                            z3 = false;
                        } else {
                            if ((i6 == 0 || i6 == 2) && !r11.b && (F = F(obj2)) != null) {
                                long j10 = F.a;
                                if (!getMessagesController().E2(j10) && !bh3.B(j10)) {
                                    if (obj2 instanceof z77) {
                                        z77 z77Var4 = (z77) obj2;
                                        if (!z77Var4.g4()) {
                                            file3 = A;
                                            if (!z77.Q4(z77Var4.k) && !z77Var4.M2() && !z77Var4.k.noforwards) {
                                                z77Var = z77Var4;
                                                if (c4f.d(j10 < 0 ? 1 : ae2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, z77Var, this.currentAccount)) {
                                                    A = i6 == 0 ? A(100) : A(101);
                                                    if (A == null) {
                                                        A = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(C(document)) && (obj2 instanceof z77)) {
                                                z77Var2 = (z77) obj2;
                                                if (z77Var2.U2() && !z77Var2.g4() && !z77.Q4(z77Var2.k)) {
                                                    String C = C(document);
                                                    A2 = A(5);
                                                    str4 = C;
                                                    if (A2 == null) {
                                                        A = A2;
                                                        z3 = true;
                                                    } else {
                                                        z3 = false;
                                                        A = file3;
                                                    }
                                                    if (z3) {
                                                        ed4Var.c1 = new vx(j5, i10, i6);
                                                    }
                                                    str3 = str4;
                                                }
                                            }
                                            A = file3;
                                            str4 = str2;
                                            z3 = false;
                                            if (z3) {
                                            }
                                            str3 = str4;
                                        }
                                    } else {
                                        file3 = A;
                                        int i11 = F.c;
                                        if (i11 != 5 && i11 != 13 && i11 != 2) {
                                            z77Var = null;
                                            if (c4f.d(j10 < 0 ? 1 : ae2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, z77Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(C(document))) {
                                            z77Var2 = (z77) obj2;
                                            if (z77Var2.U2()) {
                                                String C2 = C(document);
                                                A2 = A(5);
                                                str4 = C2;
                                                if (A2 == null) {
                                                }
                                                if (z3) {
                                                }
                                                str3 = str4;
                                            }
                                        }
                                        A = file3;
                                        str4 = str2;
                                        z3 = false;
                                        if (z3) {
                                        }
                                        str3 = str4;
                                    }
                                }
                            }
                            file3 = A;
                            if (!TextUtils.isEmpty(C(document))) {
                            }
                            A = file3;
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
                        A = file2;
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
            A = A(i6);
            str3 = str2;
        }
        int i12 = this.currentAccount;
        ed4Var.T0 = A;
        ed4Var.U0 = file;
        ed4Var.R = i12;
        String str5 = str2;
        ed4Var.r = str5;
        ed4Var.s = str3;
        ed4Var.e1 = wd4Var;
        if (i2 == 10) {
            ed4Var.o(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        ed4Var.g0 = new sd4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, ed4Var);
        int i13 = i4;
        ed4Var.W0 = i13;
        fd4 fd4Var2 = fd4Var == null ? (fd4) ef4.I.get(Long.valueOf(j5)) : fd4Var;
        if (fd4Var2 != null) {
            ed4Var.b = fd4Var2;
            ed4Var.d = j2;
            ed4Var.c = z;
            Utilities.d.c(new vc4(ed4Var, fd4Var2, b));
        }
        wd4Var.a(ed4Var);
        wd4Var.b((!ed4Var.j || i13 < 1048576) ? false : z4);
        if (r11.a) {
            StringBuilder p = zo8.p("create load operation fileName=", str5, " documentName=");
            p.append(C(document));
            p.append(" size=");
            p.append(gl.j0(ed4Var.b0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) ed4Var.e1.d).indexOf(ed4Var));
            p.append(" account=");
            et2.v(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(ed4Var.W0);
            p.append(" stream=");
            p.append(fd4Var2);
            zd4.b(p.toString());
        }
        return ed4Var;
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        K.c(new kd7((Object) this, z, (Object) str, (byte) 18));
    }

    public final void b0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            gl.d3(new od4(this, document, z, (byte) 1));
        } else {
            c0(document, z);
        }
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            td4 td4Var = (td4) this.x.get(str);
            ld4 ld4Var = td4Var != null ? td4Var.a : null;
            if (ld4Var != null) {
                K.a(ld4Var);
            }
            K.c(new kd4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder s2 = nf4.s(s);
        s2.append(z ? "p" : "");
        if (this.E.remove(s2.toString()) != null) {
            getNotificationCenter().k(or7.h1, s);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            gl.d3(new od4(this, document, z, (byte) 0));
        } else {
            f0(document, z);
        }
    }

    public final void e(TLRPC.Document document, j3a j3aVar, c3d c3dVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && c3dVar == null && j3aVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        ld4 ld4Var = null;
        if (fileLocation != null) {
            str2 = s(str, fileLocation);
        } else if (document != null) {
            str2 = s(null, document);
        } else if (j3aVar != null) {
            str2 = s(null, j3aVar);
        } else if (c3dVar != null) {
            str2 = s(null, c3dVar);
        }
        td4 td4Var = (td4) this.x.remove(str2);
        byte b = 1;
        if (td4Var != null) {
            ld4Var = td4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (ld4Var != null) {
            K.a(ld4Var);
        }
        K.c(new kd4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        gl.d3(new nd4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z) {
        if (document != null) {
            String s = s(null, document);
            StringBuilder s2 = nf4.s(s);
            s2.append(z ? "" : "p");
            String sb = s2.toString();
            HashMap hashMap = this.E;
            if (hashMap.containsKey(sb)) {
                StringBuilder s3 = nf4.s(s);
                s3.append(z ? "p" : "");
                hashMap.put(s3.toString(), Boolean.TRUE);
                getNotificationCenter().k(or7.h1, s);
            }
        }
    }

    public final void f(TLRPC.PhotoSize photoSize) {
        e(null, null, null, photoSize.location, null, null);
    }

    public final void f0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder s2 = nf4.s(s);
        s2.append(z ? "p" : "");
        this.E.put(s2.toString(), Boolean.TRUE);
        getNotificationCenter().k(or7.h1, s);
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        fe4 fe4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? z77.P4(document) ? 1 : z77.J4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            fe4Var.getClass();
            fe4Var.h(new de4(fe4Var, j, i2, i, str, 1));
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
            fe4Var.getClass();
            fe4Var.h(new de4(fe4Var, j2, i3, r9, str, 1));
        }
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(final vhc vhcVar, final String str) {
        final h14 h14Var = new h14(this, r0, (byte) 16);
        kr7[] kr7VarArr = {new kr7() { // from class: id4
            @Override // kr7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = or7.U1;
                String str2 = str;
                vhc vhcVar2 = vhcVar;
                h14 h14Var2 = h14Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        vhcVar2.a((TLRPC.InputFile) objArr[1]);
                        h14Var2.run();
                        return;
                    }
                    return;
                }
                if (i == or7.V1 && objArr[0] == str2) {
                    vhcVar2.a(null);
                    h14Var2.run();
                }
            }
        }};
        getNotificationCenter().a(kr7VarArr[0], or7.U1);
        getNotificationCenter().a(kr7VarArr[0], or7.V1);
        j0(false, 67108864, str, false);
    }

    public final void i(int i, TLRPC.Document document, j3a j3aVar, c3d c3dVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && c3dVar == null && j3aVar == null) {
            return;
        }
        K.c(new pd4((Object) this, (Object) (fileLocation != null ? s(str, fileLocation) : document != null ? s(null, document) : j3aVar != null ? s(null, j3aVar) : c3dVar != null ? s(null, c3dVar) : null), i, (byte) 0));
    }

    public final void i0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        K.c(new Runnable() { // from class: qd4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                ud4 ud4Var = ud4.this;
                HashMap hashMap = ud4Var.y;
                ConcurrentHashMap concurrentHashMap = ud4Var.h;
                ConcurrentHashMap concurrentHashMap2 = ud4Var.n;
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
                kf4 kf4Var = new kf4(ud4Var.currentAccount, i, j2, str3, z4);
                rp5 rp5Var = ud4Var.F;
                if (rp5Var != null && j3 != 0) {
                    rp5Var.a(kf4Var, str3, 0L, j3, z4);
                    kf4Var = kf4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, kf4Var);
                } else {
                    concurrentHashMap.put(str3, kf4Var);
                }
                if (z3) {
                    kf4Var.E = true;
                }
                boolean z5 = z2;
                kf4Var.o = new rd4(ud4Var, z4, str3, z5);
                if (z5) {
                    int i2 = ud4Var.s;
                    if (i2 >= 1) {
                        ud4Var.f.add(kf4Var);
                        return;
                    } else {
                        ud4Var.s = i2 + 1;
                        kf4Var.c();
                        return;
                    }
                }
                int i3 = ud4Var.r;
                if (i3 >= 1) {
                    ud4Var.e.add(kf4Var);
                } else {
                    ud4Var.r = i3 + 1;
                    kf4Var.c();
                }
            }
        });
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().I);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((z77) arrayList2.get(i)).K(true);
            if (((z77) arrayList2.get(i)).z0) {
                arrayList.add((z77) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        gl.d3(new h14(this, arrayList, (byte) 18));
    }

    public final void j0(boolean z, int i, String str, boolean z2) {
        i0(str, z, z2, 0L, i, false);
    }

    public final boolean l(String str) {
        ed4 ed4Var;
        if (str == null || (ed4Var = (ed4) this.w.get(str)) == null || !ed4Var.l) {
            return false;
        }
        ed4Var.l = false;
        return true;
    }

    public final void m(ArrayList arrayList) {
        fe4 fe4Var = this.d;
        fe4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        po1 po1Var = new po1(fe4Var, arrayList2, jArr, countDownLatch, (byte) 17);
        fe4Var.d();
        zp3 zp3Var = fe4Var.a;
        Handler handler = zp3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(po1Var);
        } else {
            synchronized (zp3Var.b) {
                ArrayList arrayList3 = zp3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new yp3(1, 0L, po1Var));
                } else {
                    zp3Var.a.postAtFrontOfQueue(po1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            zd4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        zo8.q(jArr[0], sb);
        boolean z = r11.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            zd4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final void o(String str, boolean z, long j, long j2, Float f) {
        K.c(new hd4(this, z, str, j, j2, f));
    }

    public final float u(String str, float f) {
        ed4 ed4Var;
        if (!TextUtils.isEmpty(str) && (ed4Var = (ed4) this.w.get(str)) != null) {
            ArrayList arrayList = ed4Var.N;
            if (ed4Var.b0 != 0 && arrayList != null) {
                return (ed4Var.f((int) (r5 * f), r5, arrayList) / ed4Var.b0) + f;
            }
        }
        return 0.0f;
    }

    public final void z(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().H);
        for (int i = 0; i < arrayList.size(); i++) {
            ((z77) arrayList.get(i)).Q = true;
        }
    }
}
