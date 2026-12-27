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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class hk4 extends ii0 {
    public static Pattern M;
    public static volatile jv3 N = new jv3("fileUploadQueue");
    public static SparseArray O = null;
    public static final hk4[] P = new hk4[4];
    public static final zj4 Q = new zj4();
    public final HashMap H;
    public xy5 I;
    public int J;
    public final ConcurrentHashMap K;
    public final ak4 L;
    public int a;
    public final jk4[] b;
    public final jk4[] c;
    public final uk4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public hk4(int i) {
        super(i);
        this.b = new jk4[5];
        this.c = new jk4[5];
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
        this.L = new ak4(this, (byte) 0);
        this.d = new uk4(i);
        int i2 = 0;
        while (true) {
            jk4[] jk4VarArr = this.b;
            if (i2 >= jk4VarArr.length) {
                break;
            }
            jk4VarArr[i2] = new jk4(i, 0, N);
            this.c[i2] = new jk4(i, 1, N);
            i2++;
        }
        if (a41.a) {
            N.a(this.L);
            N.c(this.L, 10000L);
        }
    }

    public static File B(int i) {
        File file = (File) O.get(i);
        if (file == null && i != 4) {
            file = (File) O.get(4);
        }
        if (a41.b && file != null) {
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

    public static tk4 G(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof vh7)) {
                if (!(obj instanceof TL_stories.StoryItem)) {
                    return null;
                }
                tk4 tk4Var = new tk4();
                tk4Var.a = ((TL_stories.StoryItem) obj).dialogId;
                tk4Var.c = 23;
                return tk4Var;
            }
            vh7 vh7Var = (vh7) obj;
            tk4 tk4Var2 = new tk4();
            tk4Var2.b = vh7Var.i1();
            tk4Var2.a = vh7.E0(vh7Var.k);
            tk4Var2.c = vh7Var.D;
            tk4Var2.d = vh7Var.Z1();
            return tk4Var2;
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
            tk4 tk4Var3 = new tk4();
            tk4Var3.b = Integer.parseInt(matcher.group(1));
            tk4Var3.a = Long.parseLong(matcher.group(2));
            tk4Var3.c = Integer.parseInt(matcher.group(3));
            tk4Var3.d = Long.parseLong(matcher.group(4));
            return tk4Var3;
        } catch (Exception e) {
            mk4.g(e, true);
            return null;
        }
    }

    public static hk4 I(int i) {
        hk4 hk4Var;
        hk4[] hk4VarArr = P;
        hk4 hk4Var2 = hk4VarArr[i];
        if (hk4Var2 != null) {
            return hk4Var2;
        }
        synchronized (hk4.class) {
            hk4Var = hk4VarArr[i];
            if (hk4Var == null) {
                hk4Var = new hk4(i);
                hk4VarArr[i] = hk4Var;
            }
        }
        return hk4Var;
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
                int i7 = document.key == null ? vh7.c5(document) ? 1 : vh7.W4(document) ? 2 : 3 : 4;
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
                } else if (tLObject instanceof r4f) {
                    r4f r4fVar = (r4f) tLObject;
                    B = r4fVar.e.startsWith("image/") ? B(0) : r4fVar.e.startsWith("audio/") ? B(1) : r4fVar.e.startsWith("video/") ? B(2) : B(3);
                } else if ((tLObject instanceof TLRPC.TL_secureFile) || (tLObject instanceof mga)) {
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
            return B != null ? new File("") : (j == 0 || (g = I(mfe.w0).d.g(i, i2, j, z2)) == null) ? new File(B, t(str, tLObject)) : new File(g);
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
            if (vh7.r1(message) instanceof TLRPC.TL_messageMediaDocument) {
                return M(vh7.r1(message).document, null, z || vh7.r1(message).ttl_seconds != 0, z2);
            }
            if (vh7.r1(message) instanceof TLRPC.TL_messageMediaPhoto) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = vh7.r1(message).photo.sizes;
                if (arrayList2.size() > 0 && (y2 = y(arrayList2, an.b1(true), false, null, true)) != null) {
                    return M(y2, null, z || vh7.r1(message).ttl_seconds != 0, z2);
                }
            } else if (vh7.r1(message) instanceof TLRPC.TL_messageMediaWebPage) {
                if (vh7.r1(message).webpage.document != null) {
                    return M(vh7.r1(message).webpage.document, null, z, z2);
                }
                if (vh7.r1(message).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = vh7.r1(message).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (y = y(arrayList3, an.b1(false), false, null, false)) != null) {
                        return M(y, null, z, z2);
                    }
                }
            } else if (vh7.r1(message) instanceof TLRPC.TL_messageMediaInvoice) {
                return M(((TLRPC.TL_messageMediaInvoice) vh7.r1(message)).photo, null, true, z2);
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
            mk4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) O.get(i);
    }

    public static boolean o(int i, long j) {
        boolean p = mfe.h(k5.a(i).a).p();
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
        N.b(new wj4(arrayList, i));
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
                return qz6.q(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof mga) {
            TLRPC.TL_secureFile tL_secureFile = ((mga) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(tL_secureFile.dc_id);
            sb2.append("_");
            return qz6.q(sb2, tL_secureFile.id, ".jpg");
        }
        if (tLObject instanceof TLRPC.TL_secureFile) {
            TLRPC.TL_secureFile tL_secureFile2 = (TLRPC.TL_secureFile) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(tL_secureFile2.dc_id);
            sb3.append("_");
            return qz6.q(sb3, tL_secureFile2.id, ".jpg");
        }
        if (tLObject instanceof r4f) {
            r4f r4fVar = (r4f) tLObject;
            return Utilities.a(r4fVar.a) + "." + nz5.x(r4fVar.a, J(r4fVar.e));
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
            ((vh7) arrayList.get(i)).Q = true;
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
            ((vh7) arrayList.get(i)).Q = true;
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

    public final void Y(oz5 oz5Var, Object obj, String str, int i, int i2) {
        if (oz5Var == null) {
            return;
        }
        Z(oz5Var.i, oz5Var.h, oz5Var.v, oz5Var.f, oz5Var, obj, str, oz5Var.r(), i, (i2 != 0 || (oz5Var.c == null && (oz5Var.k == null || oz5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, yj4] */
    public final void Z(final TLRPC.Document document, final mga mgaVar, final r4f r4fVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final oz5 oz5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = t(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = t(null, document);
            } else if (r4fVar != null) {
                str2 = t(null, r4fVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: yj4
            @Override // java.lang.Runnable
            public final void run() {
                hk4.this.b0(document, mgaVar, r4fVar, tL_fileLocationToBeDeprecated, oz5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            gk4 gk4Var = new gk4();
            gk4Var.a = r0;
            this.x.put(str3, gk4Var);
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
        N.b(new pn7((Object) this, z, (Object) str, (byte) 19));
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
    public final rj4 b0(TLRPC.Document document, mga mgaVar, r4f r4fVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, oz5 oz5Var, Object obj, String str, long j, int i, sj4 sj4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        rj4 rj4Var;
        int i6;
        rj4 rj4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File B;
        String str3;
        File file2;
        boolean z2;
        tk4 G;
        File file3;
        vh7 vh7Var;
        String str4;
        boolean z3;
        vh7 vh7Var2;
        File B2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String t = tL_fileLocationToBeDeprecated != null ? t(str, tL_fileLocationToBeDeprecated) : mgaVar != null ? t(null, mgaVar) : document != null ? t(null, document) : r4fVar != null ? t(null, r4fVar) : null;
        if (t == null || t.contains("-2147483648")) {
            return null;
        }
        if (t.startsWith("0_0")) {
            mk4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(t) || t.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(t, new gk4());
        }
        if (document != null && (obj instanceof vh7)) {
            vh7 vh7Var3 = (vh7) obj;
            if (vh7Var3.P && !vh7Var3.W2()) {
                cx3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document I0 = vh7Var3.I0();
                if (I0 != null) {
                    an.h3(new zw3(downloadController, I0, vh7Var3, (byte) 0));
                }
            }
        }
        rj4 rj4Var3 = (rj4) concurrentHashMap.get(t);
        int R = R(i);
        if (rj4Var3 != null) {
            if (i2 != 10 && rj4Var3.z) {
                rj4Var3.o(false);
            }
            rj4Var3.W0 = R > 0 ? i3 : 0;
            rj4Var3.b = sj4Var;
            rj4Var3.d = j2;
            rj4Var3.c = z;
            Utilities.d.b(new ij4(rj4Var3, sj4Var, (byte) 0));
            if (rj4Var3.X0 != R) {
                rj4Var3.X0 = R;
            } else {
                i3 = 0;
            }
            rj4Var3.f1.a(rj4Var3);
            fk4 fk4Var = rj4Var3.h0;
            if (fk4Var != null) {
                long j6 = rj4Var3.b0;
                long j7 = rj4Var3.c0;
                if (j6 != j7 && j7 > 0) {
                    fk4Var.a(rj4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                rj4Var3.f1.b(false);
            }
            return rj4Var3;
        }
        File B3 = B(4);
        int i9 = 3;
        if (mgaVar != null) {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            rj4Var = new rj4(mgaVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            rj4Var = new rj4(oz5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            if (document != null) {
                rj4Var2 = new rj4(obj2, document);
                if (vh7.c5(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean W4 = vh7.W4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (W4) {
                        i9 = 2;
                    }
                }
                if (!vh7.t4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    rj4Var = rj4Var2;
                }
            } else {
                if (r4fVar != null) {
                    rj4Var2 = new rj4(this.currentAccount, r4fVar);
                    if (r4fVar.b != null) {
                        i6 = 4;
                        rj4Var = rj4Var2;
                    } else if (r4fVar.e.equals("audio/ogg")) {
                        rj4Var = rj4Var2;
                        i6 = i3;
                    } else {
                        if (r4fVar.e.startsWith("video/")) {
                            rj4Var = rj4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!vh7.D3(r4fVar) && r4fVar.e.startsWith("image/")) {
                            rj4Var = rj4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    rj4Var = rj4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            rj4Var = rj4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(rj4Var.V - 1, i5, 0);
        boolean z5 = obj2 instanceof TL_stories.StoryItem;
        jk4 jk4Var = (rj4Var.c0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                rj4Var.o0 = i3;
                rj4Var.p0 = false;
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
                            if ((i6 == 0 || i6 == 2) && !a41.b && (G = G(obj2)) != null) {
                                long j10 = G.a;
                                if (!getMessagesController().I2(j10) && !dm3.B(j10)) {
                                    if (obj2 instanceof vh7) {
                                        vh7 vh7Var4 = (vh7) obj2;
                                        if (!vh7Var4.s4()) {
                                            file3 = B;
                                            if (!vh7.d5(vh7Var4.k) && !vh7Var4.W2() && !vh7Var4.k.noforwards) {
                                                vh7Var = vh7Var4;
                                                if (i6h.d(j10 < 0 ? 1 : yg2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, vh7Var, this.currentAccount)) {
                                                    B = i6 == 0 ? B(100) : B(101);
                                                    if (B == null) {
                                                        B = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(D(document)) && (obj2 instanceof vh7)) {
                                                vh7Var2 = (vh7) obj2;
                                                if (vh7Var2.g3() && !vh7Var2.s4() && !vh7.d5(vh7Var2.k)) {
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
                                                        rj4Var.d1 = new xz(j5, i10, i6);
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
                                            vh7Var = null;
                                            if (i6h.d(j10 < 0 ? 1 : yg2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, vh7Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(D(document))) {
                                            vh7Var2 = (vh7) obj2;
                                            if (vh7Var2.g3()) {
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
        rj4Var.U0 = B;
        rj4Var.V0 = file;
        rj4Var.S = i12;
        String str5 = str2;
        rj4Var.s = str5;
        rj4Var.t = str3;
        rj4Var.f1 = jk4Var;
        if (i2 == 10) {
            rj4Var.o(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        rj4Var.h0 = new fk4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, rj4Var);
        int i13 = i4;
        rj4Var.X0 = i13;
        sj4 sj4Var2 = sj4Var == null ? (sj4) ul4.L.get(Long.valueOf(j5)) : sj4Var;
        if (sj4Var2 != null) {
            rj4Var.b = sj4Var2;
            rj4Var.d = j2;
            rj4Var.c = z;
            Utilities.d.b(new ij4(rj4Var, sj4Var2, b));
        }
        jk4Var.a(rj4Var);
        jk4Var.b((!rj4Var.j || i13 < 1048576) ? false : z4);
        if (a41.a) {
            StringBuilder p = g19.p("create load operation fileName=", str5, " documentName=");
            p.append(D(document));
            p.append(" size=");
            p.append(an.j0(rj4Var.c0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) rj4Var.f1.d).indexOf(rj4Var));
            p.append(" account=");
            sw2.w(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(rj4Var.X0);
            p.append(" stream=");
            p.append(sj4Var2);
            mk4.b(p.toString());
        }
        return rj4Var;
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            gk4 gk4Var = (gk4) this.x.get(str);
            yj4 yj4Var = gk4Var != null ? gk4Var.a : null;
            if (yj4Var != null) {
                N.a(yj4Var);
            }
            N.b(new xj4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            an.h3(new bk4(this, document, z, (byte) 1));
        } else {
            d0(document, z);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder s = kl4.s(t);
        s.append(z ? "p" : "");
        if (this.H.remove(s.toString()) != null) {
            getNotificationCenter().k(e38.j1, t);
        }
    }

    public final void e(TLRPC.Document document, mga mgaVar, r4f r4fVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && r4fVar == null && mgaVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        yj4 yj4Var = null;
        if (fileLocation != null) {
            str2 = t(str, fileLocation);
        } else if (document != null) {
            str2 = t(null, document);
        } else if (mgaVar != null) {
            str2 = t(null, mgaVar);
        } else if (r4fVar != null) {
            str2 = t(null, r4fVar);
        }
        gk4 gk4Var = (gk4) this.x.remove(str2);
        byte b = 1;
        if (gk4Var != null) {
            yj4Var = gk4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (yj4Var != null) {
            N.a(yj4Var);
        }
        N.b(new xj4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        an.h3(new ak4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            an.h3(new bk4(this, document, z, (byte) 0));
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
            StringBuilder s = kl4.s(t);
            s.append(z ? "" : "p");
            String sb = s.toString();
            HashMap hashMap = this.H;
            if (hashMap.containsKey(sb)) {
                StringBuilder s2 = kl4.s(t);
                s2.append(z ? "p" : "");
                hashMap.put(s2.toString(), Boolean.TRUE);
                getNotificationCenter().k(e38.j1, t);
            }
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder s = kl4.s(t);
        s.append(z ? "p" : "");
        this.H.put(s.toString(), Boolean.TRUE);
        getNotificationCenter().k(e38.j1, t);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        uk4 uk4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? vh7.c5(document) ? 1 : vh7.W4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            uk4Var.getClass();
            uk4Var.i(new rk4(uk4Var, j, i2, i, str, 1));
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
            uk4Var.getClass();
            uk4Var.i(new rk4(uk4Var, j2, i3, r9, str, 1));
        }
    }

    public final void i(int i, TLRPC.Document document, mga mgaVar, r4f r4fVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && r4fVar == null && mgaVar == null) {
            return;
        }
        N.b(new ck4((Object) this, (Object) (fileLocation != null ? t(str, fileLocation) : document != null ? t(null, document) : mgaVar != null ? t(null, mgaVar) : r4fVar != null ? t(null, r4fVar) : null), i, (byte) 0));
    }

    public final void i0(final qhe qheVar, final String str) {
        final e34 e34Var = new e34(this, r0, (byte) 21);
        a38[] a38VarArr = {new a38() { // from class: vj4
            @Override // a38
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = e38.W1;
                String str2 = str;
                qhe qheVar2 = qheVar;
                e34 e34Var2 = e34Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        qheVar2.a((TLRPC.InputFile) objArr[1]);
                        e34Var2.run();
                        return;
                    }
                    return;
                }
                if (i == e38.X1 && objArr[0] == str2) {
                    qheVar2.a(null);
                    e34Var2.run();
                }
            }
        }};
        getNotificationCenter().a(a38VarArr[0], e38.W1);
        getNotificationCenter().a(a38VarArr[0], e38.X1);
        k0(false, 67108864, str, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().L);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((vh7) arrayList2.get(i)).L(true);
            if (((vh7) arrayList2.get(i)).z0) {
                arrayList.add((vh7) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        an.h3(new e34(this, arrayList, (byte) 23));
    }

    public final void j0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        N.b(new Runnable() { // from class: dk4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                hk4 hk4Var = hk4.this;
                HashMap hashMap = hk4Var.y;
                ConcurrentHashMap concurrentHashMap = hk4Var.h;
                ConcurrentHashMap concurrentHashMap2 = hk4Var.n;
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
                am4 am4Var = new am4(hk4Var.currentAccount, i, j2, str3, z4);
                xy5 xy5Var = hk4Var.I;
                if (xy5Var != null && j3 != 0) {
                    xy5Var.a(am4Var, str3, 0L, j3, z4);
                    am4Var = am4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, am4Var);
                } else {
                    concurrentHashMap.put(str3, am4Var);
                }
                if (z3) {
                    am4Var.E = true;
                }
                boolean z5 = z2;
                am4Var.o = new ek4(hk4Var, z4, str3, z5);
                if (z5) {
                    int i2 = hk4Var.s;
                    if (i2 >= 1) {
                        hk4Var.f.add(am4Var);
                        return;
                    } else {
                        hk4Var.s = i2 + 1;
                        am4Var.c();
                        return;
                    }
                }
                int i3 = hk4Var.r;
                if (i3 >= 1) {
                    hk4Var.e.add(am4Var);
                } else {
                    hk4Var.r = i3 + 1;
                    am4Var.c();
                }
            }
        });
    }

    public final void k0(boolean z, int i, String str, boolean z2) {
        j0(str, z, z2, 0L, i, false);
    }

    public final int l(String str) {
        rj4 rj4Var;
        int i = 0;
        if (str != null && (rj4Var = (rj4) this.w.get(str)) != null && rj4Var.l) {
            rj4Var.l = false;
            i = 1;
            if (!rj4Var.m && rj4Var.c0 >= 10485760) {
                rj4Var.m = true;
                return 2;
            }
        }
        return i;
    }

    public final void m(ArrayList arrayList) {
        uk4 uk4Var = this.d;
        uk4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        xq1 xq1Var = new xq1(uk4Var, arrayList2, jArr, countDownLatch, (byte) 15);
        uk4Var.d();
        jv3 jv3Var = uk4Var.a;
        Handler handler = jv3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(xq1Var);
        } else {
            synchronized (jv3Var.b) {
                ArrayList arrayList3 = jv3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new iv3(1, 0L, xq1Var));
                } else {
                    jv3Var.a.postAtFrontOfQueue(xq1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            mk4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        g19.r(jArr[0], sb);
        boolean z = a41.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            mk4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final int n(String str) {
        am4 am4Var;
        int i = 0;
        if (str != null && (am4Var = (am4) this.h.get(str)) != null && am4Var.T) {
            am4Var.T = false;
            i = 1;
            if (!am4Var.U && Math.max(am4Var.t, am4Var.G) >= 10485760) {
                am4Var.U = true;
                return 2;
            }
        }
        return i;
    }

    public final void p(String str, boolean z, long j, long j2, Float f) {
        N.b(new uj4(this, z, str, j, j2, f));
    }

    public final float v(String str, float f) {
        rj4 rj4Var;
        if (!TextUtils.isEmpty(str) && (rj4Var = (rj4) this.w.get(str)) != null) {
            ArrayList arrayList = rj4Var.O;
            if (rj4Var.c0 != 0 && arrayList != null) {
                return (rj4Var.f((int) (r5 * f), r5, arrayList) / rj4Var.c0) + f;
            }
        }
        return 0.0f;
    }
}
