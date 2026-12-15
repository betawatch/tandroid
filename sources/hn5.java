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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class hn5 extends at6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final ca3 G;
    public final ia3 H;
    public final z41 I;
    public final boolean J;
    public final boolean K;
    public final g3c L;
    public final ee3 M;
    public final List N;
    public final hu3 O;
    public final is5 P;
    public final v68 Q;
    public final boolean R;
    public final boolean S;
    public z41 T;
    public ho5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public li9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public hn5(ee3 ee3Var, ca3 ca3Var, ia3 ia3Var, is4 is4Var, boolean z, ca3 ca3Var2, ia3 ia3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, g3c g3cVar, hu3 hu3Var, z41 z41Var, is5 is5Var, v68 v68Var, boolean z6, boolean z7, fp8 fp8Var, String str) {
        super(ca3Var, ia3Var, is4Var, i, obj, j, j2, j3, str);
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
        this.L = g3cVar;
        this.K = z4;
        this.M = ee3Var;
        this.N = list;
        this.O = hu3Var;
        this.I = z41Var;
        this.P = is5Var;
        this.Q = v68Var;
        this.c0 = z6;
        this.E = z7;
        zu5 zu5Var = bv5.b;
        this.Z = li9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (t2e.c(str).startsWith("0x")) {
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
        z41 z41Var;
        this.U.getClass();
        if (this.T == null && (z41Var = this.I) != null) {
            cb4 a = ((cb4) z41Var.b).a();
            if ((a instanceof vgc) || (a instanceof iv4)) {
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

    @Override // jh6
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
            while (!this.X && ((cb4) this.T.b).b(i2, z41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = ia3Var.f;
                            if (j != -1 && i2.d >= ia3Var.e + j) {
                                throw y68.a(null, e);
                            }
                            throw e;
                        }
                        ((cb4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - ia3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            use.a(ca3Var);
            throw th;
        }
        use.a(ca3Var);
    }

    public final int g(int i) {
        o7f.p(!this.c0);
        li9 li9Var = this.Z;
        if (i >= li9Var.d) {
            return 0;
        }
        return ((Integer) li9Var.get(i)).intValue();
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
    
        if (((yv8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [cb4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [cb4, java.lang.Object] */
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
        is4 is4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        cb4 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        cb4 go7Var;
        lm7 lm7Var;
        long j5 = this.h;
        g3c g3cVar = this.L;
        long open = ca3Var.open(ia3Var);
        try {
            g3cVar.h(j5, this.J);
            yd3 yd3Var2 = new yd3(ca3Var, ia3Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                v68 v68Var = this.Q;
                yd3Var2.f = 0;
                try {
                    v68Var.K(10);
                    yd3Var2.f(v68Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    yd3Var = null;
                    j = -9223372036854775807L;
                }
                if (v68Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    yd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    v68Var.O(3);
                    int z2 = v68Var.z();
                    int i10 = z2 + 10;
                    yd3Var = null;
                    byte[] bArr = v68Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        v68Var.K(i10);
                        System.arraycopy(bArr, 0, v68Var.a, 0, 10);
                    }
                    yd3Var2.f(v68Var.a, 10, z2, false);
                    nm7 c = this.P.c(z2, v68Var.a);
                    if (c != null) {
                        lm7[] lm7VarArr = c.a;
                        int length = lm7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                lm7Var = null;
                                break;
                            }
                            lm7 lm7Var2 = lm7VarArr[i11];
                            if (yv8.class.isAssignableFrom(lm7Var2.getClass())) {
                                lm7Var = (lm7) yv8.class.cast(lm7Var2);
                            }
                            lm7Var = null;
                            if (lm7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        yv8 yv8Var = (yv8) lm7Var;
                        if (yv8Var != null) {
                            System.arraycopy(yv8Var.c, 0, v68Var.a, 0, 8);
                            v68Var.N(0);
                            v68Var.M(8);
                            j2 = v68Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                yd3Var2.f = 0;
                z41 z41Var3 = this.I;
                if (z41Var3 != null) {
                    g3c g3cVar2 = (g3c) z41Var3.d;
                    cb4 cb4Var = (cb4) z41Var3.b;
                    cb4 a = cb4Var.a();
                    o7f.p(!((a instanceof vgc) || (a instanceof iv4)));
                    boolean z3 = cb4Var.a() == cb4Var;
                    Class<?> cls = cb4Var.getClass();
                    if (!z3) {
                        vrb.b(uaf.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return yd3Var;
                    }
                    if (cb4Var instanceof yad) {
                        go7Var = new yad(((is4) z41Var3.c).d, g3cVar2, (ytf) z41Var3.e, z41Var3.a);
                    } else if (cb4Var instanceof ob) {
                        go7Var = new ob(0);
                    } else if (cb4Var instanceof f4) {
                        go7Var = new f4();
                    } else if (cb4Var instanceof h4) {
                        go7Var = new h4();
                    } else {
                        if (!(cb4Var instanceof go7)) {
                            vrb.b("Unexpected extractor type for recreation: ".concat(cb4Var.getClass().getSimpleName()));
                            return yd3Var;
                        }
                        go7Var = new go7(0);
                    }
                    z41Var2 = new z41(go7Var, (is4) z41Var3.c, g3cVar2, (ytf) z41Var3.e, z41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = ia3Var.a;
                    Map responseHeaders = ca3Var.getResponseHeaders();
                    ee3 ee3Var = this.M;
                    ee3Var.getClass();
                    is4 is4Var2 = this.d;
                    int a2 = qwe.a(is4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = qwe.a((list == null || list.isEmpty()) ? yd3Var : (String) list.get(0));
                    int b = qwe.b(uri);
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
                            z41Var = new z41(yd3Var3, is4Var2, g3cVar, (ytf) ee3Var.c, ee3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            is4Var = is4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            is4Var = is4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            is4Var = is4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            wob wobVar = wob.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    wob wobVar2 = (ytf) ee3Var.c;
                                    boolean z4 = ee3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        hs4 hs4Var = new hs4();
                                        hs4Var.s = wm7.n("application/cea-608");
                                        list2 = Collections.singletonList(new is4(hs4Var));
                                        i8 = 16;
                                    }
                                    String str = is4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (wm7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (wm7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        wobVar = wobVar2;
                                    }
                                    arrayList = arrayList2;
                                    is4Var = is4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    g3c g3cVar3 = g3cVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    g3cVar = g3cVar3;
                                    r5 = new vgc(2, r30 ^ 1, wobVar, g3cVar3, new qd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    is4Var = is4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = yd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    is4Var = is4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new yad(is4Var2.d, g3cVar, (ytf) ee3Var.c, ee3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(yd3Var2);
                                int i16 = 0;
                                yd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    z41Var = new z41(r5, is4Var, g3cVar, (ytf) ee3Var.c, ee3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                is4Var2 = is4Var;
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
                                is4Var = is4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                wob wobVar3 = (ytf) ee3Var.c;
                                boolean z6 = ee3Var.a;
                                byte b2 = ee3Var.b;
                                if (z6) {
                                    wobVar = wobVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | iv4.g(b2);
                                if (list3 == null) {
                                    zu5 zu5Var = bv5.b;
                                    list3 = li9.e;
                                }
                                i3 = intValue;
                                f4Var = new iv4(wobVar, g, g3cVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            is4Var = is4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new go7(0, 0L);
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
                cb4 a4 = ((cb4) z41Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof go7)) {
                    ho5 ho5Var = this.U;
                    long b3 = j2 != j ? g3cVar.b(j2) : j3;
                    if (ho5Var.n0 != b3) {
                        ho5Var.n0 = b3;
                        go5[] go5VarArr = ho5Var.M;
                        int length2 = go5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            go5 go5Var = go5VarArr[i18];
                            if (go5Var.I != b3) {
                                go5Var.I = b3;
                                go5Var.C = true;
                            }
                        }
                    }
                } else {
                    ho5 ho5Var2 = this.U;
                    if (ho5Var2.n0 != j4) {
                        ho5Var2.n0 = j4;
                        go5[] go5VarArr2 = ho5Var2.M;
                        int length3 = go5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            go5 go5Var2 = go5VarArr2[i19];
                            if (go5Var2.I != j4) {
                                go5Var2.I = j4;
                                go5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((cb4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            ho5 ho5Var3 = this.U;
            hu3 hu3Var = ho5Var3.o0;
            hu3 hu3Var2 = this.O;
            if (!Objects.equals(hu3Var, hu3Var2)) {
                ho5Var3.o0 = hu3Var2;
                int i20 = i;
                while (true) {
                    go5[] go5VarArr3 = ho5Var3.M;
                    if (i20 >= go5VarArr3.length) {
                        break;
                    }
                    if (ho5Var3.f0[i20]) {
                        go5 go5Var3 = go5VarArr3[i20];
                        go5Var3.L = hu3Var2;
                        go5Var3.C = true;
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
