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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class rk5 extends fq6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final h93 G;
    public final n93 H;
    public final p41 I;
    public final boolean J;
    public final boolean K;
    public final ryb L;
    public final id3 M;
    public final List N;
    public final jt3 O;
    public final rp5 P;
    public final d38 Q;
    public final boolean R;
    public final boolean S;
    public p41 T;
    public rl5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public te9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public rk5(id3 id3Var, h93 h93Var, n93 n93Var, er4 er4Var, boolean z, h93 h93Var2, n93 n93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, ryb rybVar, jt3 jt3Var, p41 p41Var, rp5 rp5Var, d38 d38Var, boolean z6, boolean z7, ol8 ol8Var, String str) {
        super(h93Var, n93Var, er4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = n93Var2;
        this.G = h93Var2;
        this.W = n93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = rybVar;
        this.K = z4;
        this.M = id3Var;
        this.N = list;
        this.O = jt3Var;
        this.I = p41Var;
        this.P = rp5Var;
        this.Q = d38Var;
        this.c0 = z6;
        this.E = z7;
        is5 is5Var = ks5.b;
        this.Z = te9.e;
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

    @Override // pe6
    public final void a() {
        p41 p41Var;
        this.U.getClass();
        if (this.T == null && (p41Var = this.I) != null) {
            fa4 a = ((fa4) p41Var.b).a();
            if ((a instanceof hcc) || (a instanceof au4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        n93 n93Var = this.H;
        h93 h93Var = this.G;
        if (this.W) {
            h93Var.getClass();
            n93Var.getClass();
            d(h93Var, n93Var, this.S);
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

    public final void d(h93 h93Var, n93 n93Var, boolean z) {
        n93 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = n93Var;
        } else {
            b = n93Var.b(i);
            z2 = false;
        }
        try {
            cd3 i2 = i(h93Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            while (!this.X && ((fa4) this.T.b).b(i2, p41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = n93Var.f;
                            if (j != -1 && i2.d >= n93Var.e + j) {
                                throw g38.a(null, e);
                            }
                            throw e;
                        }
                        ((fa4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - n93Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            boe.a(h93Var);
            throw th;
        }
        boe.a(h93Var);
    }

    @Override // pe6
    public final void e() {
        this.X = true;
    }

    public final int g(int i) {
        v2f.p(!this.c0);
        te9 te9Var = this.Z;
        if (i >= te9Var.d) {
            return 0;
        }
        return ((Integer) te9Var.get(i)).intValue();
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
    
        if (((fs8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [fa4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [fa4, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final cd3 i(h93 h93Var, n93 n93Var) {
        int i;
        cd3 cd3Var;
        long j;
        long j2;
        long j3;
        long j4;
        p41 p41Var;
        p41 p41Var2;
        int i2;
        int i3;
        er4 er4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        fa4 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        fa4 tl7Var;
        yj7 yj7Var;
        long j5 = this.h;
        ryb rybVar = this.L;
        long open = h93Var.open(n93Var);
        try {
            rybVar.h(j5, this.J);
            cd3 cd3Var2 = new cd3(h93Var, n93Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                d38 d38Var = this.Q;
                cd3Var2.f = 0;
                try {
                    d38Var.K(10);
                    cd3Var2.d(d38Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    cd3Var = null;
                    j = -9223372036854775807L;
                }
                if (d38Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    cd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    d38Var.O(3);
                    int z2 = d38Var.z();
                    int i10 = z2 + 10;
                    cd3Var = null;
                    byte[] bArr = d38Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        d38Var.K(i10);
                        System.arraycopy(bArr, 0, d38Var.a, 0, 10);
                    }
                    cd3Var2.d(d38Var.a, 10, z2, false);
                    ak7 c = this.P.c(z2, d38Var.a);
                    if (c != null) {
                        yj7[] yj7VarArr = c.a;
                        int length = yj7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                yj7Var = null;
                                break;
                            }
                            yj7 yj7Var2 = yj7VarArr[i11];
                            if (fs8.class.isAssignableFrom(yj7Var2.getClass())) {
                                yj7Var = (yj7) fs8.class.cast(yj7Var2);
                            }
                            yj7Var = null;
                            if (yj7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        fs8 fs8Var = (fs8) yj7Var;
                        if (fs8Var != null) {
                            System.arraycopy(fs8Var.c, 0, d38Var.a, 0, 8);
                            d38Var.N(0);
                            d38Var.M(8);
                            j2 = d38Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                cd3Var2.f = 0;
                p41 p41Var3 = this.I;
                if (p41Var3 != null) {
                    ryb rybVar2 = (ryb) p41Var3.d;
                    fa4 fa4Var = (fa4) p41Var3.b;
                    fa4 a = fa4Var.a();
                    v2f.p(!((a instanceof hcc) || (a instanceof au4)));
                    boolean z3 = fa4Var.a() == fa4Var;
                    Class<?> cls = fa4Var.getClass();
                    if (!z3) {
                        knb.g(a6f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return cd3Var;
                    }
                    if (fa4Var instanceof j6d) {
                        tl7Var = new j6d(((er4) p41Var3.c).d, rybVar2, (lpf) p41Var3.e, p41Var3.a);
                    } else if (fa4Var instanceof lb) {
                        tl7Var = new lb(0);
                    } else if (fa4Var instanceof f4) {
                        tl7Var = new f4();
                    } else if (fa4Var instanceof h4) {
                        tl7Var = new h4();
                    } else {
                        if (!(fa4Var instanceof tl7)) {
                            knb.g("Unexpected extractor type for recreation: ".concat(fa4Var.getClass().getSimpleName()));
                            return cd3Var;
                        }
                        tl7Var = new tl7(0);
                    }
                    p41Var2 = new p41(tl7Var, (er4) p41Var3.c, rybVar2, (lpf) p41Var3.e, p41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = n93Var.a;
                    Map responseHeaders = h93Var.getResponseHeaders();
                    id3 id3Var = this.M;
                    id3Var.getClass();
                    er4 er4Var2 = this.d;
                    int a2 = bse.a(er4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = bse.a((list == null || list.isEmpty()) ? cd3Var : (String) list.get(0));
                    int b = bse.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    id3.d(a2, arrayList2);
                    id3.d(a3, arrayList2);
                    id3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        id3.d(id3.d[i12], arrayList2);
                        i12++;
                    }
                    cd3Var2.f = 0;
                    int i14 = 0;
                    cd3 cd3Var3 = cd3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            cd3Var3.getClass();
                            p41Var = new p41(cd3Var3, er4Var2, rybVar, (lpf) id3Var.c, id3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            er4Var = er4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            er4Var = er4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            er4Var = er4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new lb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            mkb mkbVar = mkb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    mkb mkbVar2 = (lpf) id3Var.c;
                                    boolean z4 = id3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        dr4 dr4Var = new dr4();
                                        dr4Var.s = jk7.n("application/cea-608");
                                        list2 = Collections.singletonList(new er4(dr4Var));
                                        i8 = 16;
                                    }
                                    String str = er4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (jk7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (jk7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        mkbVar = mkbVar2;
                                    }
                                    arrayList = arrayList2;
                                    er4Var = er4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    ryb rybVar3 = rybVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    rybVar = rybVar3;
                                    r5 = new hcc(2, r30 ^ 1, mkbVar, rybVar3, new md(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    er4Var = er4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = cd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    er4Var = er4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new j6d(er4Var2.d, rybVar, (lpf) id3Var.c, id3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(cd3Var2);
                                int i16 = 0;
                                cd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    p41Var = new p41(r5, er4Var, rybVar, (lpf) id3Var.c, id3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                er4Var2 = er4Var;
                                if (cd3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    cd3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                er4Var = er4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                mkb mkbVar3 = (lpf) id3Var.c;
                                boolean z6 = id3Var.a;
                                byte b2 = id3Var.b;
                                if (z6) {
                                    mkbVar = mkbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | au4.g(b2);
                                if (list3 == null) {
                                    is5 is5Var = ks5.b;
                                    list3 = te9.e;
                                }
                                i3 = intValue;
                                f4Var = new au4(mkbVar, g, rybVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            er4Var = er4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new tl7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(cd3Var2);
                        int i162 = 0;
                        cd3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    p41Var2 = p41Var;
                }
                p41 p41Var4 = p41Var2;
                this.T = p41Var4;
                fa4 a4 = ((fa4) p41Var4.b).a();
                if ((a4 instanceof lb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof tl7)) {
                    rl5 rl5Var = this.U;
                    long b3 = j2 != j ? rybVar.b(j2) : j3;
                    if (rl5Var.n0 != b3) {
                        rl5Var.n0 = b3;
                        ql5[] ql5VarArr = rl5Var.M;
                        int length2 = ql5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ql5 ql5Var = ql5VarArr[i18];
                            if (ql5Var.I != b3) {
                                ql5Var.I = b3;
                                ql5Var.C = true;
                            }
                        }
                    }
                } else {
                    rl5 rl5Var2 = this.U;
                    if (rl5Var2.n0 != j4) {
                        rl5Var2.n0 = j4;
                        ql5[] ql5VarArr2 = rl5Var2.M;
                        int length3 = ql5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ql5 ql5Var2 = ql5VarArr2[i19];
                            if (ql5Var2.I != j4) {
                                ql5Var2.I = j4;
                                ql5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((fa4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            rl5 rl5Var3 = this.U;
            jt3 jt3Var = rl5Var3.o0;
            jt3 jt3Var2 = this.O;
            if (!Objects.equals(jt3Var, jt3Var2)) {
                rl5Var3.o0 = jt3Var2;
                int i20 = i;
                while (true) {
                    ql5[] ql5VarArr3 = rl5Var3.M;
                    if (i20 >= ql5VarArr3.length) {
                        break;
                    }
                    if (rl5Var3.f0[i20]) {
                        ql5 ql5Var3 = ql5VarArr3[i20];
                        ql5Var3.L = jt3Var2;
                        ql5Var3.C = true;
                    }
                    i20++;
                }
            }
            return cd3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
