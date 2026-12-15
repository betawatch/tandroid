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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class cn5 extends vs6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final ca3 G;
    public final ia3 H;
    public final z41 I;
    public final boolean J;
    public final boolean K;
    public final u2c L;
    public final ee3 M;
    public final List N;
    public final eu3 O;
    public final ds5 P;
    public final p68 Q;
    public final boolean R;
    public final boolean S;
    public z41 T;
    public co5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public fi9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public cn5(ee3 ee3Var, ca3 ca3Var, ia3 ia3Var, fs4 fs4Var, boolean z, ca3 ca3Var2, ia3 ia3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, u2c u2cVar, eu3 eu3Var, z41 z41Var, ds5 ds5Var, p68 p68Var, boolean z6, boolean z7, zo8 zo8Var, String str) {
        super(ca3Var, ia3Var, fs4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = ia3Var2;
        this.G = ca3Var2;
        this.W = ia3Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = u2cVar;
        this.K = z4;
        this.M = ee3Var;
        this.N = list;
        this.O = eu3Var;
        this.I = z41Var;
        this.P = ds5Var;
        this.Q = p68Var;
        this.c0 = z6;
        this.E = z7;
        uu5 uu5Var = wu5.b;
        this.Z = fi9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (f2e.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // eh6
    public final void a() {
        z41 z41Var;
        this.U.getClass();
        if (this.T == null && (z41Var = this.I) != null) {
            za4 a = ((za4) z41Var.b).a();
            if ((a instanceof kgc) || (a instanceof dv4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        ia3 ia3Var = this.H;
        ca3 ca3Var = this.G;
        if (this.W) {
            ca3Var.getClass();
            ia3Var.getClass();
            e(ca3Var, ia3Var, this.S);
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

    @Override // eh6
    public final void c() {
        this.X = true;
    }

    public final void e(ca3 ca3Var, ia3 ia3Var, boolean z) {
        ia3 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = ia3Var;
        } else {
            b = ia3Var.b(i);
            z2 = false;
        }
        try {
            yd3 i2 = i(ca3Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            while (!this.X && ((za4) this.T.b).b(i2, z41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = ia3Var.f;
                            if (j != -1 && i2.d >= ia3Var.e + j) {
                                throw s68.a(null, e);
                            }
                            throw e;
                        }
                        ((za4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - ia3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            gse.a(ca3Var);
            throw th;
        }
        gse.a(ca3Var);
    }

    public final int g(int i) {
        a7f.p(!this.c0);
        fi9 fi9Var = this.Z;
        if (i >= fi9Var.d) {
            return 0;
        }
        return ((Integer) fi9Var.get(i)).intValue();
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
    
        if (((sv8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [za4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, za4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yd3 i(ca3 ca3Var, ia3 ia3Var) {
        int i;
        yd3 yd3Var;
        long j;
        long j2;
        long j3;
        long j4;
        z41 z41Var;
        z41 z41Var2;
        int i2;
        int i3;
        fs4 fs4Var;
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
        za4 ao7Var;
        fm7 fm7Var;
        long j5 = this.h;
        u2c u2cVar = this.L;
        long open = ca3Var.open(ia3Var);
        try {
            u2cVar.h(j5, this.J);
            yd3 yd3Var2 = new yd3(ca3Var, ia3Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                p68 p68Var = this.Q;
                yd3Var2.f = 0;
                try {
                    p68Var.K(10);
                    yd3Var2.f(p68Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    yd3Var = null;
                    j = -9223372036854775807L;
                }
                if (p68Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    yd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    p68Var.O(3);
                    int z2 = p68Var.z();
                    int i10 = z2 + 10;
                    yd3Var = null;
                    byte[] bArr = p68Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        p68Var.K(i10);
                        System.arraycopy(bArr, 0, p68Var.a, 0, 10);
                    }
                    yd3Var2.f(p68Var.a, 10, z2, false);
                    hm7 c = this.P.c(z2, p68Var.a);
                    if (c != null) {
                        fm7[] fm7VarArr = c.a;
                        int length = fm7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                fm7Var = null;
                                break;
                            }
                            fm7 fm7Var2 = fm7VarArr[i11];
                            if (sv8.class.isAssignableFrom(fm7Var2.getClass())) {
                                fm7Var = (fm7) sv8.class.cast(fm7Var2);
                            }
                            fm7Var = null;
                            if (fm7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        sv8 sv8Var = (sv8) fm7Var;
                        if (sv8Var != null) {
                            System.arraycopy(sv8Var.c, 0, p68Var.a, 0, 8);
                            p68Var.N(0);
                            p68Var.M(8);
                            j2 = p68Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                yd3Var2.f = 0;
                z41 z41Var3 = this.I;
                if (z41Var3 != null) {
                    u2c u2cVar2 = (u2c) z41Var3.d;
                    za4 za4Var = (za4) z41Var3.b;
                    za4 a = za4Var.a();
                    a7f.p(!((a instanceof kgc) || (a instanceof dv4)));
                    boolean z3 = za4Var.a() == za4Var;
                    Class<?> cls = za4Var.getClass();
                    if (!z3) {
                        irb.b(gaf.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return yd3Var;
                    }
                    if (za4Var instanceof lad) {
                        ao7Var = new lad(((fs4) z41Var3.c).d, u2cVar2, (ktf) z41Var3.e, z41Var3.a);
                    } else if (za4Var instanceof ob) {
                        ao7Var = new ob(0);
                    } else if (za4Var instanceof f4) {
                        ao7Var = new f4();
                    } else if (za4Var instanceof h4) {
                        ao7Var = new h4();
                    } else {
                        if (!(za4Var instanceof ao7)) {
                            irb.b("Unexpected extractor type for recreation: ".concat(za4Var.getClass().getSimpleName()));
                            return yd3Var;
                        }
                        ao7Var = new ao7(0);
                    }
                    z41Var2 = new z41(ao7Var, (fs4) z41Var3.c, u2cVar2, (ktf) z41Var3.e, z41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = ia3Var.a;
                    Map responseHeaders = ca3Var.getResponseHeaders();
                    ee3 ee3Var = this.M;
                    ee3Var.getClass();
                    fs4 fs4Var2 = this.d;
                    int a2 = cwe.a(fs4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = cwe.a((list == null || list.isEmpty()) ? yd3Var : (String) list.get(0));
                    int b = cwe.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    ee3.d(a2, arrayList2);
                    ee3.d(a3, arrayList2);
                    ee3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        ee3.d(ee3.d[i12], arrayList2);
                        i12++;
                    }
                    yd3Var2.f = 0;
                    int i14 = 0;
                    yd3 yd3Var3 = yd3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            yd3Var3.getClass();
                            z41Var = new z41(yd3Var3, fs4Var2, u2cVar, (ktf) ee3Var.c, ee3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            fs4Var = fs4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            fs4Var = fs4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            fs4Var = fs4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            kob kobVar = kob.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    kob kobVar2 = (ktf) ee3Var.c;
                                    boolean z4 = ee3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        es4 es4Var = new es4();
                                        es4Var.s = qm7.n("application/cea-608");
                                        list2 = Collections.singletonList(new fs4(es4Var));
                                        i8 = 16;
                                    }
                                    String str = fs4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (qm7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (qm7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        kobVar = kobVar2;
                                    }
                                    arrayList = arrayList2;
                                    fs4Var = fs4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    u2c u2cVar3 = u2cVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    u2cVar = u2cVar3;
                                    r5 = new kgc(2, r30 ^ 1, kobVar, u2cVar3, new qd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    fs4Var = fs4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = yd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    fs4Var = fs4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new lad(fs4Var2.d, u2cVar, (ktf) ee3Var.c, ee3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(yd3Var2);
                                int i16 = 0;
                                yd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    z41Var = new z41(r5, fs4Var, u2cVar, (ktf) ee3Var.c, ee3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                fs4Var2 = fs4Var;
                                if (yd3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    yd3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                fs4Var = fs4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                kob kobVar3 = (ktf) ee3Var.c;
                                boolean z6 = ee3Var.a;
                                byte b2 = ee3Var.b;
                                if (z6) {
                                    kobVar = kobVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | dv4.g(b2);
                                if (list3 == null) {
                                    uu5 uu5Var = wu5.b;
                                    list3 = fi9.e;
                                }
                                i3 = intValue;
                                f4Var = new dv4(kobVar, g, u2cVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            fs4Var = fs4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ao7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(yd3Var2);
                        int i162 = 0;
                        yd3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    z41Var2 = z41Var;
                }
                z41 z41Var4 = z41Var2;
                this.T = z41Var4;
                za4 a4 = ((za4) z41Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof ao7)) {
                    co5 co5Var = this.U;
                    long b3 = j2 != j ? u2cVar.b(j2) : j3;
                    if (co5Var.n0 != b3) {
                        co5Var.n0 = b3;
                        bo5[] bo5VarArr = co5Var.M;
                        int length2 = bo5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            bo5 bo5Var = bo5VarArr[i18];
                            if (bo5Var.I != b3) {
                                bo5Var.I = b3;
                                bo5Var.C = true;
                            }
                        }
                    }
                } else {
                    co5 co5Var2 = this.U;
                    if (co5Var2.n0 != j4) {
                        co5Var2.n0 = j4;
                        bo5[] bo5VarArr2 = co5Var2.M;
                        int length3 = bo5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            bo5 bo5Var2 = bo5VarArr2[i19];
                            if (bo5Var2.I != j4) {
                                bo5Var2.I = j4;
                                bo5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((za4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            co5 co5Var3 = this.U;
            eu3 eu3Var = co5Var3.o0;
            eu3 eu3Var2 = this.O;
            if (!Objects.equals(eu3Var, eu3Var2)) {
                co5Var3.o0 = eu3Var2;
                int i20 = i;
                while (true) {
                    bo5[] bo5VarArr3 = co5Var3.M;
                    if (i20 >= bo5VarArr3.length) {
                        break;
                    }
                    if (co5Var3.f0[i20]) {
                        bo5 bo5Var3 = bo5VarArr3[i20];
                        bo5Var3.L = eu3Var2;
                        bo5Var3.C = true;
                    }
                    i20++;
                }
            }
            return yd3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
