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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class gt5 extends g07 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final mc3 J;
    public final sc3 K;
    public final q61 L;
    public final boolean M;
    public final boolean N;
    public final udc O;
    public final dh3 P;
    public final List Q;
    public final dy3 R;
    public final hy5 S;
    public final ye8 T;
    public final boolean U;
    public final boolean V;
    public q61 W;
    public gu5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public zq9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public gt5(dh3 dh3Var, mc3 mc3Var, sc3 sc3Var, ix4 ix4Var, boolean z, mc3 mc3Var2, sc3 sc3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, udc udcVar, dy3 dy3Var, q61 q61Var, hy5 hy5Var, ye8 ye8Var, boolean z6, boolean z7, jx8 jx8Var, String str) {
        super(mc3Var, sc3Var, ix4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = sc3Var2;
        this.J = mc3Var2;
        this.Z = sc3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = udcVar;
        this.N = z4;
        this.P = dh3Var;
        this.Q = list;
        this.R = dy3Var;
        this.L = q61Var;
        this.S = hy5Var;
        this.T = ye8Var;
        this.f0 = z6;
        this.H = z7;
        bw4 bw4Var = b16.b;
        this.c0 = zq9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (mge.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // wn6
    public final void a() {
        q61 q61Var;
        this.X.getClass();
        if (this.W == null && (q61Var = this.L) != null) {
            tf4 a = ((tf4) q61Var.b).a();
            if ((a instanceof prc) || (a instanceof n05)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        sc3 sc3Var = this.K;
        mc3 mc3Var = this.J;
        if (this.Z) {
            mc3Var.getClass();
            sc3Var.getClass();
            d(mc3Var, sc3Var, this.V);
            this.Y = 0;
            this.Z = false;
        }
        if (this.a0) {
            return;
        }
        if (!this.N) {
            d(this.r, this.b, this.U);
        }
        this.b0 = !this.a0;
    }

    public final void d(mc3 mc3Var, sc3 sc3Var, boolean z) {
        sc3 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = sc3Var;
        } else {
            b = sc3Var.b(i);
            z2 = false;
        }
        try {
            xg3 h = h(mc3Var, b);
            if (z2) {
                h.i(this.Y, false);
            }
            while (!this.a0 && ((tf4) this.W.b).b(h, q61.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = sc3Var.f;
                            if (j != -1 && h.d >= sc3Var.e + j) {
                                throw bf8.a(null, e);
                            }
                            throw e;
                        }
                        ((tf4) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (h.d - sc3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            b6f.a(mc3Var);
            throw th;
        }
        b6f.a(mc3Var);
    }

    public final int f(int i) {
        alf.q(!this.f0);
        zq9 zq9Var = this.c0;
        if (i >= zq9Var.d) {
            return 0;
        }
        return ((Integer) zq9Var.get(i)).intValue();
    }

    public final boolean g() {
        return this.e0 != -9223372036854775807L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:105|(2:107|(2:109|(2:111|(2:113|(7:115|(2:117|(1:119)(1:146))(7:147|(1:149)(1:163)|150|151|(4:153|(1:155)|156|(1:158))(1:162)|(1:160)|161)|120|121|122|123|(2:138|139)(3:125|(2:135|136)|134))(5:164|(1:166)(1:172)|167|(1:169)|170))(1:173))(1:174))(1:175))(1:176)|171|120|121|122|123|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0334, code lost:
    
        r6 = 0;
        r8.f = 0;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x032f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0330, code lost:
    
        r8.f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0333, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x009a, code lost:
    
        if (((e49) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:125:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x033a A[SYNTHETIC] */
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
    /* JADX WARN: Type inference failed for: r5v4, types: [tf4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, tf4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xg3 h(mc3 mc3Var, sc3 sc3Var) {
        int i;
        xg3 xg3Var;
        long j;
        long j2;
        long j3;
        long j4;
        q61 q61Var;
        q61 q61Var2;
        int i2;
        int i3;
        ix4 ix4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        tf4 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        tf4 jv7Var;
        ot7 ot7Var;
        long j5 = this.h;
        udc udcVar = this.O;
        long open = mc3Var.open(sc3Var);
        try {
            udcVar.h(j5, this.M);
            xg3 xg3Var2 = new xg3(mc3Var, sc3Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                ye8 ye8Var = this.T;
                xg3Var2.f = 0;
                try {
                    ye8Var.K(10);
                    xg3Var2.h(ye8Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    xg3Var = null;
                    j = -9223372036854775807L;
                }
                if (ye8Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    xg3Var = null;
                    j = -9223372036854775807L;
                } else {
                    ye8Var.O(3);
                    int z2 = ye8Var.z();
                    int i10 = z2 + 10;
                    xg3Var = null;
                    byte[] bArr = ye8Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        ye8Var.K(i10);
                        System.arraycopy(bArr, 0, ye8Var.a, 0, 10);
                    }
                    xg3Var2.h(ye8Var.a, 10, z2, false);
                    qt7 c = this.S.c(z2, ye8Var.a);
                    if (c != null) {
                        ot7[] ot7VarArr = c.a;
                        int length = ot7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                ot7Var = null;
                                break;
                            }
                            ot7 ot7Var2 = ot7VarArr[i11];
                            if (e49.class.isAssignableFrom(ot7Var2.getClass())) {
                                ot7Var = (ot7) e49.class.cast(ot7Var2);
                            }
                            ot7Var = null;
                            if (ot7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        e49 e49Var = (e49) ot7Var;
                        if (e49Var != null) {
                            System.arraycopy(e49Var.c, 0, ye8Var.a, 0, 8);
                            ye8Var.N(0);
                            ye8Var.M(8);
                            j2 = ye8Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                xg3Var2.f = 0;
                q61 q61Var3 = this.L;
                if (q61Var3 != null) {
                    udc udcVar2 = (udc) q61Var3.d;
                    tf4 tf4Var = (tf4) q61Var3.b;
                    tf4 a = tf4Var.a();
                    alf.q(!((a instanceof prc) || (a instanceof n05)));
                    alf.s(tf4Var.a() == tf4Var, "Can't recreate wrapped extractors. Outer type: %s", tf4Var.getClass());
                    if (tf4Var instanceof und) {
                        jv7Var = new und(((ix4) q61Var3.c).d, udcVar2, (wuf) q61Var3.e, q61Var3.a);
                    } else if (tf4Var instanceof ob) {
                        jv7Var = new ob(0);
                    } else if (tf4Var instanceof f4) {
                        jv7Var = new f4();
                    } else if (tf4Var instanceof h4) {
                        jv7Var = new h4();
                    } else {
                        if (!(tf4Var instanceof jv7)) {
                            w5c.h("Unexpected extractor type for recreation: ".concat(tf4Var.getClass().getSimpleName()));
                            return xg3Var;
                        }
                        jv7Var = new jv7(0);
                    }
                    q61Var2 = new q61(jv7Var, (ix4) q61Var3.c, udcVar2, (wuf) q61Var3.e, q61Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = sc3Var.a;
                    Map responseHeaders = mc3Var.getResponseHeaders();
                    dh3 dh3Var = this.P;
                    dh3Var.getClass();
                    ix4 ix4Var2 = this.d;
                    int a2 = qaf.a(ix4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = qaf.a((list == null || list.isEmpty()) ? xg3Var : (String) list.get(0));
                    int b = qaf.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    dh3.d(a2, arrayList2);
                    dh3.d(a3, arrayList2);
                    dh3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        dh3.d(dh3.d[i12], arrayList2);
                        i12++;
                    }
                    xg3Var2.f = 0;
                    int i14 = 0;
                    xg3 xg3Var3 = xg3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            xg3Var3.getClass();
                            q61Var = new q61(xg3Var3, ix4Var2, udcVar, (wuf) dh3Var.c, dh3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ix4Var = ix4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ix4Var = ix4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ix4Var = ix4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            yyb yybVar = yyb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    yyb yybVar2 = (wuf) dh3Var.c;
                                    boolean z3 = dh3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        hx4 hx4Var = new hx4();
                                        hx4Var.s = zt7.n("application/cea-608");
                                        list2 = Collections.singletonList(new ix4(hx4Var));
                                        i8 = 16;
                                    }
                                    String str = ix4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (zt7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (zt7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        yybVar = yybVar2;
                                    }
                                    arrayList = arrayList2;
                                    ix4Var = ix4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    udc udcVar3 = udcVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    udcVar = udcVar3;
                                    r5 = new prc(2, r30 ^ 1, yybVar, udcVar3, new re(i8, list2, (byte) 5));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    ix4Var = ix4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = xg3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    ix4Var = ix4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new und(ix4Var2.d, udcVar, (wuf) dh3Var.c, dh3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(xg3Var2);
                                int i16 = 0;
                                xg3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    q61Var = new q61(r5, ix4Var, udcVar, (wuf) dh3Var.c, dh3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                ix4Var2 = ix4Var;
                                if (xg3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    xg3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                ix4Var = ix4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                yyb yybVar3 = (wuf) dh3Var.c;
                                boolean z5 = dh3Var.a;
                                byte b2 = dh3Var.b;
                                if (z5) {
                                    yybVar = yybVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | n05.g(b2);
                                if (list3 == null) {
                                    bw4 bw4Var = b16.b;
                                    list3 = zq9.e;
                                }
                                i3 = intValue;
                                f4Var = new n05(yybVar, g, udcVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ix4Var = ix4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new jv7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(xg3Var2);
                        int i162 = 0;
                        xg3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    q61Var2 = q61Var;
                }
                q61 q61Var4 = q61Var2;
                this.W = q61Var4;
                tf4 a4 = ((tf4) q61Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof jv7)) {
                    gu5 gu5Var = this.X;
                    long b3 = j2 != j ? udcVar.b(j2) : j3;
                    if (gu5Var.q0 != b3) {
                        gu5Var.q0 = b3;
                        fu5[] fu5VarArr = gu5Var.P;
                        int length2 = fu5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            fu5 fu5Var = fu5VarArr[i18];
                            if (fu5Var.I != b3) {
                                fu5Var.I = b3;
                                fu5Var.C = true;
                            }
                        }
                    }
                } else {
                    gu5 gu5Var2 = this.X;
                    if (gu5Var2.q0 != j4) {
                        gu5Var2.q0 = j4;
                        fu5[] fu5VarArr2 = gu5Var2.P;
                        int length3 = fu5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            fu5 fu5Var2 = fu5VarArr2[i19];
                            if (fu5Var2.I != j4) {
                                fu5Var2.I = j4;
                                fu5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((tf4) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            gu5 gu5Var3 = this.X;
            dy3 dy3Var = gu5Var3.r0;
            dy3 dy3Var2 = this.R;
            if (!Objects.equals(dy3Var, dy3Var2)) {
                gu5Var3.r0 = dy3Var2;
                int i20 = i;
                while (true) {
                    fu5[] fu5VarArr3 = gu5Var3.P;
                    if (i20 >= fu5VarArr3.length) {
                        break;
                    }
                    if (gu5Var3.i0[i20]) {
                        fu5 fu5Var3 = fu5VarArr3[i20];
                        fu5Var3.L = dy3Var2;
                        fu5Var3.C = true;
                    }
                    i20++;
                }
            }
            return xg3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }

    @Override // wn6
    public final void i() {
        this.a0 = true;
    }
}
