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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class sn5 extends cu6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final x93 G;
    public final da3 H;
    public final w41 I;
    public final boolean J;
    public final boolean K;
    public final w5c L;
    public final yd3 M;
    public final List N;
    public final iu3 O;
    public final ts5 P;
    public final m88 Q;
    public final boolean R;
    public final boolean S;
    public w41 T;
    public so5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public gk9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public sn5(yd3 yd3Var, x93 x93Var, da3 da3Var, is4 is4Var, boolean z, x93 x93Var2, da3 da3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, w5c w5cVar, iu3 iu3Var, w41 w41Var, ts5 ts5Var, m88 m88Var, boolean z6, boolean z7, vq8 vq8Var, String str) {
        super(x93Var, da3Var, is4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = da3Var2;
        this.G = x93Var2;
        this.W = da3Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = w5cVar;
        this.K = z4;
        this.M = yd3Var;
        this.N = list;
        this.O = iu3Var;
        this.I = w41Var;
        this.P = ts5Var;
        this.Q = m88Var;
        this.c0 = z6;
        this.E = z7;
        jv5 jv5Var = lv5.b;
        this.Z = gk9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (b6e.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // vh6
    public final void a() {
        w41 w41Var;
        this.U.getClass();
        if (this.T == null && (w41Var = this.I) != null) {
            za4 a = ((za4) w41Var.b).a();
            if ((a instanceof jjc) || (a instanceof nv4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        da3 da3Var = this.H;
        x93 x93Var = this.G;
        if (this.W) {
            x93Var.getClass();
            da3Var.getClass();
            e(x93Var, da3Var, this.S);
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

    @Override // vh6
    public final void c() {
        this.X = true;
    }

    public final void e(x93 x93Var, da3 da3Var, boolean z) {
        da3 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = da3Var;
        } else {
            b = da3Var.b(i);
            z2 = false;
        }
        try {
            sd3 i2 = i(x93Var, b);
            if (z2) {
                i2.m(this.V, false);
            }
            while (!this.X && ((za4) this.T.b).b(i2, w41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = da3Var.f;
                            if (j != -1 && i2.d >= da3Var.e + j) {
                                throw p88.a(null, e);
                            }
                            throw e;
                        }
                        ((za4) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - da3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            pve.a(x93Var);
            throw th;
        }
        pve.a(x93Var);
    }

    public final int g(int i) {
        vaf.p(!this.c0);
        gk9 gk9Var = this.Z;
        if (i >= gk9Var.d) {
            return 0;
        }
        return ((Integer) gk9Var.get(i)).intValue();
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
    
        if (((ox8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    public final sd3 i(x93 x93Var, da3 da3Var) {
        int i;
        sd3 sd3Var;
        long j;
        long j2;
        long j3;
        long j4;
        w41 w41Var;
        w41 w41Var2;
        int i2;
        int i3;
        is4 is4Var;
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
        za4 ip7Var;
        nn7 nn7Var;
        long j5 = this.h;
        w5c w5cVar = this.L;
        long open = x93Var.open(da3Var);
        try {
            w5cVar.h(j5, this.J);
            sd3 sd3Var2 = new sd3(x93Var, da3Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                m88 m88Var = this.Q;
                sd3Var2.f = 0;
                try {
                    m88Var.K(10);
                    sd3Var2.d(m88Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    sd3Var = null;
                    j = -9223372036854775807L;
                }
                if (m88Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    sd3Var = null;
                    j = -9223372036854775807L;
                } else {
                    m88Var.O(3);
                    int z2 = m88Var.z();
                    int i10 = z2 + 10;
                    sd3Var = null;
                    byte[] bArr = m88Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        m88Var.K(i10);
                        System.arraycopy(bArr, 0, m88Var.a, 0, 10);
                    }
                    sd3Var2.d(m88Var.a, 10, z2, false);
                    pn7 c = this.P.c(z2, m88Var.a);
                    if (c != null) {
                        nn7[] nn7VarArr = c.a;
                        int length = nn7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                nn7Var = null;
                                break;
                            }
                            nn7 nn7Var2 = nn7VarArr[i11];
                            if (ox8.class.isAssignableFrom(nn7Var2.getClass())) {
                                nn7Var = (nn7) ox8.class.cast(nn7Var2);
                            }
                            nn7Var = null;
                            if (nn7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        ox8 ox8Var = (ox8) nn7Var;
                        if (ox8Var != null) {
                            System.arraycopy(ox8Var.c, 0, m88Var.a, 0, 8);
                            m88Var.N(0);
                            m88Var.M(8);
                            j2 = m88Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                sd3Var2.f = 0;
                w41 w41Var3 = this.I;
                if (w41Var3 != null) {
                    w5c w5cVar2 = (w5c) w41Var3.d;
                    za4 za4Var = (za4) w41Var3.b;
                    za4 a = za4Var.a();
                    vaf.p(!((a instanceof jjc) || (a instanceof nv4)));
                    boolean z3 = za4Var.a() == za4Var;
                    Class<?> cls = za4Var.getClass();
                    if (!z3) {
                        cub.b(zdf.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return sd3Var;
                    }
                    if (za4Var instanceof eed) {
                        ip7Var = new eed(((is4) w41Var3.c).d, w5cVar2, (gxf) w41Var3.e, w41Var3.a);
                    } else if (za4Var instanceof ob) {
                        ip7Var = new ob(0);
                    } else if (za4Var instanceof f4) {
                        ip7Var = new f4();
                    } else if (za4Var instanceof h4) {
                        ip7Var = new h4();
                    } else {
                        if (!(za4Var instanceof ip7)) {
                            cub.b("Unexpected extractor type for recreation: ".concat(za4Var.getClass().getSimpleName()));
                            return sd3Var;
                        }
                        ip7Var = new ip7(0);
                    }
                    w41Var2 = new w41(ip7Var, (is4) w41Var3.c, w5cVar2, (gxf) w41Var3.e, w41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = da3Var.a;
                    Map responseHeaders = x93Var.getResponseHeaders();
                    yd3 yd3Var = this.M;
                    yd3Var.getClass();
                    is4 is4Var2 = this.d;
                    int a2 = sze.a(is4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = sze.a((list == null || list.isEmpty()) ? sd3Var : (String) list.get(0));
                    int b = sze.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    yd3.d(a2, arrayList2);
                    yd3.d(a3, arrayList2);
                    yd3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        yd3.d(yd3.d[i12], arrayList2);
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
                            w41Var = new w41(sd3Var3, is4Var2, w5cVar, (gxf) yd3Var.c, yd3Var.a);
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
                            drb drbVar = drb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    drb drbVar2 = (gxf) yd3Var.c;
                                    boolean z4 = yd3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        hs4 hs4Var = new hs4();
                                        hs4Var.s = yn7.n("application/cea-608");
                                        list2 = Collections.singletonList(new is4(hs4Var));
                                        i8 = 16;
                                    }
                                    String str = is4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (yn7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (yn7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        drbVar = drbVar2;
                                    }
                                    arrayList = arrayList2;
                                    is4Var = is4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    w5c w5cVar3 = w5cVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    w5cVar = w5cVar3;
                                    r5 = new jjc(2, r30 ^ 1, drbVar, w5cVar3, new qd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    is4Var = is4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = sd3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    is4Var = is4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new eed(is4Var2.d, w5cVar, (gxf) yd3Var.c, yd3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(sd3Var2);
                                int i16 = 0;
                                sd3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    w41Var = new w41(r5, is4Var, w5cVar, (gxf) yd3Var.c, yd3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                is4Var2 = is4Var;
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
                                is4Var = is4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                drb drbVar3 = (gxf) yd3Var.c;
                                boolean z6 = yd3Var.a;
                                byte b2 = yd3Var.b;
                                if (z6) {
                                    drbVar = drbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | nv4.g(b2);
                                if (list3 == null) {
                                    jv5 jv5Var = lv5.b;
                                    list3 = gk9.e;
                                }
                                i3 = intValue;
                                f4Var = new nv4(drbVar, g, w5cVar, list3, null);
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
                            f4Var = new ip7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(sd3Var2);
                        int i162 = 0;
                        sd3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    w41Var2 = w41Var;
                }
                w41 w41Var4 = w41Var2;
                this.T = w41Var4;
                za4 a4 = ((za4) w41Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof ip7)) {
                    so5 so5Var = this.U;
                    long b3 = j2 != j ? w5cVar.b(j2) : j3;
                    if (so5Var.n0 != b3) {
                        so5Var.n0 = b3;
                        ro5[] ro5VarArr = so5Var.M;
                        int length2 = ro5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ro5 ro5Var = ro5VarArr[i18];
                            if (ro5Var.I != b3) {
                                ro5Var.I = b3;
                                ro5Var.C = true;
                            }
                        }
                    }
                } else {
                    so5 so5Var2 = this.U;
                    if (so5Var2.n0 != j4) {
                        so5Var2.n0 = j4;
                        ro5[] ro5VarArr2 = so5Var2.M;
                        int length3 = ro5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ro5 ro5Var2 = ro5VarArr2[i19];
                            if (ro5Var2.I != j4) {
                                ro5Var2.I = j4;
                                ro5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((za4) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            so5 so5Var3 = this.U;
            iu3 iu3Var = so5Var3.o0;
            iu3 iu3Var2 = this.O;
            if (!Objects.equals(iu3Var, iu3Var2)) {
                so5Var3.o0 = iu3Var2;
                int i20 = i;
                while (true) {
                    ro5[] ro5VarArr3 = so5Var3.M;
                    if (i20 >= ro5VarArr3.length) {
                        break;
                    }
                    if (so5Var3.f0[i20]) {
                        ro5 ro5Var3 = ro5VarArr3[i20];
                        ro5Var3.L = iu3Var2;
                        ro5Var3.C = true;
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
