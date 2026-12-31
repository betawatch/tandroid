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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class le4 extends jh0 {
    public static Pattern M;
    public static volatile tq3 N = new tq3("fileUploadQueue");
    public static SparseArray O = null;
    public static final le4[] P = new le4[4];
    public static final ee4 Q = new ee4();
    public final HashMap H;
    public pe I;
    public int J;
    public final ConcurrentHashMap K;
    public final fe4 L;
    public int a;
    public final ne4[] b;
    public final ne4[] c;
    public final ye4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public le4(int i) {
        super(i);
        this.b = new ne4[5];
        this.c = new ne4[5];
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
        this.L = new fe4(this, (byte) 0);
        this.d = new ye4(i);
        int i2 = 0;
        while (true) {
            ne4[] ne4VarArr = this.b;
            if (i2 >= ne4VarArr.length) {
                break;
            }
            ne4VarArr[i2] = new ne4(i, 0, N);
            this.c[i2] = new ne4(i, 1, N);
            i2++;
        }
        if (n21.a) {
            N.a(this.L);
            N.c(this.L, 10000L);
        }
    }

    public static File B(int i) {
        File file = (File) O.get(i);
        if (file == null && i != 4) {
            file = (File) O.get(4);
        }
        if (n21.b && file != null) {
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
                jvb jvbVar = document.attributes.get(i);
                if (jvbVar instanceof mvb) {
                    str = jvbVar.file_name;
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

    public static xe4 G(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof z77)) {
                if (!(obj instanceof e0d)) {
                    return null;
                }
                xe4 xe4Var = new xe4();
                xe4Var.a = ((e0d) obj).dialogId;
                xe4Var.c = 23;
                return xe4Var;
            }
            z77 z77Var = (z77) obj;
            xe4 xe4Var2 = new xe4();
            xe4Var2.b = z77Var.j1();
            xe4Var2.a = z77.E0(z77Var.k);
            xe4Var2.c = z77Var.D;
            xe4Var2.d = z77Var.a2();
            return xe4Var2;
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
            xe4 xe4Var3 = new xe4();
            xe4Var3.b = Integer.parseInt(matcher.group(1));
            xe4Var3.a = Long.parseLong(matcher.group(2));
            xe4Var3.c = Integer.parseInt(matcher.group(3));
            xe4Var3.d = Long.parseLong(matcher.group(4));
            return xe4Var3;
        } catch (Exception e) {
            qe4.g(e, true);
            return null;
        }
    }

    public static le4 I(int i) {
        le4 le4Var;
        le4[] le4VarArr = P;
        le4 le4Var2 = le4VarArr[i];
        if (le4Var2 != null) {
            return le4Var2;
        }
        synchronized (le4.class) {
            le4Var = le4VarArr[i];
            if (le4Var == null) {
                le4Var = new le4(i);
                le4VarArr[i] = le4Var;
            }
        }
        return le4Var;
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
                int i7 = document.key == null ? z77.e5(document) ? 1 : z77.Y4(document) ? 2 : 3 : 4;
                j = document.id;
                i = document.dc_id;
                B = B(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return M(y(((TLRPC.Photo) tLObject).sizes, pm.b1(true), false, null, false), str, false, z2);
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
                } else if (tLObject instanceof ebd) {
                    ebd ebdVar = (ebd) tLObject;
                    TLRPC.FileLocation fileLocation3 = ebdVar.location;
                    if (fileLocation3 == null || fileLocation3.key != null || ((fileLocation3.volume_id == -2147483648L && fileLocation3.local_id < 0) || ebdVar.size < 0)) {
                        i6 = 4;
                        B2 = B(4);
                    } else {
                        B2 = B(0);
                    }
                    TLRPC.FileLocation fileLocation4 = ebdVar.location;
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
                } else if ((tLObject instanceof q9d) || (tLObject instanceof wsb)) {
                    B = "s".equals("s") ? B(4) : B(0);
                } else if (tLObject instanceof o6g) {
                    o6g o6gVar = (o6g) tLObject;
                    B = o6gVar.e.startsWith("image/") ? B(0) : o6gVar.e.startsWith("audio/") ? B(1) : o6gVar.e.startsWith("video/") ? B(2) : B(3);
                } else if ((tLObject instanceof stc) || (tLObject instanceof m2a)) {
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
            return B != null ? new File("") : (j == 0 || (g = I(zhf.w0).d.g(i, i2, j, z2)) == null) ? new File(B, t(str, tLObject)) : new File(g);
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

    public static File O(fac facVar) {
        return P(facVar, false, true);
    }

    public static File P(fac facVar, boolean z, boolean z2) {
        TLRPC.PhotoSize y;
        TLRPC.PhotoSize y2;
        TLRPC.PhotoSize y3;
        if (facVar == null) {
            return new File("");
        }
        if (facVar instanceof whc) {
            TLRPC.Photo photo = facVar.action.photo;
            if (photo != null) {
                ArrayList<TLRPC.PhotoSize> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (y3 = y(arrayList, pm.b1(false), false, null, false)) != null) {
                    return M(y3, null, z, z2);
                }
            }
        } else {
            if (z77.s1(facVar) instanceof rfc) {
                return M(z77.s1(facVar).document, null, z || z77.s1(facVar).ttl_seconds != 0, z2);
            }
            if (z77.s1(facVar) instanceof fgc) {
                ArrayList<TLRPC.PhotoSize> arrayList2 = z77.s1(facVar).photo.sizes;
                if (arrayList2.size() > 0 && (y2 = y(arrayList2, pm.b1(true), false, null, true)) != null) {
                    return M(y2, null, z || z77.s1(facVar).ttl_seconds != 0, z2);
                }
            } else if (z77.s1(facVar) instanceof ogc) {
                if (z77.s1(facVar).webpage.document != null) {
                    return M(z77.s1(facVar).webpage.document, null, z, z2);
                }
                if (z77.s1(facVar).webpage.photo != null) {
                    ArrayList<TLRPC.PhotoSize> arrayList3 = z77.s1(facVar).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (y = y(arrayList3, pm.b1(false), false, null, false)) != null) {
                        return M(y, null, z, z2);
                    }
                }
            } else if (z77.s1(facVar) instanceof TLRPC.TL_messageMediaInvoice) {
                return M(((TLRPC.TL_messageMediaInvoice) z77.s1(facVar)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File Q(fac facVar) {
        return P(facVar, false, true);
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

    public static dbd U(TLRPC.Photo photo) {
        if (photo != null && photo.video_sizes != null) {
            for (int i = 0; i < photo.video_sizes.size(); i++) {
                dbd dbdVar = photo.video_sizes.get(i);
                if ((dbdVar instanceof fbd) || (dbdVar instanceof gbd)) {
                    return dbdVar;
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
            qe4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) O.get(i);
    }

    public static boolean o(int i, long j) {
        boolean p = zhf.h(l5.a(i).a).p();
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
        N.b(new be4(arrayList, i));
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
                return zo6.r(sb, document.id, substring);
            }
            return i + "_" + document.id;
        }
        if (tLObject instanceof m2a) {
            stc stcVar = ((m2a) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(stcVar.dc_id);
            sb2.append("_");
            return zo6.r(sb2, stcVar.id, ".jpg");
        }
        if (tLObject instanceof stc) {
            stc stcVar2 = (stc) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(stcVar2.dc_id);
            sb3.append("_");
            return zo6.r(sb3, stcVar2.id, ".jpg");
        }
        if (tLObject instanceof o6g) {
            o6g o6gVar = (o6g) tLObject;
            return Utilities.a(o6gVar.a) + "." + sq5.x(o6gVar.a, J(o6gVar.e));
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
        } else if (tLObject instanceof ebd) {
            ebd ebdVar = (ebd) tLObject;
            TLRPC.FileLocation fileLocation2 = ebdVar.location;
            if (fileLocation2 != null && !(fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(ebdVar.location.volume_id);
                sb5.append("_");
                sb5.append(ebdVar.location.local_id);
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
            if (tLObject instanceof q9d) {
                q9d q9dVar = (q9d) tLObject;
                if (q9dVar.photo_small != null) {
                    return "s".equals("s") ? t(str, q9dVar.photo_small) : t(str, q9dVar.photo_big);
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(q9dVar.photo_id);
                sb7.append("_s.");
                if (str == null) {
                    str = "jpg";
                }
                sb7.append(str);
                return sb7.toString();
            }
            if (tLObject instanceof wsb) {
                wsb wsbVar = (wsb) tLObject;
                if (wsbVar.photo_small != null) {
                    return "s".equals(null) ? t(str, wsbVar.photo_small) : t(str, wsbVar.photo_big);
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(wsbVar.photo_id);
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

    public static dbd z(int i, ArrayList arrayList) {
        TLRPC.FileLocation fileLocation;
        dbd dbdVar = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                dbd dbdVar2 = (dbd) arrayList.get(i3);
                if (dbdVar2 != null && !(dbdVar2 instanceof fbd) && !(dbdVar2 instanceof gbd)) {
                    int max = Math.max(dbdVar2.w, dbdVar2.h);
                    if (dbdVar == null || ((i > 100 && (fileLocation = dbdVar.location) != null && fileLocation.dc_id == Integer.MIN_VALUE) || (max <= i && i2 < max))) {
                        dbdVar = dbdVar2;
                        i2 = max;
                    }
                }
            }
        }
        return dbdVar;
    }

    public final void A(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().K);
        for (int i = 0; i < arrayList.size(); i++) {
            ((z77) arrayList.get(i)).Q = true;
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
            ((z77) arrayList.get(i)).Q = true;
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

    public final void Y(tq5 tq5Var, Object obj, String str, int i, int i2) {
        if (tq5Var == null) {
            return;
        }
        Z(tq5Var.i, tq5Var.h, tq5Var.v, tq5Var.f, tq5Var, obj, str, tq5Var.r(), i, (i2 != 0 || (tq5Var.c == null && (tq5Var.k == null || tq5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [de4, java.lang.Runnable] */
    public final void Z(final TLRPC.Document document, final m2a m2aVar, final o6g o6gVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final tq5 tq5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = t(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (document != null) {
                str2 = t(null, document);
            } else if (o6gVar != null) {
                str2 = t(null, o6gVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: de4
            @Override // java.lang.Runnable
            public final void run() {
                le4.this.b0(document, m2aVar, o6gVar, tL_fileLocationToBeDeprecated, tq5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            ke4 ke4Var = new ke4();
            ke4Var.a = r0;
            this.x.put(str3, ke4Var);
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
        N.b(new kd7((Object) this, z, (Object) str, (byte) 19));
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
    public final wd4 b0(TLRPC.Document document, m2a m2aVar, o6g o6gVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, tq5 tq5Var, Object obj, String str, long j, int i, xd4 xd4Var, long j2, boolean z, int i2) {
        int i3;
        Object obj2;
        int i4;
        int i5;
        String str2;
        File file;
        wd4 wd4Var;
        int i6;
        wd4 wd4Var2;
        long j3;
        int i7;
        long j4;
        int i8;
        long j5;
        File B;
        String str3;
        File file2;
        boolean z2;
        xe4 G;
        File file3;
        z77 z77Var;
        String str4;
        boolean z3;
        z77 z77Var2;
        File B2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String t = tL_fileLocationToBeDeprecated != null ? t(str, tL_fileLocationToBeDeprecated) : m2aVar != null ? t(null, m2aVar) : document != null ? t(null, document) : o6gVar != null ? t(null, o6gVar) : null;
        if (t == null || t.contains("-2147483648")) {
            return null;
        }
        if (t.startsWith("0_0")) {
            qe4.g(new RuntimeException("cant get hash from " + document), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(t) || t.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(t, new ke4());
        }
        if (document != null && (obj instanceof z77)) {
            z77 z77Var3 = (z77) obj;
            if (z77Var3.P && !z77Var3.Y2()) {
                ls3 downloadController = getDownloadController();
                downloadController.getClass();
                TLRPC.Document I0 = z77Var3.I0();
                if (I0 != null) {
                    pm.h3(new is3(downloadController, I0, z77Var3, (byte) 0));
                }
            }
        }
        wd4 wd4Var3 = (wd4) concurrentHashMap.get(t);
        int R = R(i);
        if (wd4Var3 != null) {
            if (i2 != 10 && wd4Var3.y) {
                wd4Var3.q(false);
            }
            wd4Var3.S0 = R > 0 ? i3 : 0;
            wd4Var3.b = xd4Var;
            wd4Var3.d = j2;
            wd4Var3.c = z;
            Utilities.d.b(new nd4(wd4Var3, xd4Var, (byte) 0));
            if (wd4Var3.T0 != R) {
                wd4Var3.T0 = R;
            } else {
                i3 = 0;
            }
            wd4Var3.b1.a(wd4Var3);
            je4 je4Var = wd4Var3.f0;
            if (je4Var != null) {
                long j6 = wd4Var3.Z;
                long j7 = wd4Var3.a0;
                if (j6 != j7 && j7 > 0) {
                    je4Var.a(wd4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                wd4Var3.b1.b(false);
            }
            return wd4Var3;
        }
        File B3 = B(4);
        int i9 = 3;
        if (m2aVar != null) {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            wd4Var = new wd4(m2aVar);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            wd4Var = new wd4(tq5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            if (document != null) {
                wd4Var2 = new wd4(obj2, document);
                if (z77.e5(document)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean Y4 = z77.Y4(document);
                    j4 = document.id;
                    i8 = document.dc_id;
                    if (Y4) {
                        i9 = 2;
                    }
                }
                if (!z77.v4(document)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    wd4Var = wd4Var2;
                }
            } else {
                if (o6gVar != null) {
                    wd4Var2 = new wd4(this.currentAccount, o6gVar);
                    if (o6gVar.b != null) {
                        i6 = 4;
                        wd4Var = wd4Var2;
                    } else if (o6gVar.e.equals("audio/ogg")) {
                        wd4Var = wd4Var2;
                        i6 = i3;
                    } else {
                        if (o6gVar.e.startsWith("video/")) {
                            wd4Var = wd4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!z77.F3(o6gVar) && o6gVar.e.startsWith("image/")) {
                            wd4Var = wd4Var2;
                            j3 = 0;
                            i6 = 0;
                        }
                        i7 = 0;
                    }
                } else {
                    wd4Var = wd4Var3;
                    i6 = 4;
                }
                j3 = 0;
                i7 = 0;
            }
            wd4Var = wd4Var2;
            i6 = i9;
            j3 = 0;
            i7 = 0;
        }
        int j9 = Utilities.j(wd4Var.T - 1, i5, 0);
        boolean z5 = obj2 instanceof e0d;
        ne4 ne4Var = (wd4Var.a0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                wd4Var.m0 = i3;
                wd4Var.n0 = false;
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
                            if ((i6 == 0 || i6 == 2) && !n21.b && (G = G(obj2)) != null) {
                                long j10 = G.a;
                                if (!getMessagesController().I2(j10) && !nth.B(j10)) {
                                    if (obj2 instanceof z77) {
                                        z77 z77Var4 = (z77) obj2;
                                        if (!z77Var4.u4()) {
                                            file3 = B;
                                            if (!z77.f5(z77Var4.k) && !z77Var4.Y2() && !z77Var4.k.noforwards) {
                                                z77Var = z77Var4;
                                                if (r8i.d(j10 < 0 ? 1 : gd2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, z77Var, this.currentAccount)) {
                                                    B = i6 == 0 ? B(100) : B(101);
                                                    if (B == null) {
                                                        B = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(D(document)) && (obj2 instanceof z77)) {
                                                z77Var2 = (z77) obj2;
                                                if (z77Var2.i3() && !z77Var2.u4() && !z77.f5(z77Var2.k)) {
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
                                                        wd4Var.Z0 = new ez(j5, i10, i6);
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
                                            z77Var = null;
                                            if (r8i.d(j10 < 0 ? 1 : gd2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, z77Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(D(document))) {
                                            z77Var2 = (z77) obj2;
                                            if (z77Var2.i3()) {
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
        wd4Var.Q0 = B;
        wd4Var.R0 = file;
        wd4Var.Q = i12;
        String str5 = str2;
        wd4Var.r = str5;
        wd4Var.s = str3;
        wd4Var.b1 = ne4Var;
        if (i2 == 10) {
            wd4Var.q(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        wd4Var.f0 = new je4(this, obj3, document, str5, i6);
        concurrentHashMap.put(str5, wd4Var);
        int i13 = i4;
        wd4Var.T0 = i13;
        xd4 xd4Var2 = xd4Var == null ? (xd4) yf4.L.get(Long.valueOf(j5)) : xd4Var;
        if (xd4Var2 != null) {
            wd4Var.b = xd4Var2;
            wd4Var.d = j2;
            wd4Var.c = z;
            Utilities.d.b(new nd4(wd4Var, xd4Var2, b));
        }
        ne4Var.a(wd4Var);
        ne4Var.b((!wd4Var.j || i13 < 1048576) ? false : z4);
        if (n21.a) {
            StringBuilder p = qp8.p("create load operation fileName=", str5, " documentName=");
            p.append(D(document));
            p.append(" size=");
            p.append(pm.j0(wd4Var.a0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) wd4Var.b1.d).indexOf(wd4Var));
            p.append(" account=");
            os2.w(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(wd4Var.T0);
            p.append(" stream=");
            p.append(xd4Var2);
            qe4.b(p.toString());
        }
        return wd4Var;
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            ke4 ke4Var = (ke4) this.x.get(str);
            de4 de4Var = ke4Var != null ? ke4Var.a : null;
            if (de4Var != null) {
                N.a(de4Var);
            }
            N.b(new ce4(this, str, (byte) 0));
        }
    }

    public final void c0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            pm.h3(new ge4(this, document, z, (byte) 1));
        } else {
            d0(document, z);
        }
    }

    public final void d(TLRPC.Document document) {
        g(document);
    }

    public final void d0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder t2 = of4.t(t);
        t2.append(z ? "p" : "");
        if (this.H.remove(t2.toString()) != null) {
            getNotificationCenter().k(ws7.j1, t);
        }
    }

    public final void e(TLRPC.Document document, m2a m2aVar, o6g o6gVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && document == null && o6gVar == null && m2aVar == null && TextUtils.isEmpty(str2)) {
            return;
        }
        de4 de4Var = null;
        if (fileLocation != null) {
            str2 = t(str, fileLocation);
        } else if (document != null) {
            str2 = t(null, document);
        } else if (m2aVar != null) {
            str2 = t(null, m2aVar);
        } else if (o6gVar != null) {
            str2 = t(null, o6gVar);
        }
        ke4 ke4Var = (ke4) this.x.remove(str2);
        byte b = 1;
        if (ke4Var != null) {
            de4Var = ke4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (de4Var != null) {
            N.a(de4Var);
        }
        N.b(new ce4(this, str2, b));
        if (!z || document == null) {
            return;
        }
        pm.h3(new fe4(this, b));
    }

    public final void e0(TLRPC.Document document, boolean z, boolean z2) {
        if (document == null) {
            return;
        }
        if (z2) {
            pm.h3(new ge4(this, document, z, (byte) 0));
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
            StringBuilder t2 = of4.t(t);
            t2.append(z ? "" : "p");
            String sb = t2.toString();
            HashMap hashMap = this.H;
            if (hashMap.containsKey(sb)) {
                StringBuilder t3 = of4.t(t);
                t3.append(z ? "p" : "");
                hashMap.put(t3.toString(), Boolean.TRUE);
                getNotificationCenter().k(ws7.j1, t);
            }
        }
    }

    public final void g(TLRPC.Document document) {
        e(document, null, null, null, null, null);
    }

    public final void g0(TLRPC.Document document, boolean z) {
        String t = t(null, document);
        StringBuilder t2 = of4.t(t);
        t2.append(z ? "p" : "");
        this.H.put(t2.toString(), Boolean.TRUE);
        getNotificationCenter().k(ws7.j1, t);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof TLRPC.Document;
        ye4 ye4Var = this.d;
        if (z) {
            TLRPC.Document document = (TLRPC.Document) tLObject;
            int i = document.key == null ? z77.e5(document) ? 1 : z77.Y4(document) ? 2 : 3 : 4;
            long j = document.id;
            int i2 = document.dc_id;
            ye4Var.getClass();
            ye4Var.i(new ve4(ye4Var, j, i2, i, str, 1));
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
            ye4Var.getClass();
            ye4Var.i(new ve4(ye4Var, j2, i3, r9, str, 1));
        }
    }

    public final void i(int i, TLRPC.Document document, m2a m2aVar, o6g o6gVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && document == null && o6gVar == null && m2aVar == null) {
            return;
        }
        N.b(new he4((Object) this, (Object) (fileLocation != null ? t(str, fileLocation) : document != null ? t(null, document) : m2aVar != null ? t(null, m2aVar) : o6gVar != null ? t(null, o6gVar) : null), i, (byte) 0));
    }

    public final void i0(final yjf yjfVar, final String str) {
        final ly3 ly3Var = new ly3(this, r0, (byte) 21);
        ss7[] ss7VarArr = {new ss7() { // from class: ae4
            @Override // ss7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = ws7.W1;
                String str2 = str;
                yjf yjfVar2 = yjfVar;
                ly3 ly3Var2 = ly3Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        yjfVar2.a((k1c) objArr[1]);
                        ly3Var2.run();
                        return;
                    }
                    return;
                }
                if (i == ws7.X1 && objArr[0] == str2) {
                    yjfVar2.a(null);
                    ly3Var2.run();
                }
            }
        }};
        getNotificationCenter().a(ss7VarArr[0], ws7.W1);
        getNotificationCenter().a(ss7VarArr[0], ws7.X1);
        k0(false, 67108864, str, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().L);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((z77) arrayList2.get(i)).L(true);
            if (((z77) arrayList2.get(i)).z0) {
                arrayList.add((z77) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        pm.h3(new ly3(this, arrayList, (byte) 23));
    }

    public final void j0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        N.b(new Runnable() { // from class: ie4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                le4 le4Var = le4.this;
                HashMap hashMap = le4Var.y;
                ConcurrentHashMap concurrentHashMap = le4Var.h;
                ConcurrentHashMap concurrentHashMap2 = le4Var.n;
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
                eg4 eg4Var = new eg4(le4Var.currentAccount, i, j2, str3, z4);
                pe peVar = le4Var.I;
                if (peVar != null && j3 != 0) {
                    peVar.x(eg4Var, str3, 0L, j3, z4);
                    eg4Var = eg4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, eg4Var);
                } else {
                    concurrentHashMap.put(str3, eg4Var);
                }
                if (z3) {
                    eg4Var.E = true;
                }
                boolean z5 = z2;
                eg4Var.o = new k44(le4Var, z4, str3, z5);
                if (z5) {
                    int i2 = le4Var.s;
                    if (i2 >= 1) {
                        le4Var.f.add(eg4Var);
                        return;
                    } else {
                        le4Var.s = i2 + 1;
                        eg4Var.c();
                        return;
                    }
                }
                int i3 = le4Var.r;
                if (i3 >= 1) {
                    le4Var.e.add(eg4Var);
                } else {
                    le4Var.r = i3 + 1;
                    eg4Var.c();
                }
            }
        });
    }

    public final void k0(boolean z, int i, String str, boolean z2) {
        j0(str, z, z2, 0L, i, false);
    }

    public final int l(String str) {
        wd4 wd4Var;
        int i = 0;
        if (str != null && (wd4Var = (wd4) this.w.get(str)) != null && wd4Var.l) {
            wd4Var.l = false;
            i = 1;
            if (!wd4Var.m && wd4Var.a0 >= 10485760) {
                wd4Var.m = true;
                return 2;
            }
        }
        return i;
    }

    public final void m(ArrayList arrayList) {
        ye4 ye4Var = this.d;
        ye4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        wo1 wo1Var = new wo1(ye4Var, arrayList2, jArr, countDownLatch, (byte) 15);
        ye4Var.d();
        tq3 tq3Var = ye4Var.a;
        Handler handler = tq3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(wo1Var);
        } else {
            synchronized (tq3Var.b) {
                ArrayList arrayList3 = tq3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new sq3(1, 0L, wo1Var));
                } else {
                    tq3Var.a.postAtFrontOfQueue(wo1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            qe4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        qp8.r(jArr[0], sb);
        boolean z = n21.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            qe4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final int n(String str) {
        eg4 eg4Var;
        int i = 0;
        if (str != null && (eg4Var = (eg4) this.h.get(str)) != null && eg4Var.T) {
            eg4Var.T = false;
            i = 1;
            if (!eg4Var.U && Math.max(eg4Var.t, eg4Var.G) >= 10485760) {
                eg4Var.U = true;
                return 2;
            }
        }
        return i;
    }

    public final void p(String str, boolean z, long j, long j2, Float f) {
        N.b(new zd4(this, z, str, j, j2, f));
    }

    public final float v(String str, float f) {
        wd4 wd4Var;
        if (!TextUtils.isEmpty(str) && (wd4Var = (wd4) this.w.get(str)) != null) {
            ArrayList arrayList = wd4Var.N;
            if (wd4Var.a0 != 0 && arrayList != null) {
                return (wd4Var.h((int) (r5 * f), r5, arrayList) / wd4Var.a0) + f;
            }
        }
        return 0.0f;
    }
}
