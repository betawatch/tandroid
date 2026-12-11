// default package

import android.net.Uri;
import android.text.TextUtils;
import j$.util.Objects;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class hm5 extends as6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final o93 G;
    public final u93 H;
    public final z41 I;
    public final boolean J;
    public final boolean K;
    public final d1c L;
    public final qd3 M;
    public final List N;
    public final qt3 O;
    public final ir5 P;
    public final o58 Q;
    public final boolean R;
    public final boolean S;
    public z41 T;
    public hn5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public dh9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public hm5(qd3 qd3Var, o93 o93Var, u93 u93Var, sr4 sr4Var, boolean z, o93 o93Var2, u93 u93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, d1c d1cVar, qt3 qt3Var, z41 z41Var, ir5 ir5Var, o58 o58Var, boolean z6, boolean z7, zn8 zn8Var, String str) {
        super(o93Var, u93Var, sr4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = u93Var2;
        this.G = o93Var2;
        this.W = u93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = d1cVar;
        this.K = z4;
        this.M = qd3Var;
        this.N = list;
        this.O = qt3Var;
        this.I = z41Var;
        this.P = ir5Var;
        this.Q = o58Var;
        this.c0 = z6;
        this.E = z7;
        zt5 zt5Var = bu5.b;
        this.Z = dh9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (m0e.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // ig6
    public final void a() {
        z41 z41Var;
        this.U.getClass();
        if (this.T == null && (z41Var = this.I) != null) {
            la4 a = ((la4) z41Var.b).a();
            if ((a instanceof rec) || (a instanceof pu4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        u93 u93Var = this.H;
        o93 o93Var = this.G;
        if (this.W) {
            o93Var.getClass();
            u93Var.getClass();
            e(o93Var, u93Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (this.X) {
            return;
        }
        if (!this.K) {
            e(this.r, this.b, this.R);
        }
        this.Y = !this.X;
    }

    @Override // ig6
    public final void c() {
        this.X = true;
    }

    public final void e(o93 o93Var, u93 u93Var, boolean z) {
        u93 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = u93Var;
        } else {
            b = u93Var.b(i);
            z2 = false;
        }
        try {
            kd3 i2 = i(o93Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            while (!this.X && ((la4) this.T.b).b(i2, z41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = u93Var.f;
                            if (j != -1 && i2.d >= u93Var.e + j) {
                                throw r58.a(null, e);
                            }
                            throw e;
                        }
                        ((la4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - u93Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            hqe.a(o93Var);
            throw th;
        }
        hqe.a(o93Var);
    }

    public final int g(int i) {
        g5f.p(!this.c0);
        dh9 dh9Var = this.Z;
        if (i >= dh9Var.d) {
            return 0;
        }
        return ((Integer) dh9Var.get(i)).intValue();
    }

    public final boolean h() {
        return this.b0 != -9223372036854775807L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:109|(2:111|(2:113|(2:115|(2:117|(7:119|(2:121|(1:123)(1:150))(7:151|(1:153)(1:167)|154|155|(4:157|(1:159)|160|(1:162))(1:166)|(1:164)|165)|124|125|126|127|(2:142|143)(3:129|(2:139|140)|138))(5:168|(1:170)(1:176)|171|(1:173)|174))(1:177))(1:178))(1:179))(1:180)|175|124|125|126|127|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x033f, code lost:
    
        r6 = 0;
        r8.f = 0;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x033a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x033b, code lost:
    
        r8.f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x033e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x009a, code lost:
    
        if (((su8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0345 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v4, types: [la4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, la4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kd3 i(o93 o93Var, u93 u93Var) {
        int i;
        kd3 kd3Var;
        long j;
        long j2;
        long j3;
        long j4;
        z41 z41Var;
        z41 z41Var2;
        int i2;
        int i3;
        sr4 sr4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        Object f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        la4 dn7Var;
        il7 il7Var;
        long j5 = this.h;
        d1c d1cVar = this.L;
        long open = o93Var.open(u93Var);
        try {
            d1cVar.h(j5, this.J);
            kd3 kd3Var2 = new kd3(o93Var, u93Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                o58 o58Var = this.Q;
                kd3Var2.f = 0;
                try {
                    o58Var.K(10);
                    kd3Var2.d(o58Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    kd3Var = null;
                    j = -9223372036854775807L;
                }
                if (o58Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    kd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    o58Var.O(3);
                    int z2 = o58Var.z();
                    int i10 = z2 + 10;
                    kd3Var = null;
                    byte[] bArr = o58Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        o58Var.K(i10);
                        System.arraycopy(bArr, 0, o58Var.a, 0, 10);
                    }
                    kd3Var2.d(o58Var.a, 10, z2, false);
                    kl7 c = this.P.c(z2, o58Var.a);
                    if (c != null) {
                        il7[] il7VarArr = c.a;
                        int length = il7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                il7Var = null;
                                break;
                            }
                            il7 il7Var2 = il7VarArr[i11];
                            if (su8.class.isAssignableFrom(il7Var2.getClass())) {
                                il7Var = (il7) su8.class.cast(il7Var2);
                            }
                            il7Var = null;
                            if (il7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        su8 su8Var = (su8) il7Var;
                        if (su8Var != null) {
                            System.arraycopy(su8Var.c, 0, o58Var.a, 0, 8);
                            o58Var.N(0);
                            o58Var.M(8);
                            j2 = o58Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                kd3Var2.f = 0;
                z41 z41Var3 = this.I;
                if (z41Var3 != null) {
                    d1c d1cVar2 = (d1c) z41Var3.d;
                    la4 la4Var = (la4) z41Var3.b;
                    la4 a = la4Var.a();
                    g5f.p(!((a instanceof rec) || (a instanceof pu4)));
                    boolean z3 = la4Var.a() == la4Var;
                    Class<?> cls = la4Var.getClass();
                    if (!z3) {
                        xpb.d(k8f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return kd3Var;
                    }
                    if (la4Var instanceof q8d) {
                        dn7Var = new q8d(((sr4) z41Var3.c).d, d1cVar2, (rrf) z41Var3.e, z41Var3.a);
                    } else if (la4Var instanceof nb) {
                        dn7Var = new nb(0);
                    } else if (la4Var instanceof f4) {
                        dn7Var = new f4();
                    } else if (la4Var instanceof h4) {
                        dn7Var = new h4();
                    } else {
                        if (!(la4Var instanceof dn7)) {
                            xpb.d("Unexpected extractor type for recreation: ".concat(la4Var.getClass().getSimpleName()));
                            return kd3Var;
                        }
                        dn7Var = new dn7(0);
                    }
                    z41Var2 = new z41(dn7Var, (sr4) z41Var3.c, d1cVar2, (rrf) z41Var3.e, z41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = u93Var.a;
                    Map responseHeaders = o93Var.getResponseHeaders();
                    qd3 qd3Var = this.M;
                    qd3Var.getClass();
                    sr4 sr4Var2 = this.d;
                    int a2 = hue.a(sr4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = hue.a((list == null || list.isEmpty()) ? kd3Var : (String) list.get(0));
                    int b = hue.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    qd3.d(a2, arrayList2);
                    qd3.d(a3, arrayList2);
                    qd3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        qd3.d(qd3.d[i12], arrayList2);
                        i12++;
                    }
                    kd3Var2.f = 0;
                    int i14 = 0;
                    kd3 kd3Var3 = kd3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            kd3Var3.getClass();
                            z41Var = new z41(kd3Var3, sr4Var2, d1cVar, (rrf) qd3Var.c, qd3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            sr4Var = sr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            sr4Var = sr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            sr4Var = sr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new nb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            zmb zmbVar = zmb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    zmb zmbVar2 = (rrf) qd3Var.c;
                                    boolean z4 = qd3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        rr4 rr4Var = new rr4();
                                        rr4Var.s = tl7.n("application/cea-608");
                                        list2 = Collections.singletonList(new sr4(rr4Var));
                                        i8 = 16;
                                    }
                                    String str = sr4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (tl7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (tl7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        zmbVar = zmbVar2;
                                    }
                                    arrayList = arrayList2;
                                    sr4Var = sr4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    d1c d1cVar3 = d1cVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    d1cVar = d1cVar3;
                                    r5 = new rec(2, r30 ^ 1, zmbVar, d1cVar3, new pd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    sr4Var = sr4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = kd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    sr4Var = sr4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new q8d(sr4Var2.d, d1cVar, (rrf) qd3Var.c, qd3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(kd3Var2);
                                int i16 = 0;
                                kd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    z41Var = new z41(r5, sr4Var, d1cVar, (rrf) qd3Var.c, qd3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                sr4Var2 = sr4Var;
                                if (kd3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    kd3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                sr4Var = sr4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                zmb zmbVar3 = (rrf) qd3Var.c;
                                boolean z6 = qd3Var.a;
                                byte b2 = qd3Var.b;
                                if (z6) {
                                    zmbVar = zmbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | pu4.g(b2);
                                if (list3 == null) {
                                    zt5 zt5Var = bu5.b;
                                    list3 = dh9.e;
                                }
                                i3 = intValue;
                                f4Var = new pu4(zmbVar, g, d1cVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            sr4Var = sr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new dn7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(kd3Var2);
                        int i162 = 0;
                        kd3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    z41Var2 = z41Var;
                }
                z41 z41Var4 = z41Var2;
                this.T = z41Var4;
                la4 a4 = ((la4) z41Var4.b).a();
                if ((a4 instanceof nb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof dn7)) {
                    hn5 hn5Var = this.U;
                    long b3 = j2 != j ? d1cVar.b(j2) : j3;
                    if (hn5Var.n0 != b3) {
                        hn5Var.n0 = b3;
                        gn5[] gn5VarArr = hn5Var.M;
                        int length2 = gn5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            gn5 gn5Var = gn5VarArr[i18];
                            if (gn5Var.I != b3) {
                                gn5Var.I = b3;
                                gn5Var.C = true;
                            }
                        }
                    }
                } else {
                    hn5 hn5Var2 = this.U;
                    if (hn5Var2.n0 != j4) {
                        hn5Var2.n0 = j4;
                        gn5[] gn5VarArr2 = hn5Var2.M;
                        int length3 = gn5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            gn5 gn5Var2 = gn5VarArr2[i19];
                            if (gn5Var2.I != j4) {
                                gn5Var2.I = j4;
                                gn5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((la4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            hn5 hn5Var3 = this.U;
            qt3 qt3Var = hn5Var3.o0;
            qt3 qt3Var2 = this.O;
            if (!Objects.equals(qt3Var, qt3Var2)) {
                hn5Var3.o0 = qt3Var2;
                int i20 = i;
                while (true) {
                    gn5[] gn5VarArr3 = hn5Var3.M;
                    if (i20 >= gn5VarArr3.length) {
                        break;
                    }
                    if (hn5Var3.f0[i20]) {
                        gn5 gn5Var3 = gn5VarArr3[i20];
                        gn5Var3.L = qt3Var2;
                        gn5Var3.C = true;
                    }
                    i20++;
                }
            }
            return kd3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
