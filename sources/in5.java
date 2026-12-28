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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class in5 extends at6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final h93 J;
    public final n93 K;
    public final h51 L;
    public final boolean M;
    public final boolean N;
    public final aoe O;
    public final zd3 P;
    public final List Q;
    public final wu3 R;
    public final js5 S;
    public final z68 T;
    public final boolean U;
    public final boolean V;
    public h51 W;
    public io5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public oh9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public in5(zd3 zd3Var, h93 h93Var, n93 n93Var, dt4 dt4Var, boolean z, h93 h93Var2, n93 n93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, aoe aoeVar, wu3 wu3Var, h51 h51Var, js5 js5Var, z68 z68Var, boolean z6, boolean z7, uo8 uo8Var, String str) {
        super(h93Var, n93Var, dt4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = n93Var2;
        this.J = h93Var2;
        this.Z = n93Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = aoeVar;
        this.N = z4;
        this.P = zd3Var;
        this.Q = list;
        this.R = wu3Var;
        this.L = h51Var;
        this.S = js5Var;
        this.T = z68Var;
        this.f0 = z6;
        this.H = z7;
        xr4 xr4Var = dv5.b;
        this.c0 = oh9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (iqg.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // jh6
    public final void a() {
        h51 h51Var;
        this.X.getClass();
        if (this.W == null && (h51Var = this.L) != null) {
            wb4 a = ((wb4) h51Var.b).a();
            if ((a instanceof m1f) || (a instanceof hw4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        n93 n93Var = this.K;
        h93 h93Var = this.J;
        if (this.Z) {
            h93Var.getClass();
            n93Var.getClass();
            d(h93Var, n93Var, this.V);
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

    public final void d(h93 h93Var, n93 n93Var, boolean z) {
        n93 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = n93Var;
        } else {
            b = n93Var.b(i);
            z2 = false;
        }
        try {
            sd3 i2 = i(h93Var, b);
            if (z2) {
                i2.h(this.Y, false);
            }
            while (!this.a0 && ((wb4) this.W.b).b(i2, h51.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = n93Var.f;
                            if (j != -1 && i2.d >= n93Var.e + j) {
                                throw c78.a(null, e);
                            }
                            throw e;
                        }
                        ((wb4) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (i2.d - n93Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            ggh.a(h93Var);
            throw th;
        }
        ggh.a(h93Var);
    }

    @Override // jh6
    public final void e() {
        this.a0 = true;
    }

    public final int g(int i) {
        evh.q(!this.f0);
        oh9 oh9Var = this.c0;
        if (i >= oh9Var.d) {
            return 0;
        }
        return ((Integer) oh9Var.get(i)).intValue();
    }

    public final boolean h() {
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
    
        if (((mv8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [wb4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, wb4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final sd3 i(h93 h93Var, n93 n93Var) {
        int i;
        sd3 sd3Var;
        long j;
        long j2;
        long j3;
        long j4;
        h51 h51Var;
        h51 h51Var2;
        int i2;
        int i3;
        dt4 dt4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        wb4 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        wb4 co7Var;
        hm7 hm7Var;
        long j5 = this.h;
        aoe aoeVar = this.O;
        long open = h93Var.open(n93Var);
        try {
            aoeVar.h(j5, this.M);
            sd3 sd3Var2 = new sd3(h93Var, n93Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                z68 z68Var = this.T;
                sd3Var2.f = 0;
                try {
                    z68Var.K(10);
                    sd3Var2.i(z68Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    sd3Var = null;
                    j = -9223372036854775807L;
                }
                if (z68Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    sd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    z68Var.O(3);
                    int z2 = z68Var.z();
                    int i10 = z2 + 10;
                    sd3Var = null;
                    byte[] bArr = z68Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        z68Var.K(i10);
                        System.arraycopy(bArr, 0, z68Var.a, 0, 10);
                    }
                    sd3Var2.i(z68Var.a, 10, z2, false);
                    jm7 c = this.S.c(z2, z68Var.a);
                    if (c != null) {
                        hm7[] hm7VarArr = c.a;
                        int length = hm7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                hm7Var = null;
                                break;
                            }
                            hm7 hm7Var2 = hm7VarArr[i11];
                            if (mv8.class.isAssignableFrom(hm7Var2.getClass())) {
                                hm7Var = (hm7) mv8.class.cast(hm7Var2);
                            }
                            hm7Var = null;
                            if (hm7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        mv8 mv8Var = (mv8) hm7Var;
                        if (mv8Var != null) {
                            System.arraycopy(mv8Var.c, 0, z68Var.a, 0, 8);
                            z68Var.N(0);
                            z68Var.M(8);
                            j2 = z68Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                sd3Var2.f = 0;
                h51 h51Var3 = this.L;
                if (h51Var3 != null) {
                    aoe aoeVar2 = (aoe) h51Var3.d;
                    wb4 wb4Var = (wb4) h51Var3.b;
                    wb4 a = wb4Var.a();
                    evh.q(!((a instanceof m1f) || (a instanceof hw4)));
                    evh.s(wb4Var.a() == wb4Var, "Can't recreate wrapped extractors. Outer type: %s", wb4Var.getClass());
                    if (wb4Var instanceof lxf) {
                        co7Var = new lxf(((dt4) h51Var3.c).d, aoeVar2, (egi) h51Var3.e, h51Var3.a);
                    } else if (wb4Var instanceof mb) {
                        co7Var = new mb(0);
                    } else if (wb4Var instanceof f4) {
                        co7Var = new f4();
                    } else if (wb4Var instanceof h4) {
                        co7Var = new h4();
                    } else {
                        if (!(wb4Var instanceof co7)) {
                            vce.b("Unexpected extractor type for recreation: ".concat(wb4Var.getClass().getSimpleName()));
                            return sd3Var;
                        }
                        co7Var = new co7(0);
                    }
                    h51Var2 = new h51(co7Var, (dt4) h51Var3.c, aoeVar2, (egi) h51Var3.e, h51Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = n93Var.a;
                    Map responseHeaders = h93Var.getResponseHeaders();
                    zd3 zd3Var = this.P;
                    zd3Var.getClass();
                    dt4 dt4Var2 = this.d;
                    int a2 = xkh.a(dt4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = xkh.a((list == null || list.isEmpty()) ? sd3Var : (String) list.get(0));
                    int b = xkh.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    zd3.d(a2, arrayList2);
                    zd3.d(a3, arrayList2);
                    zd3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        zd3.d(zd3.d[i12], arrayList2);
                        i12++;
                    }
                    sd3Var2.f = 0;
                    int i14 = 0;
                    sd3 sd3Var3 = sd3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            sd3Var3.getClass();
                            h51Var = new h51(sd3Var3, dt4Var2, aoeVar, (egi) zd3Var.c, zd3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            dt4Var = dt4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            dt4Var = dt4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            dt4Var = dt4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new mb(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            vmb vmbVar = vmb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    vmb vmbVar2 = (egi) zd3Var.c;
                                    boolean z3 = zd3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        ct4 ct4Var = new ct4();
                                        ct4Var.s = sm7.n("application/cea-608");
                                        list2 = Collections.singletonList(new dt4(ct4Var));
                                        i8 = 16;
                                    }
                                    String str = dt4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (sm7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (sm7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        vmbVar = vmbVar2;
                                    }
                                    arrayList = arrayList2;
                                    dt4Var = dt4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    aoe aoeVar3 = aoeVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    aoeVar = aoeVar3;
                                    r5 = new m1f(2, r30 ^ 1, vmbVar, aoeVar3, new ne(i8, list2, (byte) 5));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    dt4Var = dt4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = sd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    dt4Var = dt4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new lxf(dt4Var2.d, aoeVar, (egi) zd3Var.c, zd3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(sd3Var2);
                                int i16 = 0;
                                sd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    h51Var = new h51(r5, dt4Var, aoeVar, (egi) zd3Var.c, zd3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                dt4Var2 = dt4Var;
                                if (sd3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    sd3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                dt4Var = dt4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                vmb vmbVar3 = (egi) zd3Var.c;
                                boolean z5 = zd3Var.a;
                                byte b2 = zd3Var.b;
                                if (z5) {
                                    vmbVar = vmbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | hw4.g(b2);
                                if (list3 == null) {
                                    xr4 xr4Var = dv5.b;
                                    list3 = oh9.e;
                                }
                                i3 = intValue;
                                f4Var = new hw4(vmbVar, g, aoeVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            dt4Var = dt4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new co7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(sd3Var2);
                        int i162 = 0;
                        sd3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    h51Var2 = h51Var;
                }
                h51 h51Var4 = h51Var2;
                this.W = h51Var4;
                wb4 a4 = ((wb4) h51Var4.b).a();
                if ((a4 instanceof mb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof co7)) {
                    io5 io5Var = this.X;
                    long b3 = j2 != j ? aoeVar.b(j2) : j3;
                    if (io5Var.q0 != b3) {
                        io5Var.q0 = b3;
                        ho5[] ho5VarArr = io5Var.P;
                        int length2 = ho5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ho5 ho5Var = ho5VarArr[i18];
                            if (ho5Var.I != b3) {
                                ho5Var.I = b3;
                                ho5Var.C = true;
                            }
                        }
                    }
                } else {
                    io5 io5Var2 = this.X;
                    if (io5Var2.q0 != j4) {
                        io5Var2.q0 = j4;
                        ho5[] ho5VarArr2 = io5Var2.P;
                        int length3 = ho5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ho5 ho5Var2 = ho5VarArr2[i19];
                            if (ho5Var2.I != j4) {
                                ho5Var2.I = j4;
                                ho5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((wb4) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            io5 io5Var3 = this.X;
            wu3 wu3Var = io5Var3.r0;
            wu3 wu3Var2 = this.R;
            if (!Objects.equals(wu3Var, wu3Var2)) {
                io5Var3.r0 = wu3Var2;
                int i20 = i;
                while (true) {
                    ho5[] ho5VarArr3 = io5Var3.P;
                    if (i20 >= ho5VarArr3.length) {
                        break;
                    }
                    if (io5Var3.i0[i20]) {
                        ho5 ho5Var3 = ho5VarArr3[i20];
                        ho5Var3.L = wu3Var2;
                        ho5Var3.C = true;
                    }
                    i20++;
                }
            }
            return sd3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
