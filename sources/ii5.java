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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ii5 extends eo6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final p63 J;
    public final v63 K;
    public final q41 L;
    public final boolean M;
    public final boolean N;
    public final c0f O;
    public final gb3 P;
    public final List Q;
    public final xr3 R;
    public final gn5 S;
    public final r18 T;
    public final boolean U;
    public final boolean V;
    public q41 W;
    public ij5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public da9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public ii5(gb3 gb3Var, p63 p63Var, v63 v63Var, wo4 wo4Var, boolean z, p63 p63Var2, v63 v63Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, c0f c0fVar, xr3 xr3Var, q41 q41Var, gn5 gn5Var, r18 r18Var, boolean z6, boolean z7, yi8 yi8Var, String str) {
        super(p63Var, v63Var, wo4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = v63Var2;
        this.J = p63Var2;
        this.Z = v63Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = c0fVar;
        this.N = z4;
        this.P = gb3Var;
        this.Q = list;
        this.R = xr3Var;
        this.L = q41Var;
        this.S = gn5Var;
        this.T = r18Var;
        this.f0 = z6;
        this.H = z7;
        sn4 sn4Var = xp5.b;
        this.c0 = da9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (k1h.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // xb6
    public final void a() {
        q41 q41Var;
        this.X.getClass();
        if (this.W == null && (q41Var = this.L) != null) {
            e84 a = ((e84) q41Var.b).a();
            if ((a instanceof jdf) || (a instanceof yr4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        v63 v63Var = this.K;
        p63 p63Var = this.J;
        if (this.Z) {
            p63Var.getClass();
            v63Var.getClass();
            e(p63Var, v63Var, this.V);
            this.Y = 0;
            this.Z = false;
        }
        if (this.a0) {
            return;
        }
        if (!this.N) {
            e(this.r, this.b, this.U);
        }
        this.b0 = !this.a0;
    }

    @Override // xb6
    public final void b() {
        this.a0 = true;
    }

    public final void e(p63 p63Var, v63 v63Var, boolean z) {
        v63 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = v63Var;
        } else {
            b = v63Var.b(i);
            z2 = false;
        }
        try {
            ab3 i2 = i(p63Var, b);
            if (z2) {
                i2.h(this.Y, false);
            }
            while (!this.a0 && ((e84) this.W.b).b(i2, q41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = v63Var.f;
                            if (j != -1 && i2.d >= v63Var.e + j) {
                                throw u18.a(null, e);
                            }
                            throw e;
                        }
                        ((e84) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (i2.d - v63Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            gsh.a(p63Var);
            throw th;
        }
        gsh.a(p63Var);
    }

    public final int g(int i) {
        d7i.q(!this.f0);
        da9 da9Var = this.c0;
        if (i >= da9Var.d) {
            return 0;
        }
        return ((Integer) da9Var.get(i)).intValue();
    }

    public final boolean h() {
        return this.e0 != -9223372036854775807L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:105|(2:107|(2:109|(2:111|(2:113|(7:115|(3:117|(1:119)(1:147)|120)(7:148|(1:150)(1:164)|151|152|(4:154|(1:156)|157|(1:159))(1:163)|(1:161)|162)|121|122|123|124|(2:139|140)(3:126|(2:136|137)|135))(5:165|(1:167)(1:173)|168|(1:170)|171))(1:174))(1:175))(1:176))(1:177)|172|121|122|123|124|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0331, code lost:
    
        r6 = 0;
        r8.f = 0;
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x032c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x032d, code lost:
    
        r8.f = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0330, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x009a, code lost:
    
        if (((ep8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0337 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r30v1 */
    /* JADX WARN: Type inference failed for: r30v2 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v4, types: [e84] */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [e84, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ab3 i(p63 p63Var, v63 v63Var) {
        int i;
        ab3 ab3Var;
        long j;
        long j2;
        long j3;
        long j4;
        q41 q41Var;
        q41 q41Var2;
        int i2;
        int i3;
        wo4 wo4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        e84 h4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        Object r8gVar;
        e84 mi7Var;
        rg7 rg7Var;
        long j5 = this.h;
        c0f c0fVar = this.O;
        long open = p63Var.open(v63Var);
        try {
            c0fVar.h(j5, this.M);
            ab3 ab3Var2 = new ab3(p63Var, v63Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                r18 r18Var = this.T;
                ab3Var2.f = 0;
                try {
                    r18Var.K(10);
                    ab3Var2.j(r18Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    ab3Var = null;
                    j = -9223372036854775807L;
                }
                if (r18Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    ab3Var = null;
                    j = -9223372036854775807L;
                } else {
                    r18Var.O(3);
                    int z2 = r18Var.z();
                    int i10 = z2 + 10;
                    ab3Var = null;
                    byte[] bArr = r18Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        r18Var.K(i10);
                        System.arraycopy(bArr, 0, r18Var.a, 0, 10);
                    }
                    ab3Var2.j(r18Var.a, 10, z2, false);
                    tg7 c = this.S.c(z2, r18Var.a);
                    if (c != null) {
                        rg7[] rg7VarArr = c.a;
                        int length = rg7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                rg7Var = null;
                                break;
                            }
                            rg7 rg7Var2 = rg7VarArr[i11];
                            if (ep8.class.isAssignableFrom(rg7Var2.getClass())) {
                                rg7Var = (rg7) ep8.class.cast(rg7Var2);
                            }
                            rg7Var = null;
                            if (rg7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        ep8 ep8Var = (ep8) rg7Var;
                        if (ep8Var != null) {
                            System.arraycopy(ep8Var.c, 0, r18Var.a, 0, 8);
                            r18Var.N(0);
                            r18Var.M(8);
                            j2 = r18Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                ab3Var2.f = 0;
                q41 q41Var3 = this.L;
                if (q41Var3 != null) {
                    c0f c0fVar2 = (c0f) q41Var3.d;
                    e84 e84Var = (e84) q41Var3.b;
                    e84 a = e84Var.a();
                    d7i.q(!((a instanceof jdf) || (a instanceof yr4)));
                    d7i.s(e84Var.a() == e84Var, "Can't recreate wrapped extractors. Outer type: %s", e84Var.getClass());
                    if (e84Var instanceof r8g) {
                        mi7Var = new r8g(((wo4) q41Var3.c).d, c0fVar2, (cri) q41Var3.e, q41Var3.a);
                    } else if (e84Var instanceof ob) {
                        mi7Var = new ob(0);
                    } else if (e84Var instanceof h4) {
                        mi7Var = new h4();
                    } else if (e84Var instanceof j4) {
                        mi7Var = new j4();
                    } else {
                        if (!(e84Var instanceof mi7)) {
                            fce.b("Unexpected extractor type for recreation: ".concat(e84Var.getClass().getSimpleName()));
                            return ab3Var;
                        }
                        mi7Var = new mi7(0);
                    }
                    q41Var2 = new q41(mi7Var, (wo4) q41Var3.c, c0fVar2, (cri) q41Var3.e, q41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = v63Var.a;
                    Map responseHeaders = p63Var.getResponseHeaders();
                    gb3 gb3Var = this.P;
                    gb3Var.getClass();
                    wo4 wo4Var2 = this.d;
                    int a2 = ywh.a(wo4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = ywh.a((list == null || list.isEmpty()) ? ab3Var : (String) list.get(0));
                    int b = ywh.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    gb3.d(a2, arrayList2);
                    gb3.d(a3, arrayList2);
                    gb3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        gb3.d(gb3.d[i12], arrayList2);
                        i12++;
                    }
                    ab3Var2.f = 0;
                    int i14 = 0;
                    ab3 ab3Var3 = ab3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            ab3Var3.getClass();
                            q41Var = new q41(ab3Var3, wo4Var2, c0fVar, (cri) gb3Var.c, gb3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            wo4Var = wo4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new h4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            wo4Var = wo4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new j4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            wo4Var = wo4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            kcb kcbVar = kcb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue != 11) {
                                    if (intValue != 13) {
                                        i2 = a3;
                                        i3 = intValue;
                                        wo4Var = wo4Var2;
                                        i4 = a2;
                                        arrayList = arrayList2;
                                        i5 = i14;
                                        r8gVar = ab3Var;
                                    } else {
                                        i3 = intValue;
                                        wo4Var = wo4Var2;
                                        i4 = a2;
                                        arrayList = arrayList2;
                                        r8gVar = new r8g(wo4Var2.d, c0fVar, (cri) gb3Var.c, gb3Var.a);
                                        i2 = a3;
                                        i5 = i14;
                                    }
                                    j4 = 0;
                                    r5 = r8gVar;
                                } else {
                                    int i15 = a3;
                                    kcb kcbVar2 = (cri) gb3Var.c;
                                    boolean z3 = gb3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        vo4 vo4Var = new vo4();
                                        vo4Var.s = ch7.n("application/cea-608");
                                        list2 = Collections.singletonList(new wo4(vo4Var));
                                        i8 = 16;
                                    }
                                    String str = wo4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (ch7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (ch7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        kcbVar = kcbVar2;
                                    }
                                    arrayList = arrayList2;
                                    wo4Var = wo4Var2;
                                    i4 = a2;
                                    c0f c0fVar3 = c0fVar;
                                    i2 = i15;
                                    i5 = i14;
                                    j4 = 0;
                                    i3 = intValue;
                                    c0fVar = c0fVar3;
                                    r5 = new jdf(2, r30 ^ 1, kcbVar, c0fVar3, new pe(i8, list2, (byte) 7));
                                }
                                r5.getClass();
                                z = r5.c(ab3Var2);
                                int i16 = 0;
                                ab3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    q41Var = new q41(r5, wo4Var, c0fVar, (cri) gb3Var.c, gb3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                wo4Var2 = wo4Var;
                                if (ab3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    ab3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                wo4Var = wo4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                kcb kcbVar3 = (cri) gb3Var.c;
                                boolean z5 = gb3Var.a;
                                byte b2 = gb3Var.b;
                                if (z5) {
                                    kcbVar = kcbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | yr4.g(b2);
                                if (list3 == null) {
                                    sn4 sn4Var = xp5.b;
                                    list3 = da9.e;
                                }
                                i3 = intValue;
                                h4Var = new yr4(kcbVar, g, c0fVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            wo4Var = wo4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new mi7(0, 0L);
                        }
                        r5 = h4Var;
                        r5.getClass();
                        z = r5.c(ab3Var2);
                        int i162 = 0;
                        ab3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    q41Var2 = q41Var;
                }
                q41 q41Var4 = q41Var2;
                this.W = q41Var4;
                e84 a4 = ((e84) q41Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof h4) || (a4 instanceof j4) || (a4 instanceof mi7)) {
                    ij5 ij5Var = this.X;
                    long b3 = j2 != j ? c0fVar.b(j2) : j3;
                    if (ij5Var.q0 != b3) {
                        ij5Var.q0 = b3;
                        hj5[] hj5VarArr = ij5Var.P;
                        int length2 = hj5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            hj5 hj5Var = hj5VarArr[i18];
                            if (hj5Var.I != b3) {
                                hj5Var.I = b3;
                                hj5Var.C = true;
                            }
                        }
                    }
                } else {
                    ij5 ij5Var2 = this.X;
                    if (ij5Var2.q0 != j4) {
                        ij5Var2.q0 = j4;
                        hj5[] hj5VarArr2 = ij5Var2.P;
                        int length3 = hj5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            hj5 hj5Var2 = hj5VarArr2[i19];
                            if (hj5Var2.I != j4) {
                                hj5Var2.I = j4;
                                hj5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((e84) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            ij5 ij5Var3 = this.X;
            xr3 xr3Var = ij5Var3.r0;
            xr3 xr3Var2 = this.R;
            if (!Objects.equals(xr3Var, xr3Var2)) {
                ij5Var3.r0 = xr3Var2;
                int i20 = i;
                while (true) {
                    hj5[] hj5VarArr3 = ij5Var3.P;
                    if (i20 >= hj5VarArr3.length) {
                        break;
                    }
                    if (ij5Var3.i0[i20]) {
                        hj5 hj5Var3 = hj5VarArr3[i20];
                        hj5Var3.L = xr3Var2;
                        hj5Var3.C = true;
                    }
                    i20++;
                }
            }
            return ab3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
