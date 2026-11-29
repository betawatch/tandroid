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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class ad4 extends rg0 {
    public static Pattern J;
    public static volatile aq3 K = new aq3("fileUploadQueue");
    public static SparseArray L = null;
    public static final ad4[] M = new ad4[4];
    public static final sc4 N = new sc4();
    public final HashMap E;
    public mo5 F;
    public int G;
    public final ConcurrentHashMap H;
    public final tc4 I;
    public int a;
    public final cd4[] b;
    public final cd4[] c;
    public final ld4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public ad4(int i) {
        super(i);
        this.b = new cd4[5];
        this.c = new cd4[5];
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
        this.I = new tc4(this, (byte) 0);
        this.d = new ld4(i);
        int i2 = 0;
        while (true) {
            cd4[] cd4VarArr = this.b;
            if (i2 >= cd4VarArr.length) {
                break;
            }
            cd4VarArr[i2] = new cd4(i, 0, K);
            this.c[i2] = new cd4(i, 1, K);
            i2++;
        }
        if (f21.a) {
            K.a(this.I);
            K.d(this.I, 10000L);
        }
    }

    public static String A(TLRPC.Document document) {
        String B = B(document);
        int lastIndexOf = B.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? B.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = document.mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public static String B(TLRPC.Document document) {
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
        String q = q(str3);
        return q != null ? q : "";
    }

    public static String C(String str) {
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

    public static String D(File file) {
        String name = file.getName();
        try {
            return name.substring(name.lastIndexOf(46) + 1);
        } catch (Exception unused) {
            return "";
        }
    }

    public static kd4 E(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof s67)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                kd4 kd4Var = new kd4();
                kd4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                kd4Var.c = 23;
                return kd4Var;
            }
            s67 s67Var = (s67) obj;
            kd4 kd4Var2 = new kd4();
            kd4Var2.b = s67Var.e1();
            kd4Var2.a = s67.B0(s67Var.k);
            kd4Var2.c = s67Var.D;
            kd4Var2.d = s67Var.S1();
            return kd4Var2;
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
            kd4 kd4Var3 = new kd4();
            kd4Var3.b = Integer.parseInt(matcher.group(1));
            kd4Var3.a = Long.parseLong(matcher.group(2));
            kd4Var3.c = Integer.parseInt(matcher.group(3));
            kd4Var3.d = Long.parseLong(matcher.group(4));
            return kd4Var3;
        } catch (Exception e) {
            fd4.g(e, true);
            return null;
        }
    }

    public static ad4 G(int i) {
        ad4 ad4Var;
        ad4[] ad4VarArr = M;
        ad4 ad4Var2 = ad4VarArr[i];
        if (ad4Var2 != null) {
            return ad4Var2;
        }
        synchronized (ad4.class) {
            ad4Var = ad4VarArr[i];
            if (ad4Var == null) {
                ad4Var = new ad4(i);
                ad4VarArr[i] = ad4Var;
            }
        }
        return ad4Var;
    }

    public static String H(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        return lastIndexOf != -1 ? str.substring(lastIndexOf + 1) : "";
    }

    public static File I(TLObject tLObject) {
        return J(tLObject, null, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File J(TLObject tLObject, String str, boolean z, boolean z2) {
        File z3;
        int i;
        int i2;
        long j;
        long j2;
        int i3;
        File z4;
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
                int i7 = document.key == null ? s67.P4(document) ? 1 : s67.J4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                z3 = z(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return J(w(((TLRPC.Photo) tLObject).sizes, hm.Y0(true), false, null, false), str, false, z2);
                }
                if (tLObject instanceof TLRPC.PhotoSize) {
                    TLRPC.PhotoSize photoSize = (TLRPC.PhotoSize) tLObject;
                    if ((photoSize instanceof TLRPC.TL_photoStrippedSize) || (photoSize instanceof TLRPC.TL_photoPathSize)) {
                        z4 = null;
                    } else {
                        TLRPC.FileLocation fileLocation = photoSize.location;
                        if (fileLocation == null || fileLocation.key != null || ((fileLocation.volume_id == -2147483648L && fileLocation.local_id < 0) || photoSize.size < 0)) {
                            i6 = 4;
                            z4 = z(4);
                        } else {
                            z4 = z(0);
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
                        z4 = z(4);
                    } else {
                        z4 = z(0);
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
                            z3 = z(0);
                            j = j2;
                            i = i3;
                            i2 = i6;
                        }
                    }
                    z3 = z(4);
                    j2 = 0;
                    i3 = 0;
                    j = j2;
                    i = i3;
                    i2 = i6;
                } else if ((tLObject instanceof TLRPC.UserProfilePhoto) || (tLObject instanceof TLRPC.ChatPhoto)) {
                    z3 = "s".equals("s") ? z(4) : z(0);
                } else if (tLObject instanceof r0d) {
                    r0d r0dVar = (r0d) tLObject;
                    z3 = r0dVar.e.startsWith("image/") ? z(0) : r0dVar.e.startsWith("audio/") ? z(1) : r0dVar.e.startsWith("video/") ? z(2) : z(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof h1a)) {
                    z3 = z(4);
                } else {
                    i = 0;
                    i2 = 0;
                    z3 = null;
                    j = 0;
                }
                int i8 = (i5 << 16) + i4;
                j = j3;
                i = i8;
                z3 = z4;
                i2 = i6;
            }
            return z3 != null ? new File("") : (j == 0 || (f = G(aec.t0).d.f(i, i2, j, z2)) == null) ? new File(z3, r(str, tLObject)) : new File(f);
        }
        z3 = z(4);
        j = 0;
        i = 0;
        i2 = 0;
        if (z3 != null) {
        }
    }

    public static File K(TLObject tLObject, boolean z) {
        return J(tLObject, null, z, true);
    }

    public static File L(TLRPC.Message message) {
        return M(message, false, true);
    }

    public static File M(TLRPC.Message message, boolean z, boolean z2) {
        TLRPC.PhotoSize w;
        TLRPC.PhotoSize w2;
        TLRPC.PhotoSize w3;
        if (message == null) {
            return new File("");
        }
        if (message instanceof TLRPC.TL_messageService) {
            TLRPC.Photo photo = message.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (w3 = w(arrayList, hm.Y0(false), false, null, false)) != null) {
                    return J(w3, null, z, z2);
                }
            }
        } else {
            if (s67.n1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return J(s67.n1(message).document, null, z || s67.n1(message).ttl_seconds != 0, z2);
            }
            if (s67.n1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = s67.n1(message).photo.sizes;
                if (arrayList2.size() > 0 && (w2 = w(arrayList2, hm.Y0(true), false, null, true)) != null) {
                    return J(w2, null, z || s67.n1(message).ttl_seconds != 0, z2);
                }
            } else if (s67.n1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (s67.n1(message).webpage.document != null) {
                    return J(s67.n1(message).webpage.document, null, z, z2);
                }
                if (s67.n1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = s67.n1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (w = w(arrayList3, hm.Y0(false), false, null, false)) != null) {
                        return J(w, null, z, z2);
                    }
                }
            } else if (s67.n1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return J(((TLRPC.TL_messageMediaInvoice) s67.n1(message)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File N(TLRPC.Message message) {
        return M(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize Q(ArrayList arrayList) {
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

    public static TLRPC.VideoSize R(TLRPC.Photo photo) {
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

    public static boolean U(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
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
            fd4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File j(int i) {
        return (File) L.get(i);
    }

    public static boolean m(int i, long j) {
        boolean p = aec.h(k5.a(i).a).p();
        if (j >= 2097152000) {
            return j < 4194304000L && p;
        }
        return true;
    }

    public static void o(GZIPInputStream gZIPInputStream, File file) {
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

    public static void p(int i, ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            return;
        }
        K.c(new pc4(arrayList, i));
    }

    public static String q(String str) {
        return str != null ? str.replaceAll("[\u0001-\u001f<>\u202e:\"/\\\\|?*\u007f]+", "").trim() : str;
    }

    public static String r(String str, TLObject tLObject) {
        if (tLObject instanceof TLRPC.Document) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            String B = B(document);
            int lastIndexOf = B.lastIndexOf(46);
            String substring = lastIndexOf != -1 ? B.substring(lastIndexOf) : "";
            if (substring.length() <= 1) {
                substring = C(document.mime_type);
            }
            int length = substring.length();
            int i = document.dc_id;
            if (length > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                return ow6.p(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof h1a) {
            TLRPC.TL_secureFile tL_secureFile = ((h1a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return ow6.p(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return ow6.p(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof r0d) {
            r0d r0dVar = (r0d) tLObject;
            return Utilities.a(r0dVar.a) + "." + dp5.x(r0dVar.a, H(r0dVar.e));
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
                    return "s".equals("s") ? r(str, userProfilePhoto.photo_small) : r(str, userProfilePhoto.photo_big);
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
                    return "s".equals(null) ? r(str, chatPhoto.photo_small) : r(str, chatPhoto.photo_big);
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

    public static String s(TLObject tLObject) {
        return r(null, tLObject);
    }

    public static TLRPC.PhotoSize u(int i, ArrayList arrayList) {
        return w(arrayList, i, false, null, false);
    }

    public static TLRPC.PhotoSize v(int i, ArrayList arrayList, boolean z) {
        return w(arrayList, i, z, null, false);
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
    public static TLRPC.PhotoSize w(ArrayList arrayList, int i, boolean z, TLRPC.PhotoSize photoSize, boolean z2) {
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

    public static TLRPC.VideoSize x(int i, ArrayList arrayList) {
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

    public static File z(int i) {
        File file = (File) L.get(i);
        if (file == null && i != 4) {
            file = (File) L.get(4);
        }
        if (f21.b && file != null) {
            try {
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
            } catch (Exception unused) {
            }
        }
        return file;
    }

    public final int F(Object obj) {
        int i = this.G;
        this.G = i + 1;
        this.H.put(Integer.valueOf(i), obj);
        return i;
    }

    public final int O(int i) {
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

    public final void P(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().I);
        for (int i = 0; i < arrayList.size(); i++) {
            ((s67) arrayList.get(i)).Q = true;
        }
    }

    public final boolean S(String str) {
        return str != null && this.x.containsKey(str);
    }

    public final boolean T(TLRPC.Document document, boolean z) {
        if (document == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(r(null, document));
        sb.append(z ? "p" : "");
        return this.E.containsKey(sb.toString());
    }

    public final void V(ep5 ep5Var, Object obj, String str, int i, int i2) {
        if (ep5Var == null) {
            return;
        }
        W(ep5Var.i, ep5Var.h, ep5Var.v, ep5Var.f, ep5Var, obj, str, ep5Var.r(), i, (i2 != 0 || (ep5Var.c == null && (ep5Var.k == null || ep5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, rc4] */
    public final void W(final TLRPC.Document document, final h1a h1aVar, final r0d r0dVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final ep5 ep5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = r(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = r(null, document);
            } else if (r0dVar != null) {
                str2 = r(null, r0dVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: rc4
            @Override // java.lang.Runnable
            public final void run() {
                ad4.this.Y(document, h1aVar, r0dVar, tL_fileLocationToBeDeprecated, ep5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            zc4 zc4Var = new zc4();
            zc4Var.a = r0;
            this.x.put(str3, zc4Var);
        }
        K.c(r0);
    }

    public final void X(TLRPC.Document document, Object obj, int i, int i2) {
        if (document == null) {
            return;
        }
        W(document, null, null, null, null, obj, null, 0L, i, (i2 != 0 || document.key == null) ? i2 : 1);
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
    public final kc4 Y(TLRPC.Document document, h1a h1aVar, r0d r0dVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, ep5 ep5Var, Object obj, String str, long j, int i, lc4 lc4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        kc4 kc4Var;
        int i6;
        kc4 kc4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File z2;
        String str3;
        File file2;
        boolean z3;
        kd4 E;
        File file3;
        s67 s67Var;
        String str4;
        boolean z4;
        s67 s67Var2;
        File z5;
        boolean z6;
        ConcurrentHashMap concurrentHashMap = this.w;
        String r = tL_fileLocationToBeDeprecated != null ? r(str, tL_fileLocationToBeDeprecated) : h1aVar != null ? r(null, h1aVar) : document != null ? r(null, document) : r0dVar != null ? r(null, r0dVar) : null;
        if (r == null || r.contains("-2147483648")) {
            return null;
        }
        if (r.startsWith("0_0")) {
            fd4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(r) || r.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(r, new zc4());
        }
        if (document != null && (obj instanceof s67)) {
            s67 s67Var3 = (s67) obj;
            if (s67Var3.P && !s67Var3.M2()) {
                sr3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document F0 = s67Var3.F0();
                if (F0 != null) {
                    hm.c3(new pr3(downloadController, F0, s67Var3, (byte) 0));
                }
            }
        }
        kc4 kc4Var3 = (kc4) concurrentHashMap.get(r);
        int O = O(i);
        if (kc4Var3 != null) {
            if (i2 != 10 && kc4Var3.y) {
                kc4Var3.o(false);
            }
            kc4Var3.V0 = O > 0 ? i3 : 0;
            kc4Var3.b = lc4Var;
            kc4Var3.d = j2;
            kc4Var3.c = z;
            Utilities.d.c(new bc4(kc4Var3, lc4Var, (byte) 0));
            if (kc4Var3.W0 != O) {
                kc4Var3.W0 = O;
            } else {
                i3 = 0;
            }
            kc4Var3.e1.a(kc4Var3);
            yc4 yc4Var = kc4Var3.g0;
            if (yc4Var != null) {
                long j6 = kc4Var3.a0;
                long j7 = kc4Var3.b0;
                if (j6 != j7 && j7 > 0) {
                    yc4Var.a(kc4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                kc4Var3.e1.b(false);
            }
            return kc4Var3;
        }
        File z7 = z(4);
        int i9 = 3;
        if (h1aVar != null) {
            obj2 = obj;
            i4 = O;
            i5 = 4;
            str2 = r;
            file = z7;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            kc4Var = new kc4(h1aVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = O;
            i5 = 4;
            str2 = r;
            file = z7;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            kc4Var = new kc4(ep5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = O;
            i5 = 4;
            str2 = r;
            file = z7;
            if (document != null) {
                kc4Var2 = new kc4(obj2, document);
                if (s67.P4(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean J4 = s67.J4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (J4) {
                        i9 = 2;
                    }
                }
                if (!s67.h4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    kc4Var = kc4Var2;
                }
            } else {
                if (r0dVar != null) {
                    kc4Var2 = new kc4(this.currentAccount, r0dVar);
                    if (r0dVar.b != null) {
                        i6 = 4;
                        kc4Var = kc4Var2;
                    } else if (r0dVar.e.equals("audio/ogg")) {
                        kc4Var = kc4Var2;
                        i6 = i3;
                    } else {
                        if (r0dVar.e.startsWith("video/")) {
                            kc4Var = kc4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!s67.r3(r0dVar) && r0dVar.e.startsWith("image/")) {
                            kc4Var = kc4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    kc4Var = kc4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            kc4Var = kc4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(kc4Var.U - 1, i5, 0);
        boolean z8 = obj2 instanceof TL_stories.StoryItem;
        cd4 cd4Var = (kc4Var.b0 > 20971520 || z8) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z8) {
            if (i2 == 2) {
                kc4Var.n0 = i3;
                kc4Var.o0 = false;
            }
            str3 = str2;
            z2 = file;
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
                    z3 = true;
                    if (z3) {
                        z2 = z(i6);
                        if (z8) {
                            File z9 = z(6);
                            if (z9 != null) {
                                z2 = z9;
                                z4 = true;
                            }
                            z4 = false;
                        } else {
                            if ((i6 == 0 || i6 == 2) && !f21.b && (E = E(obj2)) != null) {
                                long j10 = E.a;
                                if (!getMessagesController().F2(j10) && !fh3.B(j10)) {
                                    if (obj2 instanceof s67) {
                                        s67 s67Var4 = (s67) obj2;
                                        if (!s67Var4.g4()) {
                                            file3 = z2;
                                            if (!s67.Q4(s67Var4.k) && !s67Var4.M2() && !s67Var4.k.noforwards) {
                                                s67Var = s67Var4;
                                                if (o1f.d(j10 < 0 ? 1 : de2.V(getMessagesController().N0(Long.valueOf(-j10))) ? 4 : 2, E, s67Var, this.currentAccount)) {
                                                    z2 = i6 == 0 ? z(100) : z(101);
                                                    if (z2 == null) {
                                                        z2 = file3;
                                                        z4 = false;
                                                    }
                                                    z4 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(B(document)) && (obj2 instanceof s67)) {
                                                s67Var2 = (s67) obj2;
                                                if (s67Var2.U2() && !s67Var2.g4() && !s67.Q4(s67Var2.k)) {
                                                    String B = B(document);
                                                    z5 = z(5);
                                                    str4 = B;
                                                    if (z5 == null) {
                                                        z2 = z5;
                                                        z4 = true;
                                                    } else {
                                                        z4 = false;
                                                        z2 = file3;
                                                    }
                                                    if (z4) {
                                                        kc4Var.c1 = new xy(j5, i10, i6);
                                                    }
                                                    str3 = str4;
                                                }
                                            }
                                            z2 = file3;
                                            str4 = str2;
                                            z4 = false;
                                            if (z4) {
                                            }
                                            str3 = str4;
                                        }
                                    } else {
                                        file3 = z2;
                                        int i11 = E.c;
                                        if (i11 != 5 && i11 != 13 && i11 != 2) {
                                            s67Var = null;
                                            if (o1f.d(j10 < 0 ? 1 : de2.V(getMessagesController().N0(Long.valueOf(-j10))) ? 4 : 2, E, s67Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(B(document))) {
                                            s67Var2 = (s67) obj2;
                                            if (s67Var2.U2()) {
                                                String B2 = B(document);
                                                z5 = z(5);
                                                str4 = B2;
                                                if (z5 == null) {
                                                }
                                                if (z4) {
                                                }
                                                str3 = str4;
                                            }
                                        }
                                        z2 = file3;
                                        str4 = str2;
                                        z4 = false;
                                        if (z4) {
                                        }
                                        str3 = str4;
                                    }
                                }
                            }
                            file3 = z2;
                            if (!TextUtils.isEmpty(B(document))) {
                            }
                            z2 = file3;
                            str4 = str2;
                            z4 = false;
                            if (z4) {
                            }
                            str3 = str4;
                        }
                        str4 = str2;
                        if (z4) {
                        }
                        str3 = str4;
                    } else {
                        z2 = file2;
                    }
                }
            }
            str3 = str2;
            file2 = file;
            z3 = false;
            if (z3) {
            }
        } else {
            j5 = j3;
            z2 = z(i6);
            str3 = str2;
        }
        int i12 = this.currentAccount;
        kc4Var.T0 = z2;
        kc4Var.U0 = file;
        kc4Var.R = i12;
        String str5 = str2;
        kc4Var.r = str5;
        kc4Var.s = str3;
        kc4Var.e1 = cd4Var;
        if (i2 == 10) {
            kc4Var.o(true);
            z6 = true;
        } else {
            z6 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        kc4Var.g0 = new yc4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, kc4Var);
        int i13 = i4;
        kc4Var.W0 = i13;
        lc4 lc4Var2 = lc4Var == null ? (lc4) ke4.I.get(Long.valueOf(j5)) : lc4Var;
        if (lc4Var2 != null) {
            kc4Var.b = lc4Var2;
            kc4Var.d = j2;
            kc4Var.c = z;
            Utilities.d.c(new bc4(kc4Var, lc4Var2, b));
        }
        cd4Var.a(kc4Var);
        cd4Var.b((!kc4Var.j || i13 < 1048576) ? false : z6);
        if (f21.a) {
            StringBuilder p = um8.p("create load operation fileName=", str5, " documentName=");
            p.append(B(document));
            p.append(" size=");
            p.append(hm.i0(kc4Var.b0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) kc4Var.e1.d).indexOf(kc4Var));
            p.append(" account=");
            ht2.w(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(kc4Var.W0);
            p.append(" stream=");
            p.append(lc4Var2);
            fd4.b(p.toString());
        }
        return kc4Var;
    }

    public final void Z(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            hm.c3(new uc4(this, document, z, (byte) 1));
        } else {
            a0(document, z);
        }
    }

    public final void a0(TLRPC.Document document, boolean z) {
        String r = r(null, document);
        StringBuilder r2 = te4.r(r);
        r2.append(z ? "p" : "");
        if (this.E.remove(r2.toString()) != null) {
            getNotificationCenter().k(op7.h1, r);
        }
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        K.c(new ec7((Object) this, z, (Object) str, (byte) 18));
    }

    public final void b0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            hm.c3(new uc4(this, document, z, (byte) 0));
        } else {
            d0(document, z);
        }
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            zc4 zc4Var = (zc4) this.x.get(str);
            rc4 rc4Var = zc4Var != null ? zc4Var.a : null;
            if (rc4Var != null) {
                K.a(rc4Var);
            }
            K.c(new qc4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z) {
        if (document != null) {
            String r = r(null, document);
            StringBuilder r2 = te4.r(r);
            r2.append(z ? "" : "p");
            String sb = r2.toString();
            HashMap hashMap = this.E;
            if (hashMap.containsKey(sb)) {
                StringBuilder r3 = te4.r(r);
                r3.append(z ? "p" : "");
                hashMap.put(r3.toString(), Boolean.TRUE);
                getNotificationCenter().k(op7.h1, r);
            }
        }
    }

    public final void d(TLRPC.Document document) {
        f(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        String r = r(null, document);
        StringBuilder r2 = te4.r(r);
        r2.append(z ? "p" : "");
        this.E.put(r2.toString(), Boolean.TRUE);
        getNotificationCenter().k(op7.h1, r);
    }

    public final void e(TLRPC.Document document, h1a h1aVar, r0d r0dVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && r0dVar == null && h1aVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        rc4 rc4Var = null;
        if (fileLocation != null) {
            str2 = r(str, fileLocation);
        } else if (document != null) {
            str2 = r(null, document);
        } else if (h1aVar != null) {
            str2 = r(null, h1aVar);
        } else if (r0dVar != null) {
            str2 = r(null, r0dVar);
        }
        zc4 zc4Var = (zc4) this.x.remove(str2);
        byte b = 1;
        if (zc4Var != null) {
            rc4Var = zc4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (rc4Var != null) {
            K.a(rc4Var);
        }
        K.c(new qc4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        hm.c3(new tc4(this, b));
    }

    public final void e0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        ld4 ld4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? s67.P4(document) ? 1 : s67.J4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            ld4Var.getClass();
            ld4Var.h(new jd4(ld4Var, j, i2, i, str, 1));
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
            ld4Var.getClass();
            ld4Var.h(new jd4(ld4Var, j2, i3, r9, str, 1));
        }
    }

    public final void f(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void f0(final rfc rfcVar, final String str) {
        final lx3 lx3Var = new lx3(this, r0, (byte) 18);
        kp7[] kp7VarArr = {new kp7() { // from class: oc4
            @Override // kp7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = op7.U1;
                String str2 = str;
                rfc rfcVar2 = rfcVar;
                lx3 lx3Var2 = lx3Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        rfcVar2.a((TLRPC.InputFile) objArr[1]);
                        lx3Var2.run();
                        return;
                    }
                    return;
                }
                if (i == op7.V1 && objArr[0] == str2) {
                    rfcVar2.a(null);
                    lx3Var2.run();
                }
            }
        }};
        getNotificationCenter().a(kp7VarArr[0], op7.U1);
        getNotificationCenter().a(kp7VarArr[0], op7.V1);
        h0(false, 67108864, str, false);
    }

    public final void g(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void g0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        K.c(new Runnable() { // from class: wc4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                ad4 ad4Var = ad4.this;
                HashMap hashMap = ad4Var.y;
                ConcurrentHashMap concurrentHashMap = ad4Var.h;
                ConcurrentHashMap concurrentHashMap2 = ad4Var.n;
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
                qe4 qe4Var = new qe4(ad4Var.currentAccount, i, j2, str3, z4);
                mo5 mo5Var = ad4Var.F;
                if (mo5Var != null && j3 != 0) {
                    mo5Var.a(qe4Var, str3, 0L, j3, z4);
                    qe4Var = qe4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, qe4Var);
                } else {
                    concurrentHashMap.put(str3, qe4Var);
                }
                if (z3) {
                    qe4Var.E = true;
                }
                boolean z5 = z2;
                qe4Var.o = new xc4(ad4Var, z4, str3, z5);
                if (z5) {
                    int i2 = ad4Var.s;
                    if (i2 >= 1) {
                        ad4Var.f.add(qe4Var);
                        return;
                    } else {
                        ad4Var.s = i2 + 1;
                        qe4Var.c();
                        return;
                    }
                }
                int i3 = ad4Var.r;
                if (i3 >= 1) {
                    ad4Var.e.add(qe4Var);
                } else {
                    ad4Var.r = i3 + 1;
                    qe4Var.c();
                }
            }
        });
    }

    public final void h(int i, TLRPC.Document document, h1a h1aVar, r0d r0dVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && r0dVar == null && h1aVar == null) {
            return;
        }
        K.c(new vc4((Object) this, (Object) (fileLocation != null ? r(str, fileLocation) : document != null ? r(null, document) : h1aVar != null ? r(null, h1aVar) : r0dVar != null ? r(null, r0dVar) : null), i, (byte) 0));
    }

    public final void h0(boolean z, int i, String str, boolean z2) {
        g0(str, z, z2, 0L, i, false);
    }

    public final void i() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().I);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((s67) arrayList2.get(i)).K(true);
            if (((s67) arrayList2.get(i)).z0) {
                arrayList.add((s67) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        hm.c3(new lx3(this, arrayList, (byte) 20));
    }

    public final boolean k(String str) {
        kc4 kc4Var;
        if (str == null || (kc4Var = (kc4) this.w.get(str)) == null || !kc4Var.l) {
            return false;
        }
        kc4Var.l = false;
        return true;
    }

    public final void l(ArrayList arrayList) {
        ld4 ld4Var = this.d;
        ld4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        bp1 bp1Var = new bp1(ld4Var, arrayList2, jArr, countDownLatch, (byte) 17);
        ld4Var.d();
        aq3 aq3Var = ld4Var.a;
        Handler handler = aq3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(bp1Var);
        } else {
            synchronized (aq3Var.b) {
                ArrayList arrayList3 = aq3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new zp3(1, 0L, bp1Var));
                } else {
                    aq3Var.a.postAtFrontOfQueue(bp1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            fd4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        um8.q(jArr[0], sb);
        boolean z = f21.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            fd4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final void n(String str, boolean z, long j, long j2, Float f) {
        K.c(new nc4(this, z, str, j, j2, f));
    }

    public final float t(String str, float f) {
        kc4 kc4Var;
        if (!TextUtils.isEmpty(str) && (kc4Var = (kc4) this.w.get(str)) != null) {
            ArrayList arrayList = kc4Var.N;
            if (kc4Var.b0 != 0 && arrayList != null) {
                return (kc4Var.f((int) (r5 * f), r5, arrayList) / kc4Var.b0) + f;
            }
        }
        return 0.0f;
    }

    public final void y(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().H);
        for (int i = 0; i < arrayList.size(); i++) {
            ((s67) arrayList.get(i)).Q = true;
        }
    }
}
