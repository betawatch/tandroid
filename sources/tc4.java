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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class tc4 extends rf0 {
    public static Pattern J;
    public static volatile dp3 K = new dp3("fileUploadQueue");
    public static SparseArray L = null;
    public static final tc4[] M = new tc4[4];
    public static final lc4 N = new lc4();
    public final HashMap E;
    public rn5 F;
    public int G;
    public final ConcurrentHashMap H;
    public final mc4 I;
    public int a;
    public final vc4[] b;
    public final vc4[] c;
    public final ed4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public tc4(int i) {
        super(i);
        this.b = new vc4[5];
        this.c = new vc4[5];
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
        this.I = new mc4(this, (byte) 0);
        this.d = new ed4(i);
        int i2 = 0;
        while (true) {
            vc4[] vc4VarArr = this.b;
            if (i2 >= vc4VarArr.length) {
                break;
            }
            vc4VarArr[i2] = new vc4(i, 0, K);
            this.c[i2] = new vc4(i, 1, K);
            i2++;
        }
        if (g11.a) {
            K.a(this.I);
            K.d(this.I, 10000L);
        }
    }

    public static File A(int i) {
        File file = (File) L.get(i);
        if (file == null && i != 4) {
            file = (File) L.get(4);
        }
        if (g11.b && file != null) {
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

    public static dd4 F(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof y57)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                dd4 dd4Var = new dd4();
                dd4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                dd4Var.c = 23;
                return dd4Var;
            }
            y57 y57Var = (y57) obj;
            dd4 dd4Var2 = new dd4();
            dd4Var2.b = y57Var.e1();
            dd4Var2.a = y57.B0(y57Var.k);
            dd4Var2.c = y57Var.D;
            dd4Var2.d = y57Var.S1();
            return dd4Var2;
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
            dd4 dd4Var3 = new dd4();
            dd4Var3.b = Integer.parseInt(matcher.group(1));
            dd4Var3.a = Long.parseLong(matcher.group(2));
            dd4Var3.c = Integer.parseInt(matcher.group(3));
            dd4Var3.d = Long.parseLong(matcher.group(4));
            return dd4Var3;
        } catch (Exception e) {
            yc4.g(e, true);
            return null;
        }
    }

    public static tc4 H(int i) {
        tc4 tc4Var;
        tc4[] tc4VarArr = M;
        tc4 tc4Var2 = tc4VarArr[i];
        if (tc4Var2 != null) {
            return tc4Var2;
        }
        synchronized (tc4.class) {
            tc4Var = tc4VarArr[i];
            if (tc4Var == null) {
                tc4Var = new tc4(i);
                tc4VarArr[i] = tc4Var;
            }
        }
        return tc4Var;
    }

    public static String I(String str) {
        int lastIndexOf = str.lastIndexOf(47);
        return lastIndexOf != -1 ? str.substring(lastIndexOf + 1) : "";
    }

    public static File J(TLObject tLObject) {
        return K(tLObject, null, false, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x017b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static File K(TLObject tLObject, String str, boolean z, boolean z2) {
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
                int i7 = document.key == null ? y57.P4(document) ? 1 : y57.J4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                A = A(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return K(x(((TLRPC.Photo) tLObject).sizes, gl.Z0(true), false, null, false), str, false, z2);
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
                } else if (tLObject instanceof g0d) {
                    g0d g0dVar = (g0d) tLObject;
                    A = g0dVar.e.startsWith("image/") ? A(0) : g0dVar.e.startsWith("audio/") ? A(1) : g0dVar.e.startsWith("video/") ? A(2) : A(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof z0a)) {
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
            return A != null ? new File("") : (j == 0 || (f = H(pdc.t0).d.f(i, i2, j, z2)) == null) ? new File(A, s(str, tLObject)) : new File(f);
        }
        A = A(4);
        j = 0;
        i = 0;
        i2 = 0;
        if (A != null) {
        }
    }

    public static File L(TLObject tLObject, boolean z) {
        return K(tLObject, null, z, true);
    }

    public static File M(TLRPC.Message message) {
        return N(message, false, true);
    }

    public static File N(TLRPC.Message message, boolean z, boolean z2) {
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
                    return K(x3, null, z, z2);
                }
            }
        } else {
            if (y57.n1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return K(y57.n1(message).document, null, z || y57.n1(message).ttl_seconds != 0, z2);
            }
            if (y57.n1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = y57.n1(message).photo.sizes;
                if (arrayList2.size() > 0 && (x2 = x(arrayList2, gl.Z0(true), false, null, true)) != null) {
                    return K(x2, null, z || y57.n1(message).ttl_seconds != 0, z2);
                }
            } else if (y57.n1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (y57.n1(message).webpage.document != null) {
                    return K(y57.n1(message).webpage.document, null, z, z2);
                }
                if (y57.n1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = y57.n1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (x = x(arrayList3, gl.Z0(false), false, null, false)) != null) {
                        return K(x, null, z, z2);
                    }
                }
            } else if (y57.n1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return K(((TLRPC.TL_messageMediaInvoice) y57.n1(message)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File O(TLRPC.Message message) {
        return N(message, false, true);
    }

    public static TLRPC.TL_photoStrippedSize R(ArrayList arrayList) {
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

    public static TLRPC.VideoSize S(TLRPC.Photo photo) {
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

    public static boolean V(TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, TLRPC.Photo photo) {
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
            yc4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) L.get(i);
    }

    public static boolean n(int i, long j) {
        boolean p = pdc.h(k5.a(i).a).p();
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
        K.c(new ic4(arrayList, i));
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
                return uv6.p(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof z0a) {
            TLRPC.TL_secureFile tL_secureFile = ((z0a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return uv6.p(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return uv6.p(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof g0d) {
            g0d g0dVar = (g0d) tLObject;
            return Utilities.a(g0dVar.a) + "." + ho5.x(g0dVar.a, I(g0dVar.e));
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

    public final int P(int i) {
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

    public final void Q(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().I);
        for (int i = 0; i < arrayList.size(); i++) {
            ((y57) arrayList.get(i)).Q = true;
        }
    }

    public final boolean T(String str) {
        return str != null && this.x.containsKey(str);
    }

    public final boolean U(TLRPC.Document document, boolean z) {
        if (document == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(s(null, document));
        sb.append(z ? "p" : "");
        return this.E.containsKey(sb.toString());
    }

    public final void W(io5 io5Var, Object obj, String str, int i, int i2) {
        if (io5Var == null) {
            return;
        }
        X(io5Var.i, io5Var.h, io5Var.v, io5Var.f, io5Var, obj, str, io5Var.r(), i, (i2 != 0 || (io5Var.c == null && (io5Var.k == null || io5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, kc4] */
    public final void X(final TLRPC.Document document, final z0a z0aVar, final g0d g0dVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final io5 io5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = s(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = s(null, document);
            } else if (g0dVar != null) {
                str2 = s(null, g0dVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: kc4
            @Override // java.lang.Runnable
            public final void run() {
                tc4.this.Z(document, z0aVar, g0dVar, tL_fileLocationToBeDeprecated, io5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            sc4 sc4Var = new sc4();
            sc4Var.a = r0;
            this.x.put(str3, sc4Var);
        }
        K.c(r0);
    }

    public final void Y(TLRPC.Document document, Object obj, int i, int i2) {
        if (document == null) {
            return;
        }
        X(document, null, null, null, null, obj, null, 0L, i, (i2 != 0 || document.key == null) ? i2 : 1);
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
    public final dc4 Z(TLRPC.Document document, z0a z0aVar, g0d g0dVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, io5 io5Var, Object obj, String str, long j, int i, ec4 ec4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        dc4 dc4Var;
        int i6;
        dc4 dc4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File A;
        String str3;
        File file2;
        boolean z2;
        dd4 F;
        File file3;
        y57 y57Var;
        String str4;
        boolean z3;
        y57 y57Var2;
        File A2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String s = tL_fileLocationToBeDeprecated != null ? s(str, tL_fileLocationToBeDeprecated) : z0aVar != null ? s(null, z0aVar) : document != null ? s(null, document) : g0dVar != null ? s(null, g0dVar) : null;
        if (s == null || s.contains("-2147483648")) {
            return null;
        }
        if (s.startsWith("0_0")) {
            yc4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(s) || s.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(s, new sc4());
        }
        if (document != null && (obj instanceof y57)) {
            y57 y57Var3 = (y57) obj;
            if (y57Var3.P && !y57Var3.M2()) {
                vq3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document F0 = y57Var3.F0();
                if (F0 != null) {
                    gl.d3(new sq3(downloadController, F0, y57Var3, (byte) 0));
                }
            }
        }
        dc4 dc4Var3 = (dc4) concurrentHashMap.get(s);
        int P = P(i);
        if (dc4Var3 != null) {
            if (i2 != 10 && dc4Var3.y) {
                dc4Var3.o(false);
            }
            dc4Var3.V0 = P > 0 ? i3 : 0;
            dc4Var3.b = ec4Var;
            dc4Var3.d = j2;
            dc4Var3.c = z;
            Utilities.d.c(new ub4(dc4Var3, ec4Var, (byte) 0));
            if (dc4Var3.W0 != P) {
                dc4Var3.W0 = P;
            } else {
                i3 = 0;
            }
            dc4Var3.e1.a(dc4Var3);
            rc4 rc4Var = dc4Var3.g0;
            if (rc4Var != null) {
                long j6 = dc4Var3.a0;
                long j7 = dc4Var3.b0;
                if (j6 != j7 && j7 > 0) {
                    rc4Var.a(dc4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                dc4Var3.e1.b(false);
            }
            return dc4Var3;
        }
        File A3 = A(4);
        int i9 = 3;
        if (z0aVar != null) {
            obj2 = obj;
            i4 = P;
            i5 = 4;
            str2 = s;
            file = A3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            dc4Var = new dc4(z0aVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = P;
            i5 = 4;
            str2 = s;
            file = A3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            dc4Var = new dc4(io5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = P;
            i5 = 4;
            str2 = s;
            file = A3;
            if (document != null) {
                dc4Var2 = new dc4(obj2, document);
                if (y57.P4(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean J4 = y57.J4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (J4) {
                        i9 = 2;
                    }
                }
                if (!y57.h4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    dc4Var = dc4Var2;
                }
            } else {
                if (g0dVar != null) {
                    dc4Var2 = new dc4(this.currentAccount, g0dVar);
                    if (g0dVar.b != null) {
                        i6 = 4;
                        dc4Var = dc4Var2;
                    } else if (g0dVar.e.equals("audio/ogg")) {
                        dc4Var = dc4Var2;
                        i6 = i3;
                    } else {
                        if (g0dVar.e.startsWith("video/")) {
                            dc4Var = dc4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!y57.r3(g0dVar) && g0dVar.e.startsWith("image/")) {
                            dc4Var = dc4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    dc4Var = dc4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            dc4Var = dc4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(dc4Var.U - 1, i5, 0);
        boolean z5 = obj2 instanceof TL_stories.StoryItem;
        vc4 vc4Var = (dc4Var.b0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                dc4Var.n0 = i3;
                dc4Var.o0 = false;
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
                            if ((i6 == 0 || i6 == 2) && !g11.b && (F = F(obj2)) != null) {
                                long j10 = F.a;
                                if (!getMessagesController().E2(j10) && !fg3.B(j10)) {
                                    if (obj2 instanceof y57) {
                                        y57 y57Var4 = (y57) obj2;
                                        if (!y57Var4.g4()) {
                                            file3 = A;
                                            if (!y57.Q4(y57Var4.k) && !y57Var4.M2() && !y57Var4.k.noforwards) {
                                                y57Var = y57Var4;
                                                if (c1f.d(j10 < 0 ? 1 : fd2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, y57Var, this.currentAccount)) {
                                                    A = i6 == 0 ? A(100) : A(101);
                                                    if (A == null) {
                                                        A = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(C(document)) && (obj2 instanceof y57)) {
                                                y57Var2 = (y57) obj2;
                                                if (y57Var2.U2() && !y57Var2.g4() && !y57.Q4(y57Var2.k)) {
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
                                                        dc4Var.c1 = new wx(j5, i10, i6);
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
                                            y57Var = null;
                                            if (c1f.d(j10 < 0 ? 1 : fd2.V(getMessagesController().M0(Long.valueOf(-j10))) ? 4 : 2, F, y57Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(C(document))) {
                                            y57Var2 = (y57) obj2;
                                            if (y57Var2.U2()) {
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
        dc4Var.T0 = A;
        dc4Var.U0 = file;
        dc4Var.R = i12;
        String str5 = str2;
        dc4Var.r = str5;
        dc4Var.s = str3;
        dc4Var.e1 = vc4Var;
        if (i2 == 10) {
            dc4Var.o(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        dc4Var.g0 = new rc4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, dc4Var);
        int i13 = i4;
        dc4Var.W0 = i13;
        ec4 ec4Var2 = ec4Var == null ? (ec4) de4.I.get(Long.valueOf(j5)) : ec4Var;
        if (ec4Var2 != null) {
            dc4Var.b = ec4Var2;
            dc4Var.d = j2;
            dc4Var.c = z;
            Utilities.d.c(new ub4(dc4Var, ec4Var2, b));
        }
        vc4Var.a(dc4Var);
        vc4Var.b((!dc4Var.j || i13 < 1048576) ? false : z4);
        if (g11.a) {
            StringBuilder p = km8.p("create load operation fileName=", str5, " documentName=");
            p.append(C(document));
            p.append(" size=");
            p.append(gl.j0(dc4Var.b0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) dc4Var.e1.d).indexOf(dc4Var));
            p.append(" account=");
            ks2.w(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(dc4Var.W0);
            p.append(" stream=");
            p.append(ec4Var2);
            yc4.b(p.toString());
        }
        return dc4Var;
    }

    public final void a0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            gl.d3(new nc4(this, document, z, (byte) 1));
        } else {
            b0(document, z);
        }
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        K.c(new hb7((Object) this, z, (Object) str, (byte) 18));
    }

    public final void b0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder r = me4.r(s);
        r.append(z ? "p" : "");
        if (this.E.remove(r.toString()) != null) {
            getNotificationCenter().k(ep7.h1, s);
        }
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            sc4 sc4Var = (sc4) this.x.get(str);
            kc4 kc4Var = sc4Var != null ? sc4Var.a : null;
            if (kc4Var != null) {
                K.a(kc4Var);
            }
            K.c(new jc4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            gl.d3(new nc4(this, document, z, (byte) 0));
        } else {
            e0(document, z);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        if (document != null) {
            String s = s(null, document);
            StringBuilder r = me4.r(s);
            r.append(z ? "" : "p");
            String sb = r.toString();
            HashMap hashMap = this.E;
            if (hashMap.containsKey(sb)) {
                StringBuilder r2 = me4.r(s);
                r2.append(z ? "p" : "");
                hashMap.put(r2.toString(), Boolean.TRUE);
                getNotificationCenter().k(ep7.h1, s);
            }
        }
    }

    public final void e(TLRPC.Document document, z0a z0aVar, g0d g0dVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && g0dVar == null && z0aVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        kc4 kc4Var = null;
        if (fileLocation != null) {
            str2 = s(str, fileLocation);
        } else if (document != null) {
            str2 = s(null, document);
        } else if (z0aVar != null) {
            str2 = s(null, z0aVar);
        } else if (g0dVar != null) {
            str2 = s(null, g0dVar);
        }
        sc4 sc4Var = (sc4) this.x.remove(str2);
        byte b = 1;
        if (sc4Var != null) {
            kc4Var = sc4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (kc4Var != null) {
            K.a(kc4Var);
        }
        K.c(new jc4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        gl.d3(new mc4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z) {
        String s = s(null, document);
        StringBuilder r = me4.r(s);
        r.append(z ? "p" : "");
        this.E.put(r.toString(), Boolean.TRUE);
        getNotificationCenter().k(ep7.h1, s);
    }

    public final void f(TLRPC.PhotoSize photoSize) {
        e(null, null, null, photoSize.location, null, null);
    }

    public final void f0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        ed4 ed4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? y57.P4(document) ? 1 : y57.J4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            ed4Var.getClass();
            ed4Var.h(new cd4(ed4Var, j, i2, i, str, 1));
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
            ed4Var.getClass();
            ed4Var.h(new cd4(ed4Var, j2, i3, r9, str, 1));
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(final gfc gfcVar, final String str) {
        final ey3 ey3Var = new ey3(this, r0, (byte) 17);
        ap7[] ap7VarArr = {new ap7() { // from class: hc4
            @Override // ap7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = ep7.U1;
                String str2 = str;
                gfc gfcVar2 = gfcVar;
                ey3 ey3Var2 = ey3Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        gfcVar2.a((TLRPC.InputFile) objArr[1]);
                        ey3Var2.run();
                        return;
                    }
                    return;
                }
                if (i == ep7.V1 && objArr[0] == str2) {
                    gfcVar2.a(null);
                    ey3Var2.run();
                }
            }
        }};
        getNotificationCenter().a(ap7VarArr[0], ep7.U1);
        getNotificationCenter().a(ap7VarArr[0], ep7.V1);
        i0(false, 67108864, str, false);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        K.c(new Runnable() { // from class: pc4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                tc4 tc4Var = tc4.this;
                HashMap hashMap = tc4Var.y;
                ConcurrentHashMap concurrentHashMap = tc4Var.h;
                ConcurrentHashMap concurrentHashMap2 = tc4Var.n;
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
                je4 je4Var = new je4(tc4Var.currentAccount, i, j2, str3, z4);
                rn5 rn5Var = tc4Var.F;
                if (rn5Var != null && j3 != 0) {
                    rn5Var.a(je4Var, str3, 0L, j3, z4);
                    je4Var = je4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, je4Var);
                } else {
                    concurrentHashMap.put(str3, je4Var);
                }
                if (z3) {
                    je4Var.E = true;
                }
                boolean z5 = z2;
                je4Var.o = new qc4(tc4Var, z4, str3, z5);
                if (z5) {
                    int i2 = tc4Var.s;
                    if (i2 >= 1) {
                        tc4Var.f.add(je4Var);
                        return;
                    } else {
                        tc4Var.s = i2 + 1;
                        je4Var.c();
                        return;
                    }
                }
                int i3 = tc4Var.r;
                if (i3 >= 1) {
                    tc4Var.e.add(je4Var);
                } else {
                    tc4Var.r = i3 + 1;
                    je4Var.c();
                }
            }
        });
    }

    public final void i(int i, TLRPC.Document document, z0a z0aVar, g0d g0dVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && g0dVar == null && z0aVar == null) {
            return;
        }
        K.c(new oc4((Object) this, (Object) (fileLocation != null ? s(str, fileLocation) : document != null ? s(null, document) : z0aVar != null ? s(null, z0aVar) : g0dVar != null ? s(null, g0dVar) : null), i, (byte) 0));
    }

    public final void i0(boolean z, int i, String str, boolean z2) {
        h0(str, z, z2, 0L, i, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().I);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((y57) arrayList2.get(i)).K(true);
            if (((y57) arrayList2.get(i)).z0) {
                arrayList.add((y57) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        gl.d3(new ey3(this, arrayList, (byte) 19));
    }

    public final boolean l(String str) {
        dc4 dc4Var;
        if (str == null || (dc4Var = (dc4) this.w.get(str)) == null || !dc4Var.l) {
            return false;
        }
        dc4Var.l = false;
        return true;
    }

    public final void m(ArrayList arrayList) {
        ed4 ed4Var = this.d;
        ed4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        co1 co1Var = new co1(ed4Var, arrayList2, jArr, countDownLatch, (byte) 17);
        ed4Var.d();
        dp3 dp3Var = ed4Var.a;
        Handler handler = dp3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(co1Var);
        } else {
            synchronized (dp3Var.b) {
                ArrayList arrayList3 = dp3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new cp3(1, 0L, co1Var));
                } else {
                    dp3Var.a.postAtFrontOfQueue(co1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            yc4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        km8.q(jArr[0], sb);
        boolean z = g11.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            yc4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final void o(String str, boolean z, long j, long j2, Float f) {
        K.c(new gc4(this, z, str, j, j2, f));
    }

    public final float u(String str, float f) {
        dc4 dc4Var;
        if (!TextUtils.isEmpty(str) && (dc4Var = (dc4) this.w.get(str)) != null) {
            ArrayList arrayList = dc4Var.N;
            if (dc4Var.b0 != 0 && arrayList != null) {
                return (dc4Var.f((int) (r5 * f), r5, arrayList) / dc4Var.b0) + f;
            }
        }
        return 0.0f;
    }

    public final void z(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().H);
        for (int i = 0; i < arrayList.size(); i++) {
            ((y57) arrayList.get(i)).Q = true;
        }
    }
}
