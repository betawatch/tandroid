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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class pk5 extends dq6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final g93 G;
    public final m93 H;
    public final o41 I;
    public final boolean J;
    public final boolean K;
    public final ryb L;
    public final hd3 M;
    public final List N;
    public final it3 O;
    public final pp5 P;
    public final c38 Q;
    public final boolean R;
    public final boolean S;
    public o41 T;
    public pl5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public se9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public pk5(hd3 hd3Var, g93 g93Var, m93 m93Var, cr4 cr4Var, boolean z, g93 g93Var2, m93 m93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, ryb rybVar, it3 it3Var, o41 o41Var, pp5 pp5Var, c38 c38Var, boolean z6, boolean z7, nl8 nl8Var, String str) {
        super(g93Var, m93Var, cr4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = m93Var2;
        this.G = g93Var2;
        this.W = m93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = rybVar;
        this.K = z4;
        this.M = hd3Var;
        this.N = list;
        this.O = it3Var;
        this.I = o41Var;
        this.P = pp5Var;
        this.Q = c38Var;
        this.c0 = z6;
        this.E = z7;
        gs5 gs5Var = is5.b;
        this.Z = se9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (gyd.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // ne6
    public final void a() {
        o41 o41Var;
        this.U.getClass();
        if (this.T == null && (o41Var = this.I) != null) {
            ea4 a = ((ea4) o41Var.b).a();
            if ((a instanceof gcc) || (a instanceof yt4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        m93 m93Var = this.H;
        g93 g93Var = this.G;
        if (this.W) {
            g93Var.getClass();
            m93Var.getClass();
            d(g93Var, m93Var, this.S);
            this.V = 0;
            this.W = false;
        }
        if (this.X) {
            return;
        }
        if (!this.K) {
            d(this.r, this.b, this.R);
        }
        this.Y = !this.X;
    }

    public final void d(g93 g93Var, m93 m93Var, boolean z) {
        m93 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = m93Var;
        } else {
            b = m93Var.b(i);
            z2 = false;
        }
        try {
            bd3 i2 = i(g93Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            while (!this.X && ((ea4) this.T.b).b(i2, o41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = m93Var.f;
                            if (j != -1 && i2.d >= m93Var.e + j) {
                                throw f38.a(null, e);
                            }
                            throw e;
                        }
                        ((ea4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - m93Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            boe.a(g93Var);
            throw th;
        }
        boe.a(g93Var);
    }

    @Override // ne6
    public final void e() {
        this.X = true;
    }

    public final int g(int i) {
        v2f.p(!this.c0);
        se9 se9Var = this.Z;
        if (i >= se9Var.d) {
            return 0;
        }
        return ((Integer) se9Var.get(i)).intValue();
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
    
        if (((es8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [ea4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [ea4, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bd3 i(g93 g93Var, m93 m93Var) {
        int i;
        bd3 bd3Var;
        long j;
        long j2;
        long j3;
        long j4;
        o41 o41Var;
        o41 o41Var2;
        int i2;
        int i3;
        cr4 cr4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        ea4 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        ea4 sl7Var;
        xj7 xj7Var;
        long j5 = this.h;
        ryb rybVar = this.L;
        long open = g93Var.open(m93Var);
        try {
            rybVar.h(j5, this.J);
            bd3 bd3Var2 = new bd3(g93Var, m93Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                c38 c38Var = this.Q;
                bd3Var2.f = 0;
                try {
                    c38Var.K(10);
                    bd3Var2.d(c38Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    bd3Var = null;
                    j = -9223372036854775807L;
                }
                if (c38Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    bd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    c38Var.O(3);
                    int z2 = c38Var.z();
                    int i10 = z2 + 10;
                    bd3Var = null;
                    byte[] bArr = c38Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        c38Var.K(i10);
                        System.arraycopy(bArr, 0, c38Var.a, 0, 10);
                    }
                    bd3Var2.d(c38Var.a, 10, z2, false);
                    zj7 c = this.P.c(z2, c38Var.a);
                    if (c != null) {
                        xj7[] xj7VarArr = c.a;
                        int length = xj7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                xj7Var = null;
                                break;
                            }
                            xj7 xj7Var2 = xj7VarArr[i11];
                            if (es8.class.isAssignableFrom(xj7Var2.getClass())) {
                                xj7Var = (xj7) es8.class.cast(xj7Var2);
                            }
                            xj7Var = null;
                            if (xj7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        es8 es8Var = (es8) xj7Var;
                        if (es8Var != null) {
                            System.arraycopy(es8Var.c, 0, c38Var.a, 0, 8);
                            c38Var.N(0);
                            c38Var.M(8);
                            j2 = c38Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                bd3Var2.f = 0;
                o41 o41Var3 = this.I;
                if (o41Var3 != null) {
                    ryb rybVar2 = (ryb) o41Var3.d;
                    ea4 ea4Var = (ea4) o41Var3.b;
                    ea4 a = ea4Var.a();
                    v2f.p(!((a instanceof gcc) || (a instanceof yt4)));
                    boolean z3 = ea4Var.a() == ea4Var;
                    Class<?> cls = ea4Var.getClass();
                    if (!z3) {
                        jnb.g(a6f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return bd3Var;
                    }
                    if (ea4Var instanceof i6d) {
                        sl7Var = new i6d(((cr4) o41Var3.c).d, rybVar2, (lpf) o41Var3.e, o41Var3.a);
                    } else if (ea4Var instanceof lb) {
                        sl7Var = new lb(0);
                    } else if (ea4Var instanceof f4) {
                        sl7Var = new f4();
                    } else if (ea4Var instanceof h4) {
                        sl7Var = new h4();
                    } else {
                        if (!(ea4Var instanceof sl7)) {
                            jnb.g("Unexpected extractor type for recreation: ".concat(ea4Var.getClass().getSimpleName()));
                            return bd3Var;
                        }
                        sl7Var = new sl7(0);
                    }
                    o41Var2 = new o41(sl7Var, (cr4) o41Var3.c, rybVar2, (lpf) o41Var3.e, o41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = m93Var.a;
                    Map responseHeaders = g93Var.getResponseHeaders();
                    hd3 hd3Var = this.M;
                    hd3Var.getClass();
                    cr4 cr4Var2 = this.d;
                    int a2 = bse.a(cr4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = bse.a((list == null || list.isEmpty()) ? bd3Var : (String) list.get(0));
                    int b = bse.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    hd3.d(a2, arrayList2);
                    hd3.d(a3, arrayList2);
                    hd3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        hd3.d(hd3.d[i12], arrayList2);
                        i12++;
                    }
                    bd3Var2.f = 0;
                    int i14 = 0;
                    bd3 bd3Var3 = bd3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            bd3Var3.getClass();
                            o41Var = new o41(bd3Var3, cr4Var2, rybVar, (lpf) hd3Var.c, hd3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cr4Var = cr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cr4Var = cr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cr4Var = cr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new lb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            lkb lkbVar = lkb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    lkb lkbVar2 = (lpf) hd3Var.c;
                                    boolean z4 = hd3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        br4 br4Var = new br4();
                                        br4Var.s = ik7.n("application/cea-608");
                                        list2 = Collections.singletonList(new cr4(br4Var));
                                        i8 = 16;
                                    }
                                    String str = cr4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (ik7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (ik7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        lkbVar = lkbVar2;
                                    }
                                    arrayList = arrayList2;
                                    cr4Var = cr4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    ryb rybVar3 = rybVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    rybVar = rybVar3;
                                    r5 = new gcc(2, r30 ^ 1, lkbVar, rybVar3, new ld(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    cr4Var = cr4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = bd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    cr4Var = cr4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new i6d(cr4Var2.d, rybVar, (lpf) hd3Var.c, hd3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(bd3Var2);
                                int i16 = 0;
                                bd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    o41Var = new o41(r5, cr4Var, rybVar, (lpf) hd3Var.c, hd3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                cr4Var2 = cr4Var;
                                if (bd3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    bd3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                cr4Var = cr4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                lkb lkbVar3 = (lpf) hd3Var.c;
                                boolean z6 = hd3Var.a;
                                byte b2 = hd3Var.b;
                                if (z6) {
                                    lkbVar = lkbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | yt4.g(b2);
                                if (list3 == null) {
                                    gs5 gs5Var = is5.b;
                                    list3 = se9.e;
                                }
                                i3 = intValue;
                                f4Var = new yt4(lkbVar, g, rybVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            cr4Var = cr4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new sl7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(bd3Var2);
                        int i162 = 0;
                        bd3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    o41Var2 = o41Var;
                }
                o41 o41Var4 = o41Var2;
                this.T = o41Var4;
                ea4 a4 = ((ea4) o41Var4.b).a();
                if ((a4 instanceof lb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof sl7)) {
                    pl5 pl5Var = this.U;
                    long b3 = j2 != j ? rybVar.b(j2) : j3;
                    if (pl5Var.n0 != b3) {
                        pl5Var.n0 = b3;
                        ol5[] ol5VarArr = pl5Var.M;
                        int length2 = ol5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ol5 ol5Var = ol5VarArr[i18];
                            if (ol5Var.I != b3) {
                                ol5Var.I = b3;
                                ol5Var.C = true;
                            }
                        }
                    }
                } else {
                    pl5 pl5Var2 = this.U;
                    if (pl5Var2.n0 != j4) {
                        pl5Var2.n0 = j4;
                        ol5[] ol5VarArr2 = pl5Var2.M;
                        int length3 = ol5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ol5 ol5Var2 = ol5VarArr2[i19];
                            if (ol5Var2.I != j4) {
                                ol5Var2.I = j4;
                                ol5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((ea4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            pl5 pl5Var3 = this.U;
            it3 it3Var = pl5Var3.o0;
            it3 it3Var2 = this.O;
            if (!Objects.equals(it3Var, it3Var2)) {
                pl5Var3.o0 = it3Var2;
                int i20 = i;
                while (true) {
                    ol5[] ol5VarArr3 = pl5Var3.M;
                    if (i20 >= ol5VarArr3.length) {
                        break;
                    }
                    if (pl5Var3.f0[i20]) {
                        ol5 ol5Var3 = ol5VarArr3[i20];
                        ol5Var3.L = it3Var2;
                        ol5Var3.C = true;
                    }
                    i20++;
                }
            }
            return bd3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
