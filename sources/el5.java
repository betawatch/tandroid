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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class el5 extends wq6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final l93 G;
    public final r93 H;
    public final u41 I;
    public final boolean J;
    public final boolean K;
    public final o0c L;
    public final nd3 M;
    public final List N;
    public final ot3 O;
    public final fq5 P;
    public final r48 Q;
    public final boolean R;
    public final boolean S;
    public u41 T;
    public em5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public ig9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public el5(nd3 nd3Var, l93 l93Var, r93 r93Var, or4 or4Var, boolean z, l93 l93Var2, r93 r93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, o0c o0cVar, ot3 ot3Var, u41 u41Var, fq5 fq5Var, r48 r48Var, boolean z6, boolean z7, cn8 cn8Var, String str) {
        super(l93Var, r93Var, or4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = r93Var2;
        this.G = l93Var2;
        this.W = r93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = o0cVar;
        this.K = z4;
        this.M = nd3Var;
        this.N = list;
        this.O = ot3Var;
        this.I = u41Var;
        this.P = fq5Var;
        this.Q = r48Var;
        this.c0 = z6;
        this.E = z7;
        ws5 ws5Var = ys5.b;
        this.Z = ig9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (a0e.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // ef6
    public final void a() {
        u41 u41Var;
        this.U.getClass();
        if (this.T == null && (u41Var = this.I) != null) {
            ia4 a = ((ia4) u41Var.b).a();
            if ((a instanceof cec) || (a instanceof mu4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        r93 r93Var = this.H;
        l93 l93Var = this.G;
        if (this.W) {
            l93Var.getClass();
            r93Var.getClass();
            e(l93Var, r93Var, this.S);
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

    @Override // ef6
    public final void c() {
        this.X = true;
    }

    public final void e(l93 l93Var, r93 r93Var, boolean z) {
        r93 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = r93Var;
        } else {
            b = r93Var.b(i);
            z2 = false;
        }
        try {
            hd3 i2 = i(l93Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            while (!this.X && ((ia4) this.T.b).b(i2, u41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = r93Var.f;
                            if (j != -1 && i2.d >= r93Var.e + j) {
                                throw u48.a(null, e);
                            }
                            throw e;
                        }
                        ((ia4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - r93Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            wpe.a(l93Var);
            throw th;
        }
        wpe.a(l93Var);
    }

    public final int g(int i) {
        u4f.p(!this.c0);
        ig9 ig9Var = this.Z;
        if (i >= ig9Var.d) {
            return 0;
        }
        return ((Integer) ig9Var.get(i)).intValue();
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
    
        if (((vt8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [ia4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [ia4, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hd3 i(l93 l93Var, r93 r93Var) {
        int i;
        hd3 hd3Var;
        long j;
        long j2;
        long j3;
        long j4;
        u41 u41Var;
        u41 u41Var2;
        int i2;
        int i3;
        or4 or4Var;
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
        ia4 km7Var;
        pk7 pk7Var;
        long j5 = this.h;
        o0c o0cVar = this.L;
        long open = l93Var.open(r93Var);
        try {
            o0cVar.h(j5, this.J);
            hd3 hd3Var2 = new hd3(l93Var, r93Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                r48 r48Var = this.Q;
                hd3Var2.f = 0;
                try {
                    r48Var.K(10);
                    hd3Var2.d(r48Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    hd3Var = null;
                    j = -9223372036854775807L;
                }
                if (r48Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    hd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    r48Var.O(3);
                    int z2 = r48Var.z();
                    int i10 = z2 + 10;
                    hd3Var = null;
                    byte[] bArr = r48Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        r48Var.K(i10);
                        System.arraycopy(bArr, 0, r48Var.a, 0, 10);
                    }
                    hd3Var2.d(r48Var.a, 10, z2, false);
                    rk7 c = this.P.c(z2, r48Var.a);
                    if (c != null) {
                        pk7[] pk7VarArr = c.a;
                        int length = pk7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                pk7Var = null;
                                break;
                            }
                            pk7 pk7Var2 = pk7VarArr[i11];
                            if (vt8.class.isAssignableFrom(pk7Var2.getClass())) {
                                pk7Var = (pk7) vt8.class.cast(pk7Var2);
                            }
                            pk7Var = null;
                            if (pk7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        vt8 vt8Var = (vt8) pk7Var;
                        if (vt8Var != null) {
                            System.arraycopy(vt8Var.c, 0, r48Var.a, 0, 8);
                            r48Var.N(0);
                            r48Var.M(8);
                            j2 = r48Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                hd3Var2.f = 0;
                u41 u41Var3 = this.I;
                if (u41Var3 != null) {
                    o0c o0cVar2 = (o0c) u41Var3.d;
                    ia4 ia4Var = (ia4) u41Var3.b;
                    ia4 a = ia4Var.a();
                    u4f.p(!((a instanceof cec) || (a instanceof mu4)));
                    boolean z3 = ia4Var.a() == ia4Var;
                    Class<?> cls = ia4Var.getClass();
                    if (!z3) {
                        fpb.c(y7f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return hd3Var;
                    }
                    if (ia4Var instanceof f8d) {
                        km7Var = new f8d(((or4) u41Var3.c).d, o0cVar2, (grf) u41Var3.e, u41Var3.a);
                    } else if (ia4Var instanceof nb) {
                        km7Var = new nb(0);
                    } else if (ia4Var instanceof f4) {
                        km7Var = new f4();
                    } else if (ia4Var instanceof h4) {
                        km7Var = new h4();
                    } else {
                        if (!(ia4Var instanceof km7)) {
                            fpb.c("Unexpected extractor type for recreation: ".concat(ia4Var.getClass().getSimpleName()));
                            return hd3Var;
                        }
                        km7Var = new km7(0);
                    }
                    u41Var2 = new u41(km7Var, (or4) u41Var3.c, o0cVar2, (grf) u41Var3.e, u41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = r93Var.a;
                    Map responseHeaders = l93Var.getResponseHeaders();
                    nd3 nd3Var = this.M;
                    nd3Var.getClass();
                    or4 or4Var2 = this.d;
                    int a2 = wte.a(or4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = wte.a((list == null || list.isEmpty()) ? hd3Var : (String) list.get(0));
                    int b = wte.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    nd3.d(a2, arrayList2);
                    nd3.d(a3, arrayList2);
                    nd3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        nd3.d(nd3.d[i12], arrayList2);
                        i12++;
                    }
                    hd3Var2.f = 0;
                    int i14 = 0;
                    hd3 hd3Var3 = hd3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            hd3Var3.getClass();
                            u41Var = new u41(hd3Var3, or4Var2, o0cVar, (grf) nd3Var.c, nd3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            or4Var = or4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            or4Var = or4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            or4Var = or4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new nb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            hmb hmbVar = hmb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    hmb hmbVar2 = (grf) nd3Var.c;
                                    boolean z4 = nd3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        nr4 nr4Var = new nr4();
                                        nr4Var.s = al7.n("application/cea-608");
                                        list2 = Collections.singletonList(new or4(nr4Var));
                                        i8 = 16;
                                    }
                                    String str = or4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (al7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (al7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        hmbVar = hmbVar2;
                                    }
                                    arrayList = arrayList2;
                                    or4Var = or4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    o0c o0cVar3 = o0cVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    o0cVar = o0cVar3;
                                    r5 = new cec(2, r30 ^ 1, hmbVar, o0cVar3, new rd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    or4Var = or4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = hd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    or4Var = or4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new f8d(or4Var2.d, o0cVar, (grf) nd3Var.c, nd3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(hd3Var2);
                                int i16 = 0;
                                hd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    u41Var = new u41(r5, or4Var, o0cVar, (grf) nd3Var.c, nd3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                or4Var2 = or4Var;
                                if (hd3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    hd3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                or4Var = or4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                hmb hmbVar3 = (grf) nd3Var.c;
                                boolean z6 = nd3Var.a;
                                byte b2 = nd3Var.b;
                                if (z6) {
                                    hmbVar = hmbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | mu4.g(b2);
                                if (list3 == null) {
                                    ws5 ws5Var = ys5.b;
                                    list3 = ig9.e;
                                }
                                i3 = intValue;
                                f4Var = new mu4(hmbVar, g, o0cVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            or4Var = or4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new km7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(hd3Var2);
                        int i162 = 0;
                        hd3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    u41Var2 = u41Var;
                }
                u41 u41Var4 = u41Var2;
                this.T = u41Var4;
                ia4 a4 = ((ia4) u41Var4.b).a();
                if ((a4 instanceof nb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof km7)) {
                    em5 em5Var = this.U;
                    long b3 = j2 != j ? o0cVar.b(j2) : j3;
                    if (em5Var.n0 != b3) {
                        em5Var.n0 = b3;
                        dm5[] dm5VarArr = em5Var.M;
                        int length2 = dm5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            dm5 dm5Var = dm5VarArr[i18];
                            if (dm5Var.I != b3) {
                                dm5Var.I = b3;
                                dm5Var.C = true;
                            }
                        }
                    }
                } else {
                    em5 em5Var2 = this.U;
                    if (em5Var2.n0 != j4) {
                        em5Var2.n0 = j4;
                        dm5[] dm5VarArr2 = em5Var2.M;
                        int length3 = dm5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            dm5 dm5Var2 = dm5VarArr2[i19];
                            if (dm5Var2.I != j4) {
                                dm5Var2.I = j4;
                                dm5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((ia4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            em5 em5Var3 = this.U;
            ot3 ot3Var = em5Var3.o0;
            ot3 ot3Var2 = this.O;
            if (!Objects.equals(ot3Var, ot3Var2)) {
                em5Var3.o0 = ot3Var2;
                int i20 = i;
                while (true) {
                    dm5[] dm5VarArr3 = em5Var3.M;
                    if (i20 >= dm5VarArr3.length) {
                        break;
                    }
                    if (em5Var3.f0[i20]) {
                        dm5 dm5Var3 = dm5VarArr3[i20];
                        dm5Var3.L = ot3Var2;
                        dm5Var3.C = true;
                    }
                    i20++;
                }
            }
            return hd3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
