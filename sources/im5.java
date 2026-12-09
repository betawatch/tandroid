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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class im5 extends bs6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final q93 G;
    public final w93 H;
    public final z41 I;
    public final boolean J;
    public final boolean K;
    public final i1c L;
    public final sd3 M;
    public final List N;
    public final st3 O;
    public final jr5 P;
    public final z58 Q;
    public final boolean R;
    public final boolean S;
    public z41 T;
    public in5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public mh9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public im5(sd3 sd3Var, q93 q93Var, w93 w93Var, ur4 ur4Var, boolean z, q93 q93Var2, w93 w93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, i1c i1cVar, st3 st3Var, z41 z41Var, jr5 jr5Var, z58 z58Var, boolean z6, boolean z7, jo8 jo8Var, String str) {
        super(q93Var, w93Var, ur4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = w93Var2;
        this.G = q93Var2;
        this.W = w93Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = i1cVar;
        this.K = z4;
        this.M = sd3Var;
        this.N = list;
        this.O = st3Var;
        this.I = z41Var;
        this.P = jr5Var;
        this.Q = z58Var;
        this.c0 = z6;
        this.E = z7;
        au5 au5Var = cu5.b;
        this.Z = mh9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (t0e.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // jg6
    public final void a() {
        z41 z41Var;
        this.U.getClass();
        if (this.T == null && (z41Var = this.I) != null) {
            ma4 a = ((ma4) z41Var.b).a();
            if ((a instanceof wec) || (a instanceof ru4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        w93 w93Var = this.H;
        q93 q93Var = this.G;
        if (this.W) {
            q93Var.getClass();
            w93Var.getClass();
            e(q93Var, w93Var, this.S);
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

    @Override // jg6
    public final void c() {
        this.X = true;
    }

    public final void e(q93 q93Var, w93 w93Var, boolean z) {
        w93 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = w93Var;
        } else {
            b = w93Var.b(i);
            z2 = false;
        }
        try {
            md3 i2 = i(q93Var, b);
            if (z2) {
                i2.l(this.V, false);
            }
            while (!this.X && ((ma4) this.T.b).b(i2, z41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = w93Var.f;
                            if (j != -1 && i2.d >= w93Var.e + j) {
                                throw c68.a(null, e);
                            }
                            throw e;
                        }
                        ((ma4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - w93Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            pqe.a(q93Var);
            throw th;
        }
        pqe.a(q93Var);
    }

    public final int g(int i) {
        p5f.p(!this.c0);
        mh9 mh9Var = this.Z;
        if (i >= mh9Var.d) {
            return 0;
        }
        return ((Integer) mh9Var.get(i)).intValue();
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
    
        if (((bv8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [ma4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, ma4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final md3 i(q93 q93Var, w93 w93Var) {
        int i;
        md3 md3Var;
        long j;
        long j2;
        long j3;
        long j4;
        z41 z41Var;
        z41 z41Var2;
        int i2;
        int i3;
        ur4 ur4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        ma4 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        ma4 qn7Var;
        vl7 vl7Var;
        long j5 = this.h;
        i1c i1cVar = this.L;
        long open = q93Var.open(w93Var);
        try {
            i1cVar.h(j5, this.J);
            md3 md3Var2 = new md3(q93Var, w93Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                z58 z58Var = this.Q;
                md3Var2.f = 0;
                try {
                    z58Var.K(10);
                    md3Var2.d(z58Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    md3Var = null;
                    j = -9223372036854775807L;
                }
                if (z58Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    md3Var = null;
                    j = -9223372036854775807L;
                } else {
                    z58Var.O(3);
                    int z2 = z58Var.z();
                    int i10 = z2 + 10;
                    md3Var = null;
                    byte[] bArr = z58Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        z58Var.K(i10);
                        System.arraycopy(bArr, 0, z58Var.a, 0, 10);
                    }
                    md3Var2.d(z58Var.a, 10, z2, false);
                    xl7 c = this.P.c(z2, z58Var.a);
                    if (c != null) {
                        vl7[] vl7VarArr = c.a;
                        int length = vl7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                vl7Var = null;
                                break;
                            }
                            vl7 vl7Var2 = vl7VarArr[i11];
                            if (bv8.class.isAssignableFrom(vl7Var2.getClass())) {
                                vl7Var = (vl7) bv8.class.cast(vl7Var2);
                            }
                            vl7Var = null;
                            if (vl7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        bv8 bv8Var = (bv8) vl7Var;
                        if (bv8Var != null) {
                            System.arraycopy(bv8Var.c, 0, z58Var.a, 0, 8);
                            z58Var.N(0);
                            z58Var.M(8);
                            j2 = z58Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                md3Var2.f = 0;
                z41 z41Var3 = this.I;
                if (z41Var3 != null) {
                    i1c i1cVar2 = (i1c) z41Var3.d;
                    ma4 ma4Var = (ma4) z41Var3.b;
                    ma4 a = ma4Var.a();
                    p5f.p(!((a instanceof wec) || (a instanceof ru4)));
                    boolean z3 = ma4Var.a() == ma4Var;
                    Class<?> cls = ma4Var.getClass();
                    if (!z3) {
                        bqb.d(t8f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return md3Var;
                    }
                    if (ma4Var instanceof z8d) {
                        qn7Var = new z8d(((ur4) z41Var3.c).d, i1cVar2, (zrf) z41Var3.e, z41Var3.a);
                    } else if (ma4Var instanceof ob) {
                        qn7Var = new ob(0);
                    } else if (ma4Var instanceof f4) {
                        qn7Var = new f4();
                    } else if (ma4Var instanceof h4) {
                        qn7Var = new h4();
                    } else {
                        if (!(ma4Var instanceof qn7)) {
                            bqb.d("Unexpected extractor type for recreation: ".concat(ma4Var.getClass().getSimpleName()));
                            return md3Var;
                        }
                        qn7Var = new qn7(0);
                    }
                    z41Var2 = new z41(qn7Var, (ur4) z41Var3.c, i1cVar2, (zrf) z41Var3.e, z41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = w93Var.a;
                    Map responseHeaders = q93Var.getResponseHeaders();
                    sd3 sd3Var = this.M;
                    sd3Var.getClass();
                    ur4 ur4Var2 = this.d;
                    int a2 = pue.a(ur4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = pue.a((list == null || list.isEmpty()) ? md3Var : (String) list.get(0));
                    int b = pue.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    sd3.d(a2, arrayList2);
                    sd3.d(a3, arrayList2);
                    sd3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        sd3.d(sd3.d[i12], arrayList2);
                        i12++;
                    }
                    md3Var2.f = 0;
                    int i14 = 0;
                    md3 md3Var3 = md3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            md3Var3.getClass();
                            z41Var = new z41(md3Var3, ur4Var2, i1cVar, (zrf) sd3Var.c, sd3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ur4Var = ur4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ur4Var = ur4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ur4Var = ur4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            dnb dnbVar = dnb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    dnb dnbVar2 = (zrf) sd3Var.c;
                                    boolean z4 = sd3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        tr4 tr4Var = new tr4();
                                        tr4Var.s = gm7.n("application/cea-608");
                                        list2 = Collections.singletonList(new ur4(tr4Var));
                                        i8 = 16;
                                    }
                                    String str = ur4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (gm7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (gm7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        dnbVar = dnbVar2;
                                    }
                                    arrayList = arrayList2;
                                    ur4Var = ur4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    i1c i1cVar3 = i1cVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    i1cVar = i1cVar3;
                                    r5 = new wec(2, r30 ^ 1, dnbVar, i1cVar3, new qd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    ur4Var = ur4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = md3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    ur4Var = ur4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new z8d(ur4Var2.d, i1cVar, (zrf) sd3Var.c, sd3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(md3Var2);
                                int i16 = 0;
                                md3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    z41Var = new z41(r5, ur4Var, i1cVar, (zrf) sd3Var.c, sd3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                ur4Var2 = ur4Var;
                                if (md3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    md3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                ur4Var = ur4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                dnb dnbVar3 = (zrf) sd3Var.c;
                                boolean z6 = sd3Var.a;
                                byte b2 = sd3Var.b;
                                if (z6) {
                                    dnbVar = dnbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | ru4.g(b2);
                                if (list3 == null) {
                                    au5 au5Var = cu5.b;
                                    list3 = mh9.e;
                                }
                                i3 = intValue;
                                f4Var = new ru4(dnbVar, g, i1cVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ur4Var = ur4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new qn7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(md3Var2);
                        int i162 = 0;
                        md3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    z41Var2 = z41Var;
                }
                z41 z41Var4 = z41Var2;
                this.T = z41Var4;
                ma4 a4 = ((ma4) z41Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof qn7)) {
                    in5 in5Var = this.U;
                    long b3 = j2 != j ? i1cVar.b(j2) : j3;
                    if (in5Var.n0 != b3) {
                        in5Var.n0 = b3;
                        hn5[] hn5VarArr = in5Var.M;
                        int length2 = hn5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            hn5 hn5Var = hn5VarArr[i18];
                            if (hn5Var.I != b3) {
                                hn5Var.I = b3;
                                hn5Var.C = true;
                            }
                        }
                    }
                } else {
                    in5 in5Var2 = this.U;
                    if (in5Var2.n0 != j4) {
                        in5Var2.n0 = j4;
                        hn5[] hn5VarArr2 = in5Var2.M;
                        int length3 = hn5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            hn5 hn5Var2 = hn5VarArr2[i19];
                            if (hn5Var2.I != j4) {
                                hn5Var2.I = j4;
                                hn5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((ma4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            in5 in5Var3 = this.U;
            st3 st3Var = in5Var3.o0;
            st3 st3Var2 = this.O;
            if (!Objects.equals(st3Var, st3Var2)) {
                in5Var3.o0 = st3Var2;
                int i20 = i;
                while (true) {
                    hn5[] hn5VarArr3 = in5Var3.M;
                    if (i20 >= hn5VarArr3.length) {
                        break;
                    }
                    if (in5Var3.f0[i20]) {
                        hn5 hn5Var3 = hn5VarArr3[i20];
                        hn5Var3.L = st3Var2;
                        hn5Var3.C = true;
                    }
                    i20++;
                }
            }
            return md3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
