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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class gk5 extends kq6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final t73 J;
    public final z73 K;
    public final w41 L;
    public final boolean M;
    public final boolean N;
    public final yze O;
    public final kc3 P;
    public final List Q;
    public final ht3 R;
    public final ep5 S;
    public final h48 T;
    public final boolean U;
    public final boolean V;
    public w41 W;
    public gl5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public wd9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public gk5(kc3 kc3Var, t73 t73Var, z73 z73Var, qq4 qq4Var, boolean z, t73 t73Var2, z73 z73Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, yze yzeVar, ht3 ht3Var, w41 w41Var, ep5 ep5Var, h48 h48Var, boolean z6, boolean z7, sl8 sl8Var, String str) {
        super(t73Var, z73Var, qq4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = z73Var2;
        this.J = t73Var2;
        this.Z = z73Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = yzeVar;
        this.N = z4;
        this.P = kc3Var;
        this.Q = list;
        this.R = ht3Var;
        this.L = w41Var;
        this.S = ep5Var;
        this.T = h48Var;
        this.f0 = z6;
        this.H = z7;
        mp4 mp4Var = vr5.b;
        this.c0 = wd9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (r1h.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // zd6
    public final void a() {
        w41 w41Var;
        this.X.getClass();
        if (this.W == null && (w41Var = this.L) != null) {
            w94 a = ((w94) w41Var.b).a();
            if ((a instanceof kdf) || (a instanceof st4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        z73 z73Var = this.K;
        t73 t73Var = this.J;
        if (this.Z) {
            t73Var.getClass();
            z73Var.getClass();
            e(t73Var, z73Var, this.V);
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

    @Override // zd6
    public final void b() {
        this.a0 = true;
    }

    public final void e(t73 t73Var, z73 z73Var, boolean z) {
        z73 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = z73Var;
        } else {
            b = z73Var.b(i);
            z2 = false;
        }
        try {
            ec3 i2 = i(t73Var, b);
            if (z2) {
                i2.j(this.Y, false);
            }
            while (!this.a0 && ((w94) this.W.b).b(i2, w41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = z73Var.f;
                            if (j != -1 && i2.d >= z73Var.e + j) {
                                throw k48.a(null, e);
                            }
                            throw e;
                        }
                        ((w94) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (i2.d - z73Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            fsh.a(t73Var);
            throw th;
        }
        fsh.a(t73Var);
    }

    public final int g(int i) {
        a7i.q(!this.f0);
        wd9 wd9Var = this.c0;
        if (i >= wd9Var.d) {
            return 0;
        }
        return ((Integer) wd9Var.get(i)).intValue();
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
    
        if (((hs8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [w94] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, w94] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ec3 i(t73 t73Var, z73 z73Var) {
        int i;
        ec3 ec3Var;
        long j;
        long j2;
        long j3;
        long j4;
        w41 w41Var;
        w41 w41Var2;
        int i2;
        int i3;
        qq4 qq4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        w94 h4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        w94 bl7Var;
        gj7 gj7Var;
        long j5 = this.h;
        yze yzeVar = this.O;
        long open = t73Var.open(z73Var);
        try {
            yzeVar.h(j5, this.M);
            ec3 ec3Var2 = new ec3(t73Var, z73Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                h48 h48Var = this.T;
                ec3Var2.f = 0;
                try {
                    h48Var.K(10);
                    ec3Var2.f(h48Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    ec3Var = null;
                    j = -9223372036854775807L;
                }
                if (h48Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    ec3Var = null;
                    j = -9223372036854775807L;
                } else {
                    h48Var.O(3);
                    int z2 = h48Var.z();
                    int i10 = z2 + 10;
                    ec3Var = null;
                    byte[] bArr = h48Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        h48Var.K(i10);
                        System.arraycopy(bArr, 0, h48Var.a, 0, 10);
                    }
                    ec3Var2.f(h48Var.a, 10, z2, false);
                    ij7 c = this.S.c(z2, h48Var.a);
                    if (c != null) {
                        gj7[] gj7VarArr = c.a;
                        int length = gj7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                gj7Var = null;
                                break;
                            }
                            gj7 gj7Var2 = gj7VarArr[i11];
                            if (hs8.class.isAssignableFrom(gj7Var2.getClass())) {
                                gj7Var = (gj7) hs8.class.cast(gj7Var2);
                            }
                            gj7Var = null;
                            if (gj7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        hs8 hs8Var = (hs8) gj7Var;
                        if (hs8Var != null) {
                            System.arraycopy(hs8Var.c, 0, h48Var.a, 0, 8);
                            h48Var.N(0);
                            h48Var.M(8);
                            j2 = h48Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                ec3Var2.f = 0;
                w41 w41Var3 = this.L;
                if (w41Var3 != null) {
                    yze yzeVar2 = (yze) w41Var3.d;
                    w94 w94Var = (w94) w41Var3.b;
                    w94 a = w94Var.a();
                    a7i.q(!((a instanceof kdf) || (a instanceof st4)));
                    a7i.s(w94Var.a() == w94Var, "Can't recreate wrapped extractors. Outer type: %s", w94Var.getClass());
                    if (w94Var instanceof x8g) {
                        bl7Var = new x8g(((qq4) w41Var3.c).d, yzeVar2, (jri) w41Var3.e, w41Var3.a);
                    } else if (w94Var instanceof ob) {
                        bl7Var = new ob(0);
                    } else if (w94Var instanceof h4) {
                        bl7Var = new h4();
                    } else if (w94Var instanceof j4) {
                        bl7Var = new j4();
                    } else {
                        if (!(w94Var instanceof bl7)) {
                            une.b("Unexpected extractor type for recreation: ".concat(w94Var.getClass().getSimpleName()));
                            return ec3Var;
                        }
                        bl7Var = new bl7(0);
                    }
                    w41Var2 = new w41(bl7Var, (qq4) w41Var3.c, yzeVar2, (jri) w41Var3.e, w41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = z73Var.a;
                    Map responseHeaders = t73Var.getResponseHeaders();
                    kc3 kc3Var = this.P;
                    kc3Var.getClass();
                    qq4 qq4Var2 = this.d;
                    int a2 = zwh.a(qq4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = zwh.a((list == null || list.isEmpty()) ? ec3Var : (String) list.get(0));
                    int b = zwh.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    kc3.d(a2, arrayList2);
                    kc3.d(a3, arrayList2);
                    kc3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        kc3.d(kc3.d[i12], arrayList2);
                        i12++;
                    }
                    ec3Var2.f = 0;
                    int i14 = 0;
                    ec3 ec3Var3 = ec3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            ec3Var3.getClass();
                            w41Var = new w41(ec3Var3, qq4Var2, yzeVar, (jri) kc3Var.c, kc3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            qq4Var = qq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new h4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            qq4Var = qq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new j4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            qq4Var = qq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            shb shbVar = shb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    shb shbVar2 = (jri) kc3Var.c;
                                    boolean z3 = kc3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        pq4 pq4Var = new pq4();
                                        pq4Var.s = rj7.n("application/cea-608");
                                        list2 = Collections.singletonList(new qq4(pq4Var));
                                        i8 = 16;
                                    }
                                    String str = qq4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (rj7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (rj7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        shbVar = shbVar2;
                                    }
                                    arrayList = arrayList2;
                                    qq4Var = qq4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    yze yzeVar3 = yzeVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    yzeVar = yzeVar3;
                                    r5 = new kdf(2, r30 ^ 1, shbVar, yzeVar3, new pe(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    qq4Var = qq4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = ec3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    qq4Var = qq4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new x8g(qq4Var2.d, yzeVar, (jri) kc3Var.c, kc3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(ec3Var2);
                                int i16 = 0;
                                ec3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    w41Var = new w41(r5, qq4Var, yzeVar, (jri) kc3Var.c, kc3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                qq4Var2 = qq4Var;
                                if (ec3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    ec3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                qq4Var = qq4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                shb shbVar3 = (jri) kc3Var.c;
                                boolean z5 = kc3Var.a;
                                byte b2 = kc3Var.b;
                                if (z5) {
                                    shbVar = shbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | st4.g(b2);
                                if (list3 == null) {
                                    mp4 mp4Var = vr5.b;
                                    list3 = wd9.e;
                                }
                                i3 = intValue;
                                h4Var = new st4(shbVar, g, yzeVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            qq4Var = qq4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            h4Var = new bl7(0, 0L);
                        }
                        r5 = h4Var;
                        r5.getClass();
                        z = r5.c(ec3Var2);
                        int i162 = 0;
                        ec3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    w41Var2 = w41Var;
                }
                w41 w41Var4 = w41Var2;
                this.W = w41Var4;
                w94 a4 = ((w94) w41Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof h4) || (a4 instanceof j4) || (a4 instanceof bl7)) {
                    gl5 gl5Var = this.X;
                    long b3 = j2 != j ? yzeVar.b(j2) : j3;
                    if (gl5Var.q0 != b3) {
                        gl5Var.q0 = b3;
                        fl5[] fl5VarArr = gl5Var.P;
                        int length2 = fl5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            fl5 fl5Var = fl5VarArr[i18];
                            if (fl5Var.I != b3) {
                                fl5Var.I = b3;
                                fl5Var.C = true;
                            }
                        }
                    }
                } else {
                    gl5 gl5Var2 = this.X;
                    if (gl5Var2.q0 != j4) {
                        gl5Var2.q0 = j4;
                        fl5[] fl5VarArr2 = gl5Var2.P;
                        int length3 = fl5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            fl5 fl5Var2 = fl5VarArr2[i19];
                            if (fl5Var2.I != j4) {
                                fl5Var2.I = j4;
                                fl5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((w94) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            gl5 gl5Var3 = this.X;
            ht3 ht3Var = gl5Var3.r0;
            ht3 ht3Var2 = this.R;
            if (!Objects.equals(ht3Var, ht3Var2)) {
                gl5Var3.r0 = ht3Var2;
                int i20 = i;
                while (true) {
                    fl5[] fl5VarArr3 = gl5Var3.P;
                    if (i20 >= fl5VarArr3.length) {
                        break;
                    }
                    if (gl5Var3.i0[i20]) {
                        fl5 fl5Var3 = fl5VarArr3[i20];
                        fl5Var3.L = ht3Var2;
                        fl5Var3.C = true;
                    }
                    i20++;
                }
            }
            return ec3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
