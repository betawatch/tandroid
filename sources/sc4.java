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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class sc4 extends ih0 {
    public static Pattern M;
    public static volatile kp3 N = new kp3("fileUploadQueue");
    public static SparseArray O = null;
    public static final sc4[] P = new sc4[4];
    public static final lc4 Q = new lc4();
    public final HashMap H;
    public pe I;
    public int J;
    public final ConcurrentHashMap K;
    public final mc4 L;
    public int a;
    public final uc4[] b;
    public final uc4[] c;
    public final fd4 d;
    public final LinkedList e;
    public final LinkedList f;
    public final ConcurrentHashMap h;
    public final ConcurrentHashMap n;
    public int r;
    public int s;
    public final ConcurrentHashMap w;
    public final ConcurrentHashMap x;
    public final HashMap y;

    public sc4(int i) {
        super(i);
        this.b = new uc4[5];
        this.c = new uc4[5];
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
        this.L = new mc4(this, (byte) 0);
        this.d = new fd4(i);
        int i2 = 0;
        while (true) {
            uc4[] uc4VarArr = this.b;
            if (i2 >= uc4VarArr.length) {
                break;
            }
            uc4VarArr[i2] = new uc4(i, 0, N);
            this.c[i2] = new uc4(i, 1, N);
            i2++;
        }
        if (i21.a) {
            N.a(this.L);
            N.c(this.L, 10000L);
        }
    }

    public static File B(int i) {
        File file = (File) O.get(i);
        if (file == null && i != 4) {
            file = (File) O.get(4);
        }
        if (i21.b && file != null) {
            try {
                if (!file.isDirectory()) {
                    file.mkdirs();
                }
            } catch (Exception unused) {
            }
        }
        return file;
    }

    public static String C(dsb dsbVar) {
        String D = D(dsbVar);
        int lastIndexOf = D.lastIndexOf(46);
        String substring = lastIndexOf != -1 ? D.substring(lastIndexOf + 1) : null;
        if (substring == null || substring.length() == 0) {
            substring = dsbVar.mime_type;
        }
        if (substring == null) {
            substring = "";
        }
        return substring.toUpperCase();
    }

    public static String D(dsb dsbVar) {
        String str = null;
        if (dsbVar == null) {
            return null;
        }
        String str2 = dsbVar.file_name_fixed;
        if (str2 != null) {
            return str2;
        }
        String str3 = dsbVar.file_name;
        if (str3 == null) {
            for (int i = 0; i < dsbVar.attributes.size(); i++) {
                esb esbVar = dsbVar.attributes.get(i);
                if (esbVar instanceof jsb) {
                    str = ((jsb) esbVar).file_name;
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

    public static ed4 G(Object obj) {
        if (!(obj instanceof String)) {
            if (!(obj instanceof n57)) {
                if (!(obj instanceof i0d)) {
                    return null;
                }
                ed4 ed4Var = new ed4();
                ed4Var.a = ((i0d) obj).dialogId;
                ed4Var.c = 23;
                return ed4Var;
            }
            n57 n57Var = (n57) obj;
            ed4 ed4Var2 = new ed4();
            ed4Var2.b = n57Var.j1();
            ed4Var2.a = n57.E0(n57Var.k);
            ed4Var2.c = n57Var.D;
            ed4Var2.d = n57Var.a2();
            return ed4Var2;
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
            ed4 ed4Var3 = new ed4();
            ed4Var3.b = Integer.parseInt(matcher.group(1));
            ed4Var3.a = Long.parseLong(matcher.group(2));
            ed4Var3.c = Integer.parseInt(matcher.group(3));
            ed4Var3.d = Long.parseLong(matcher.group(4));
            return ed4Var3;
        } catch (Exception e) {
            xc4.g(e, true);
            return null;
        }
    }

    public static sc4 I(int i) {
        sc4 sc4Var;
        sc4[] sc4VarArr = P;
        sc4 sc4Var2 = sc4VarArr[i];
        if (sc4Var2 != null) {
            return sc4Var2;
        }
        synchronized (sc4.class) {
            sc4Var = sc4VarArr[i];
            if (sc4Var == null) {
                sc4Var = new sc4(i);
                sc4VarArr[i] = sc4Var;
            }
        }
        return sc4Var;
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
            if (tLObject instanceof dsb) {
                dsb dsbVar = (dsb) tLObject;
                if (!TextUtils.isEmpty(dsbVar.localPath)) {
                    return new File(dsbVar.localPath);
                }
                int i7 = dsbVar.key == null ? n57.e5(dsbVar) ? 1 : n57.Y4(dsbVar) ? 2 : 3 : 4;
                j = dsbVar.id;
                i = dsbVar.dc_id;
                B = B(i7);
                i2 = i7;
            } else {
                if (tLObject instanceof TLRPC.Photo) {
                    return M(y(((TLRPC.Photo) tLObject).sizes, pm.b1(true), false, null, false), str, false, z2);
                }
                if (tLObject instanceof qnc) {
                    qnc qncVar = (qnc) tLObject;
                    if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
                        B2 = null;
                    } else {
                        TLRPC.FileLocation fileLocation = qncVar.location;
                        if (fileLocation == null || fileLocation.key != null || ((fileLocation.volume_id == -2147483648L && fileLocation.local_id < 0) || qncVar.size < 0)) {
                            i6 = 4;
                            B2 = B(4);
                        } else {
                            B2 = B(0);
                        }
                    }
                    TLRPC.FileLocation fileLocation2 = qncVar.location;
                    j3 = fileLocation2.volume_id;
                    i4 = fileLocation2.dc_id;
                    i5 = fileLocation2.local_id;
                } else if (tLObject instanceof ibd) {
                    ibd ibdVar = (ibd) tLObject;
                    TLRPC.FileLocation fileLocation3 = ibdVar.location;
                    if (fileLocation3 == null || fileLocation3.key != null || ((fileLocation3.volume_id == -2147483648L && fileLocation3.local_id < 0) || ibdVar.size < 0)) {
                        i6 = 4;
                        B2 = B(4);
                    } else {
                        B2 = B(0);
                    }
                    TLRPC.FileLocation fileLocation4 = ibdVar.location;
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
                } else if ((tLObject instanceof u9d) || (tLObject instanceof cob)) {
                    B = "s".equals("s") ? B(4) : B(0);
                } else if (tLObject instanceof k6g) {
                    k6g k6gVar = (k6g) tLObject;
                    B = k6gVar.e.startsWith("image/") ? B(0) : k6gVar.e.startsWith("audio/") ? B(1) : k6gVar.e.startsWith("video/") ? B(2) : B(3);
                } else if ((tLObject instanceof ktc) || (tLObject instanceof cy9)) {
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
            return B != null ? new File("") : (j == 0 || (g = I(yhf.w0).d.g(i, i2, j, z2)) == null) ? new File(B, t(str, tLObject)) : new File(g);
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

    public static File O(a9c a9cVar) {
        return P(a9cVar, false, true);
    }

    public static File P(a9c a9cVar, boolean z, boolean z2) {
        qnc y;
        qnc y2;
        qnc y3;
        if (a9cVar == null) {
            return new File("");
        }
        if (a9cVar instanceof ogc) {
            TLRPC.Photo photo = a9cVar.action.photo;
            if (photo != null) {
                ArrayList<qnc> arrayList = photo.sizes;
                if (arrayList.size() > 0 && (y3 = y(arrayList, pm.b1(false), false, null, false)) != null) {
                    return M(y3, null, z, z2);
                }
            }
        } else {
            if (n57.s1(a9cVar) instanceof kec) {
                return M(n57.s1(a9cVar).document, null, z || n57.s1(a9cVar).ttl_seconds != 0, z2);
            }
            if (n57.s1(a9cVar) instanceof zec) {
                ArrayList<qnc> arrayList2 = n57.s1(a9cVar).photo.sizes;
                if (arrayList2.size() > 0 && (y2 = y(arrayList2, pm.b1(true), false, null, true)) != null) {
                    return M(y2, null, z || n57.s1(a9cVar).ttl_seconds != 0, z2);
                }
            } else if (n57.s1(a9cVar) instanceof ifc) {
                if (n57.s1(a9cVar).webpage.document != null) {
                    return M(n57.s1(a9cVar).webpage.document, null, z, z2);
                }
                if (n57.s1(a9cVar).webpage.photo != null) {
                    ArrayList<qnc> arrayList3 = n57.s1(a9cVar).webpage.photo.sizes;
                    if (arrayList3.size() > 0 && (y = y(arrayList3, pm.b1(false), false, null, false)) != null) {
                        return M(y, null, z, z2);
                    }
                }
            } else if (n57.s1(a9cVar) instanceof wec) {
                return M(((wec) n57.s1(a9cVar)).photo, null, true, z2);
            }
        }
        return new File("");
    }

    public static File Q(a9c a9cVar) {
        return P(a9cVar, false, true);
    }

    public static znc T(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        for (int i = 0; i < arrayList.size(); i++) {
            qnc qncVar = (qnc) arrayList.get(i);
            if (qncVar instanceof znc) {
                return (znc) qncVar;
            }
        }
        return null;
    }

    public static hbd U(TLRPC.Photo photo) {
        if (photo != null && photo.video_sizes != null) {
            for (int i = 0; i < photo.video_sizes.size(); i++) {
                hbd hbdVar = photo.video_sizes.get(i);
                if ((hbdVar instanceof jbd) || (hbdVar instanceof kbd)) {
                    return hbdVar;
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
            xc4.g(e, false);
            if (z) {
                a(countDownLatch, false);
            }
        }
    }

    public static File k(int i) {
        return (File) O.get(i);
    }

    public static boolean o(int i, long j) {
        boolean p = yhf.h(l5.a(i).a).p();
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
        N.b(new ic4(arrayList, i));
    }

    public static String s(String str) {
        return str != null ? str.replaceAll("[\u0001-\u001f<>\u202e:\"/\\\\|?*\u007f]+", "").trim() : str;
    }

    public static String t(String str, TLObject tLObject) {
        if (tLObject instanceof dsb) {
            dsb dsbVar = (dsb) tLObject;
            String D = D(dsbVar);
            int lastIndexOf = D.lastIndexOf(46);
            String substring = lastIndexOf != -1 ? D.substring(lastIndexOf) : "";
            if (substring.length() <= 1) {
                substring = E(dsbVar.mime_type);
            }
            int length = substring.length();
            int i = dsbVar.dc_id;
            if (length > 1) {
                StringBuilder sb = new StringBuilder();
                sb.append(i);
                sb.append("_");
                return tm6.s(sb, dsbVar.id, substring);
            }
            return i + "_" + dsbVar.id;
        }
        if (tLObject instanceof cy9) {
            ktc ktcVar = ((cy9) tLObject).b;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ktcVar.dc_id);
            sb2.append("_");
            return tm6.s(sb2, ktcVar.id, ".jpg");
        }
        if (tLObject instanceof ktc) {
            ktc ktcVar2 = (ktc) tLObject;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(ktcVar2.dc_id);
            sb3.append("_");
            return tm6.s(sb3, ktcVar2.id, ".jpg");
        }
        if (tLObject instanceof k6g) {
            k6g k6gVar = (k6g) tLObject;
            return Utilities.a(k6gVar.a) + "." + uo5.x(k6gVar.a, J(k6gVar.e));
        }
        if (tLObject instanceof qnc) {
            qnc qncVar = (qnc) tLObject;
            TLRPC.FileLocation fileLocation = qncVar.location;
            if (fileLocation != null && !(fileLocation instanceof TLRPC.TL_fileLocationUnavailable)) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(qncVar.location.volume_id);
                sb4.append("_");
                sb4.append(qncVar.location.local_id);
                sb4.append(".");
                if (str == null) {
                    str = "jpg";
                }
                sb4.append(str);
                return sb4.toString();
            }
        } else if (tLObject instanceof ibd) {
            ibd ibdVar = (ibd) tLObject;
            TLRPC.FileLocation fileLocation2 = ibdVar.location;
            if (fileLocation2 != null && !(fileLocation2 instanceof TLRPC.TL_fileLocationUnavailable)) {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(ibdVar.location.volume_id);
                sb5.append("_");
                sb5.append(ibdVar.location.local_id);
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
            if (tLObject instanceof u9d) {
                u9d u9dVar = (u9d) tLObject;
                if (u9dVar.photo_small != null) {
                    return "s".equals("s") ? t(str, u9dVar.photo_small) : t(str, u9dVar.photo_big);
                }
                StringBuilder sb7 = new StringBuilder();
                sb7.append(u9dVar.photo_id);
                sb7.append("_s.");
                if (str == null) {
                    str = "jpg";
                }
                sb7.append(str);
                return sb7.toString();
            }
            if (tLObject instanceof cob) {
                cob cobVar = (cob) tLObject;
                if (cobVar.photo_small != null) {
                    return "s".equals(null) ? t(str, cobVar.photo_small) : t(str, cobVar.photo_big);
                }
                StringBuilder sb8 = new StringBuilder();
                sb8.append(cobVar.photo_id);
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

    public static qnc w(int i, ArrayList arrayList) {
        return y(arrayList, i, false, null, false);
    }

    public static qnc x(int i, ArrayList arrayList, boolean z) {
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
    public static qnc y(ArrayList arrayList, int i, boolean z, qnc qncVar, boolean z2) {
        int max;
        qnc qncVar2 = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                qnc qncVar3 = (qnc) arrayList.get(i3);
                if (qncVar3 != null && qncVar3 != qncVar && !(qncVar3 instanceof vnc) && !(qncVar3 instanceof tnc) && (!z2 || !(qncVar3 instanceof znc))) {
                    if (z) {
                        max = Math.min(qncVar3.h, qncVar3.w);
                        if (qncVar2 != null) {
                            if (i > 100) {
                                TLRPC.FileLocation fileLocation = qncVar2.location;
                                if (fileLocation != null) {
                                }
                            }
                            if (!(qncVar3 instanceof rnc)) {
                                if (i > i2) {
                                    if (i2 >= max) {
                                    }
                                }
                            }
                        }
                        qncVar2 = qncVar3;
                        i2 = max;
                    } else {
                        max = Math.max(qncVar3.w, qncVar3.h);
                        if (qncVar2 != null) {
                            if (i > 100) {
                                TLRPC.FileLocation fileLocation2 = qncVar2.location;
                                if (fileLocation2 != null) {
                                }
                            }
                            if (!(qncVar3 instanceof rnc)) {
                                if (max <= i) {
                                    if (i2 >= max) {
                                    }
                                }
                            }
                        }
                        qncVar2 = qncVar3;
                        i2 = max;
                    }
                }
            }
        }
        return qncVar2;
    }

    public static hbd z(int i, ArrayList arrayList) {
        TLRPC.FileLocation fileLocation;
        hbd hbdVar = null;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i2 = 0;
            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                hbd hbdVar2 = (hbd) arrayList.get(i3);
                if (hbdVar2 != null && !(hbdVar2 instanceof jbd) && !(hbdVar2 instanceof kbd)) {
                    int max = Math.max(hbdVar2.w, hbdVar2.h);
                    if (hbdVar == null || ((i > 100 && (fileLocation = hbdVar.location) != null && fileLocation.dc_id == Integer.MIN_VALUE) || (max <= i && i2 < max))) {
                        hbdVar = hbdVar2;
                        i2 = max;
                    }
                }
            }
        }
        return hbdVar;
    }

    public final void A(ArrayList arrayList) {
        arrayList.clear();
        arrayList.addAll(getDownloadController().K);
        for (int i = 0; i < arrayList.size(); i++) {
            ((n57) arrayList.get(i)).Q = true;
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
            ((n57) arrayList.get(i)).Q = true;
        }
    }

    public final boolean V(String str) {
        return str != null && this.x.containsKey(str);
    }

    public final boolean W(dsb dsbVar, boolean z) {
        if (dsbVar == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(t(null, dsbVar));
        sb.append(z ? "p" : "");
        return this.H.containsKey(sb.toString());
    }

    public final void Y(vo5 vo5Var, Object obj, String str, int i, int i2) {
        if (vo5Var == null) {
            return;
        }
        Z(vo5Var.i, vo5Var.h, vo5Var.v, vo5Var.f, vo5Var, obj, str, vo5Var.r(), i, (i2 != 0 || (vo5Var.c == null && (vo5Var.k == null || vo5Var.r() != 0))) ? i2 : 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [java.lang.Runnable, nc4] */
    public final void Z(final dsb dsbVar, final cy9 cy9Var, final k6g k6gVar, final TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, final vo5 vo5Var, final Object obj, final String str, final long j, final int i, final int i2) {
        String str2;
        if (tL_fileLocationToBeDeprecated != null) {
            str2 = t(str, tL_fileLocationToBeDeprecated);
        } else {
            str2 = null;
            if (dsbVar != null) {
                str2 = t(null, dsbVar);
            } else if (k6gVar != null) {
                str2 = t(null, k6gVar);
            }
        }
        String str3 = str2;
        ?? r0 = new Runnable() { // from class: nc4
            @Override // java.lang.Runnable
            public final void run() {
                sc4.this.b0(dsbVar, cy9Var, k6gVar, tL_fileLocationToBeDeprecated, vo5Var, obj, str, j, i, null, 0L, false, i2);
            }
        };
        if (i2 != 10 && !TextUtils.isEmpty(str3) && !str3.contains("-2147483648")) {
            rc4 rc4Var = new rc4();
            rc4Var.a = r0;
            this.x.put(str3, rc4Var);
        }
        N.b(r0);
    }

    public final void a0(dsb dsbVar, Object obj, int i, int i2) {
        if (dsbVar == null) {
            return;
        }
        Z(dsbVar, null, null, null, null, obj, null, 0L, i, (i2 != 0 || dsbVar.key == null) ? i2 : 1);
    }

    public final void b(String str, boolean z) {
        if (str == null) {
            return;
        }
        N.b(new xa7((Object) this, z, (Object) str, (byte) 19));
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
    public final dc4 b0(dsb dsbVar, cy9 cy9Var, k6g k6gVar, TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated, vo5 vo5Var, Object obj, String str, long j, int i, ec4 ec4Var, long j2, boolean z, int i2) {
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
        File B;
        String str3;
        File file2;
        boolean z2;
        ed4 G;
        File file3;
        n57 n57Var;
        String str4;
        boolean z3;
        n57 n57Var2;
        File B2;
        boolean z4;
        ConcurrentHashMap concurrentHashMap = this.w;
        String t = tL_fileLocationToBeDeprecated != null ? t(str, tL_fileLocationToBeDeprecated) : cy9Var != null ? t(null, cy9Var) : dsbVar != null ? t(null, dsbVar) : k6gVar != null ? t(null, k6gVar) : null;
        if (t == null || t.contains("-2147483648")) {
            return null;
        }
        if (t.startsWith("0_0")) {
            xc4.g(new RuntimeException("cant get hash from " + dsbVar), true);
            return null;
        }
        if (i2 == 10 || TextUtils.isEmpty(t) || t.contains("-2147483648")) {
            i3 = 1;
        } else {
            i3 = 1;
            this.x.put(t, new rc4());
        }
        if (dsbVar != null && (obj instanceof n57)) {
            n57 n57Var3 = (n57) obj;
            if (n57Var3.P && !n57Var3.Y2()) {
                cr3 downloadController = getDownloadController();
                downloadController.getClass();
                dsb I0 = n57Var3.I0();
                if (I0 != null) {
                    pm.h3(new yq3(downloadController, I0, n57Var3, (byte) 0));
                }
            }
        }
        dc4 dc4Var3 = (dc4) concurrentHashMap.get(t);
        int R = R(i);
        if (dc4Var3 != null) {
            if (i2 != 10 && dc4Var3.y) {
                dc4Var3.q(false);
            }
            dc4Var3.S0 = R > 0 ? i3 : 0;
            dc4Var3.b = ec4Var;
            dc4Var3.d = j2;
            dc4Var3.c = z;
            Utilities.d.b(new ub4(dc4Var3, ec4Var, (byte) 0));
            if (dc4Var3.T0 != R) {
                dc4Var3.T0 = R;
            } else {
                i3 = 0;
            }
            dc4Var3.b1.a(dc4Var3);
            qc4 qc4Var = dc4Var3.f0;
            if (qc4Var != null) {
                long j6 = dc4Var3.Z;
                long j7 = dc4Var3.a0;
                if (j6 != j7 && j7 > 0) {
                    qc4Var.a(dc4Var3, j6, j7);
                }
            }
            if (i3 != 0) {
                dc4Var3.b1.b(false);
            }
            return dc4Var3;
        }
        File B3 = B(4);
        int i9 = 3;
        if (cy9Var != null) {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i6 = 3;
            j3 = 0;
            i7 = 0;
            dc4Var = new dc4(cy9Var);
        } else if (tL_fileLocationToBeDeprecated != null) {
            long j8 = tL_fileLocationToBeDeprecated.volume_id;
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            i7 = tL_fileLocationToBeDeprecated.dc_id + (tL_fileLocationToBeDeprecated.local_id << 16);
            j3 = j8;
            dc4Var = new dc4(vo5Var, obj2, str, j);
            i6 = 0;
        } else {
            obj2 = obj;
            i4 = R;
            i5 = 4;
            str2 = t;
            file = B3;
            if (dsbVar != null) {
                dc4Var2 = new dc4(dsbVar, obj2);
                if (n57.e5(dsbVar)) {
                    i9 = i3;
                    j4 = 0;
                    i8 = 0;
                } else {
                    boolean Y4 = n57.Y4(dsbVar);
                    j4 = dsbVar.id;
                    i8 = dsbVar.dc_id;
                    if (Y4) {
                        i9 = 2;
                    }
                }
                if (!n57.v4(dsbVar)) {
                    i7 = i8;
                    j3 = j4;
                    i6 = i9;
                    dc4Var = dc4Var2;
                }
            } else {
                if (k6gVar != null) {
                    dc4Var2 = new dc4(this.currentAccount, k6gVar);
                    if (k6gVar.b != null) {
                        i6 = 4;
                        dc4Var = dc4Var2;
                    } else if (k6gVar.e.equals("audio/ogg")) {
                        dc4Var = dc4Var2;
                        i6 = i3;
                    } else {
                        if (k6gVar.e.startsWith("video/")) {
                            dc4Var = dc4Var2;
                            j3 = 0;
                            i6 = 2;
                        } else if (!n57.G3(k6gVar) && k6gVar.e.startsWith("image/")) {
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
        int j9 = Utilities.j(dc4Var.T - 1, i5, 0);
        boolean z5 = obj2 instanceof i0d;
        uc4 uc4Var = (dc4Var.a0 > 20971520 || z5) ? this.c[j9] : this.b[j9];
        if (i2 != 0 && i2 != 10 && !z5) {
            if (i2 == 2) {
                dc4Var.m0 = i3;
                dc4Var.n0 = false;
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
                            if ((i6 == 0 || i6 == 2) && !i21.b && (G = G(obj2)) != null) {
                                long j10 = G.a;
                                if (!getMessagesController().I2(j10) && !pth.B(j10)) {
                                    if (obj2 instanceof n57) {
                                        n57 n57Var4 = (n57) obj2;
                                        if (!n57Var4.u4()) {
                                            file3 = B;
                                            if (!n57.f5(n57Var4.k) && !n57Var4.Y2() && !n57Var4.k.noforwards) {
                                                n57Var = n57Var4;
                                                if (e9i.d(j10 < 0 ? 1 : lc2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, n57Var, this.currentAccount)) {
                                                    B = i6 == 0 ? B(100) : B(101);
                                                    if (B == null) {
                                                        B = file3;
                                                        z3 = false;
                                                    }
                                                    z3 = true;
                                                }
                                            }
                                            if (!TextUtils.isEmpty(D(dsbVar)) && (obj2 instanceof n57)) {
                                                n57Var2 = (n57) obj2;
                                                if (n57Var2.i3() && !n57Var2.u4() && !n57.f5(n57Var2.k)) {
                                                    String D = D(dsbVar);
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
                                                        dc4Var.Z0 = new dz(j5, i10, i6);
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
                                            n57Var = null;
                                            if (e9i.d(j10 < 0 ? 1 : lc2.V(getMessagesController().O0(Long.valueOf(-j10))) ? 4 : 2, G, n57Var, this.currentAccount)) {
                                            }
                                        }
                                        if (!TextUtils.isEmpty(D(dsbVar))) {
                                            n57Var2 = (n57) obj2;
                                            if (n57Var2.i3()) {
                                                String D2 = D(dsbVar);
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
                            if (!TextUtils.isEmpty(D(dsbVar))) {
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
        dc4Var.Q0 = B;
        dc4Var.R0 = file;
        dc4Var.Q = i12;
        String str5 = str2;
        dc4Var.r = str5;
        dc4Var.s = str3;
        dc4Var.b1 = uc4Var;
        if (i2 == 10) {
            dc4Var.q(true);
            z4 = true;
        } else {
            z4 = true;
        }
        Object obj3 = obj2;
        byte b = 0;
        dc4Var.f0 = new qc4(this, obj3, dsbVar, str5, i6);
        concurrentHashMap.put(str5, dc4Var);
        int i13 = i4;
        dc4Var.T0 = i13;
        ec4 ec4Var2 = ec4Var == null ? (ec4) fe4.L.get(Long.valueOf(j5)) : ec4Var;
        if (ec4Var2 != null) {
            dc4Var.b = ec4Var2;
            dc4Var.d = j2;
            dc4Var.c = z;
            Utilities.d.b(new ub4(dc4Var, ec4Var2, b));
        }
        uc4Var.a(dc4Var);
        uc4Var.b((!dc4Var.j || i13 < 1048576) ? false : z4);
        if (i21.a) {
            StringBuilder p = qm8.p("create load operation fileName=", str5, " documentName=");
            p.append(D(dsbVar));
            p.append(" size=");
            p.append(pm.j0(dc4Var.a0, false, false));
            p.append(" position in queue ");
            p.append(((ArrayList) dc4Var.b1.d).indexOf(dc4Var));
            p.append(" account=");
            sr2.v(p, this.currentAccount, " cacheType=", i2, " priority=");
            p.append(dc4Var.T0);
            p.append(" stream=");
            p.append(ec4Var2);
            xc4.b(p.toString());
        }
        return dc4Var;
    }

    public final void c() {
        for (String str : this.x.keySet()) {
            rc4 rc4Var = (rc4) this.x.get(str);
            nc4 nc4Var = rc4Var != null ? rc4Var.a : null;
            if (nc4Var != null) {
                N.a(nc4Var);
            }
            N.b(new jc4(this, str, (byte) 0));
        }
    }

    public final void c0(dsb dsbVar, boolean z, boolean z2) {
        if (dsbVar == null) {
            return;
        }
        if (z2) {
            pm.h3(new kc4(this, dsbVar, z, (byte) 1));
        } else {
            d0(dsbVar, z);
        }
    }

    public final void d(dsb dsbVar) {
        g(dsbVar);
    }

    public final void d0(dsb dsbVar, boolean z) {
        String t = t(null, dsbVar);
        StringBuilder t2 = vd4.t(t);
        t2.append(z ? "p" : "");
        if (this.H.remove(t2.toString()) != null) {
            getNotificationCenter().k(jq7.j1, t);
        }
    }

    public final void e(dsb dsbVar, cy9 cy9Var, k6g k6gVar, TLRPC.FileLocation fileLocation, String str, String str2) {
        boolean z;
        if (fileLocation == null && dsbVar == null && k6gVar == null && cy9Var == null && TextUtils.isEmpty(str2)) {
            return;
        }
        nc4 nc4Var = null;
        if (fileLocation != null) {
            str2 = t(str, fileLocation);
        } else if (dsbVar != null) {
            str2 = t(null, dsbVar);
        } else if (cy9Var != null) {
            str2 = t(null, cy9Var);
        } else if (k6gVar != null) {
            str2 = t(null, k6gVar);
        }
        rc4 rc4Var = (rc4) this.x.remove(str2);
        byte b = 1;
        if (rc4Var != null) {
            nc4Var = rc4Var.a;
            z = true;
        } else {
            z = false;
        }
        if (nc4Var != null) {
            N.a(nc4Var);
        }
        N.b(new jc4(this, str2, b));
        if (!z || dsbVar == null) {
            return;
        }
        pm.h3(new mc4(this, b));
    }

    public final void e0(dsb dsbVar, boolean z, boolean z2) {
        if (dsbVar == null) {
            return;
        }
        if (z2) {
            pm.h3(new kc4(this, dsbVar, z, (byte) 0));
        } else {
            g0(dsbVar, z);
        }
    }

    public final void f(qnc qncVar) {
        e(null, null, null, qncVar.location, null, null);
    }

    public final void f0(dsb dsbVar, boolean z) {
        if (dsbVar != null) {
            String t = t(null, dsbVar);
            StringBuilder t2 = vd4.t(t);
            t2.append(z ? "" : "p");
            String sb = t2.toString();
            HashMap hashMap = this.H;
            if (hashMap.containsKey(sb)) {
                StringBuilder t3 = vd4.t(t);
                t3.append(z ? "p" : "");
                hashMap.put(t3.toString(), Boolean.TRUE);
                getNotificationCenter().k(jq7.j1, t);
            }
        }
    }

    public final void g(dsb dsbVar) {
        e(dsbVar, null, null, null, null, null);
    }

    public final void g0(dsb dsbVar, boolean z) {
        String t = t(null, dsbVar);
        StringBuilder t2 = vd4.t(t);
        t2.append(z ? "p" : "");
        this.H.put(t2.toString(), Boolean.TRUE);
        getNotificationCenter().k(jq7.j1, t);
    }

    public final void h(ArrayList arrayList) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            e(null, null, null, null, null, (String) arrayList.get(i));
        }
    }

    public final void h0(String str, TLObject tLObject) {
        boolean z = tLObject instanceof dsb;
        fd4 fd4Var = this.d;
        if (z) {
            dsb dsbVar = (dsb) tLObject;
            int i = dsbVar.key == null ? n57.e5(dsbVar) ? 1 : n57.Y4(dsbVar) ? 2 : 3 : 4;
            long j = dsbVar.id;
            int i2 = dsbVar.dc_id;
            fd4Var.getClass();
            fd4Var.i(new cd4(fd4Var, j, i2, i, str, 1));
            return;
        }
        if (tLObject instanceof qnc) {
            qnc qncVar = (qnc) tLObject;
            if ((qncVar instanceof znc) || (qncVar instanceof tnc)) {
                return;
            }
            TLRPC.FileLocation fileLocation = qncVar.location;
            if (fileLocation != null && fileLocation.key == null && ((fileLocation.volume_id != -2147483648L || fileLocation.local_id >= 0) && qncVar.size >= 0)) {
                r9 = 0;
            }
            long j2 = fileLocation.volume_id;
            int i3 = fileLocation.dc_id + (fileLocation.local_id << 16);
            fd4Var.getClass();
            fd4Var.i(new cd4(fd4Var, j2, i3, r9, str, 1));
        }
    }

    public final void i(int i, dsb dsbVar, cy9 cy9Var, k6g k6gVar, TLRPC.FileLocation fileLocation, String str) {
        if (fileLocation == null && dsbVar == null && k6gVar == null && cy9Var == null) {
            return;
        }
        N.b(new oc4((Object) this, (Object) (fileLocation != null ? t(str, fileLocation) : dsbVar != null ? t(null, dsbVar) : cy9Var != null ? t(null, cy9Var) : k6gVar != null ? t(null, k6gVar) : null), i, (byte) 0));
    }

    public final void i0(final xjf xjfVar, final String str) {
        final yw3 yw3Var = new yw3(this, r0, (byte) 21);
        fq7[] fq7VarArr = {new fq7() { // from class: hc4
            @Override // fq7
            public final void didReceivedNotification(int i, int i2, Object[] objArr) {
                int i3 = jq7.W1;
                String str2 = str;
                xjf xjfVar2 = xjfVar;
                yw3 yw3Var2 = yw3Var;
                if (i == i3) {
                    if (objArr[0] == str2) {
                        xjfVar2.a((qzb) objArr[1]);
                        yw3Var2.run();
                        return;
                    }
                    return;
                }
                if (i == jq7.X1 && objArr[0] == str2) {
                    xjfVar2.a(null);
                    yw3Var2.run();
                }
            }
        }};
        getNotificationCenter().a(fq7VarArr[0], jq7.W1);
        getNotificationCenter().a(fq7VarArr[0], jq7.X1);
        k0(false, 67108864, str, false);
    }

    public final void j() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(getDownloadController().L);
        for (int i = 0; i < arrayList2.size(); i++) {
            ((n57) arrayList2.get(i)).L(true);
            if (((n57) arrayList2.get(i)).z0) {
                arrayList.add((n57) arrayList2.get(i));
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        pm.h3(new yw3(this, arrayList, (byte) 23));
    }

    public final void j0(final String str, final boolean z, final boolean z2, final long j, final int i, final boolean z3) {
        if (str == null) {
            return;
        }
        N.b(new Runnable() { // from class: pc4
            @Override // java.lang.Runnable
            public final void run() {
                long j2;
                sc4 sc4Var = sc4.this;
                HashMap hashMap = sc4Var.y;
                ConcurrentHashMap concurrentHashMap = sc4Var.h;
                ConcurrentHashMap concurrentHashMap2 = sc4Var.n;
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
                le4 le4Var = new le4(sc4Var.currentAccount, i, j2, str3, z4);
                pe peVar = sc4Var.I;
                if (peVar != null && j3 != 0) {
                    peVar.R(le4Var, str3, 0L, j3, z4);
                    le4Var = le4Var;
                    str3 = str3;
                    z4 = z4;
                }
                if (z4) {
                    concurrentHashMap2.put(str3, le4Var);
                } else {
                    concurrentHashMap.put(str3, le4Var);
                }
                if (z3) {
                    le4Var.E = true;
                }
                boolean z5 = z2;
                le4Var.o = new s24(sc4Var, z4, str3, z5);
                if (z5) {
                    int i2 = sc4Var.s;
                    if (i2 >= 1) {
                        sc4Var.f.add(le4Var);
                        return;
                    } else {
                        sc4Var.s = i2 + 1;
                        le4Var.c();
                        return;
                    }
                }
                int i3 = sc4Var.r;
                if (i3 >= 1) {
                    sc4Var.e.add(le4Var);
                } else {
                    sc4Var.r = i3 + 1;
                    le4Var.c();
                }
            }
        });
    }

    public final void k0(boolean z, int i, String str, boolean z2) {
        j0(str, z, z2, 0L, i, false);
    }

    public final int l(String str) {
        dc4 dc4Var;
        int i = 0;
        if (str != null && (dc4Var = (dc4) this.w.get(str)) != null && dc4Var.l) {
            dc4Var.l = false;
            i = 1;
            if (!dc4Var.m && dc4Var.a0 >= 10485760) {
                dc4Var.m = true;
                return 2;
            }
        }
        return i;
    }

    public final void m(ArrayList arrayList) {
        fd4 fd4Var = this.d;
        fd4Var.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        CountDownLatch countDownLatch = new CountDownLatch(1);
        long currentTimeMillis = System.currentTimeMillis();
        long[] jArr = new long[1];
        po1 po1Var = new po1(fd4Var, arrayList2, jArr, countDownLatch, (byte) 15);
        fd4Var.d();
        kp3 kp3Var = fd4Var.a;
        Handler handler = kp3Var.a;
        if (handler != null) {
            handler.postAtFrontOfQueue(po1Var);
        } else {
            synchronized (kp3Var.b) {
                ArrayList arrayList3 = kp3Var.c;
                if (arrayList3 != null) {
                    arrayList3.add(new jp3(1, 0L, po1Var));
                } else {
                    kp3Var.a.postAtFrontOfQueue(po1Var);
                }
            }
        }
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            xc4.g(e, true);
        }
        StringBuilder sb = new StringBuilder("checkMediaExistance size=");
        sb.append(arrayList.size());
        sb.append(" time=");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(" thread_time=");
        qm8.r(jArr[0], sb);
        boolean z = i21.a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            xc4.g(new Exception("warning, not allowed in main thread"), true);
        }
    }

    public final int n(String str) {
        le4 le4Var;
        int i = 0;
        if (str != null && (le4Var = (le4) this.h.get(str)) != null && le4Var.T) {
            le4Var.T = false;
            i = 1;
            if (!le4Var.U && Math.max(le4Var.t, le4Var.G) >= 10485760) {
                le4Var.U = true;
                return 2;
            }
        }
        return i;
    }

    public final void p(String str, boolean z, long j, long j2, Float f) {
        N.b(new gc4(this, z, str, j, j2, f));
    }

    public final float v(String str, float f) {
        dc4 dc4Var;
        if (!TextUtils.isEmpty(str) && (dc4Var = (dc4) this.w.get(str)) != null) {
            ArrayList arrayList = dc4Var.N;
            if (dc4Var.a0 != 0 && arrayList != null) {
                return (dc4Var.h((int) (r5 * f), r5, arrayList) / dc4Var.a0) + f;
            }
        }
        return 0.0f;
    }
}
