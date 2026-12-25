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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class ct5 extends rz6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final kc3 J;
    public final qc3 K;
    public final o61 L;
    public final boolean M;
    public final boolean N;
    public final kcc O;
    public final bh3 P;
    public final List Q;
    public final by3 R;
    public final dy5 S;
    public final yd8 T;
    public final boolean U;
    public final boolean V;
    public o61 W;
    public cu5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public zp9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public ct5(bh3 bh3Var, kc3 kc3Var, qc3 qc3Var, gx4 gx4Var, boolean z, kc3 kc3Var2, qc3 qc3Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, kcc kccVar, by3 by3Var, o61 o61Var, dy5 dy5Var, yd8 yd8Var, boolean z6, boolean z7, jw8 jw8Var, String str) {
        super(kc3Var, qc3Var, gx4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = qc3Var2;
        this.J = kc3Var2;
        this.Z = qc3Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = kccVar;
        this.N = z4;
        this.P = bh3Var;
        this.Q = list;
        this.R = by3Var;
        this.L = o61Var;
        this.S = dy5Var;
        this.T = yd8Var;
        this.f0 = z6;
        this.H = z7;
        zv4 zv4Var = x06.b;
        this.c0 = zp9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] e(String str) {
        if (ife.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // tn6
    public final void a() {
        o61 o61Var;
        this.X.getClass();
        if (this.W == null && (o61Var = this.L) != null) {
            rf4 a = ((rf4) o61Var.b).a();
            if ((a instanceof gqc) || (a instanceof l05)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        qc3 qc3Var = this.K;
        kc3 kc3Var = this.J;
        if (this.Z) {
            kc3Var.getClass();
            qc3Var.getClass();
            d(kc3Var, qc3Var, this.V);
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

    public final void d(kc3 kc3Var, qc3 qc3Var, boolean z) {
        qc3 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = qc3Var;
        } else {
            b = qc3Var.b(i);
            z2 = false;
        }
        try {
            vg3 h = h(kc3Var, b);
            if (z2) {
                h.i(this.Y, false);
            }
            while (!this.a0 && ((rf4) this.W.b).b(h, o61.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = qc3Var.f;
                            if (j != -1 && h.d >= qc3Var.e + j) {
                                throw be8.a(null, e);
                            }
                            throw e;
                        }
                        ((rf4) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (h.d - qc3Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            w4f.a(kc3Var);
            throw th;
        }
        w4f.a(kc3Var);
    }

    public final int f(int i) {
        tjf.q(!this.f0);
        zp9 zp9Var = this.c0;
        if (i >= zp9Var.d) {
            return 0;
        }
        return ((Integer) zp9Var.get(i)).intValue();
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
    
        if (((e39) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [rf4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, rf4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final vg3 h(kc3 kc3Var, qc3 qc3Var) {
        int i;
        vg3 vg3Var;
        long j;
        long j2;
        long j3;
        long j4;
        o61 o61Var;
        o61 o61Var2;
        int i2;
        int i3;
        gx4 gx4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        rf4 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        rf4 vu7Var;
        at7 at7Var;
        long j5 = this.h;
        kcc kccVar = this.O;
        long open = kc3Var.open(qc3Var);
        try {
            kccVar.h(j5, this.M);
            vg3 vg3Var2 = new vg3(kc3Var, qc3Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                yd8 yd8Var = this.T;
                vg3Var2.f = 0;
                try {
                    yd8Var.K(10);
                    vg3Var2.h(yd8Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    vg3Var = null;
                    j = -9223372036854775807L;
                }
                if (yd8Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    vg3Var = null;
                    j = -9223372036854775807L;
                } else {
                    yd8Var.O(3);
                    int z2 = yd8Var.z();
                    int i10 = z2 + 10;
                    vg3Var = null;
                    byte[] bArr = yd8Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        yd8Var.K(i10);
                        System.arraycopy(bArr, 0, yd8Var.a, 0, 10);
                    }
                    vg3Var2.h(yd8Var.a, 10, z2, false);
                    ct7 c = this.S.c(z2, yd8Var.a);
                    if (c != null) {
                        at7[] at7VarArr = c.a;
                        int length = at7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                at7Var = null;
                                break;
                            }
                            at7 at7Var2 = at7VarArr[i11];
                            if (e39.class.isAssignableFrom(at7Var2.getClass())) {
                                at7Var = (at7) e39.class.cast(at7Var2);
                            }
                            at7Var = null;
                            if (at7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        e39 e39Var = (e39) at7Var;
                        if (e39Var != null) {
                            System.arraycopy(e39Var.c, 0, yd8Var.a, 0, 8);
                            yd8Var.N(0);
                            yd8Var.M(8);
                            j2 = yd8Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                vg3Var2.f = 0;
                o61 o61Var3 = this.L;
                if (o61Var3 != null) {
                    kcc kccVar2 = (kcc) o61Var3.d;
                    rf4 rf4Var = (rf4) o61Var3.b;
                    rf4 a = rf4Var.a();
                    tjf.q(!((a instanceof gqc) || (a instanceof l05)));
                    tjf.s(rf4Var.a() == rf4Var, "Can't recreate wrapped extractors. Outer type: %s", rf4Var.getClass());
                    if (rf4Var instanceof mmd) {
                        vu7Var = new mmd(((gx4) o61Var3.c).d, kccVar2, (ntf) o61Var3.e, o61Var3.a);
                    } else if (rf4Var instanceof ob) {
                        vu7Var = new ob(0);
                    } else if (rf4Var instanceof f4) {
                        vu7Var = new f4();
                    } else if (rf4Var instanceof h4) {
                        vu7Var = new h4();
                    } else {
                        if (!(rf4Var instanceof vu7)) {
                            qac.g("Unexpected extractor type for recreation: ".concat(rf4Var.getClass().getSimpleName()));
                            return vg3Var;
                        }
                        vu7Var = new vu7(0);
                    }
                    o61Var2 = new o61(vu7Var, (gx4) o61Var3.c, kccVar2, (ntf) o61Var3.e, o61Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = qc3Var.a;
                    Map responseHeaders = kc3Var.getResponseHeaders();
                    bh3 bh3Var = this.P;
                    bh3Var.getClass();
                    gx4 gx4Var2 = this.d;
                    int a2 = n9f.a(gx4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = n9f.a((list == null || list.isEmpty()) ? vg3Var : (String) list.get(0));
                    int b = n9f.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    bh3.d(a2, arrayList2);
                    bh3.d(a3, arrayList2);
                    bh3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        bh3.d(bh3.d[i12], arrayList2);
                        i12++;
                    }
                    vg3Var2.f = 0;
                    int i14 = 0;
                    vg3 vg3Var3 = vg3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            vg3Var3.getClass();
                            o61Var = new o61(vg3Var3, gx4Var2, kccVar, (ntf) bh3Var.c, bh3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            gx4Var = gx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            gx4Var = gx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            gx4Var = gx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new ob(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            sxb sxbVar = sxb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    sxb sxbVar2 = (ntf) bh3Var.c;
                                    boolean z3 = bh3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        fx4 fx4Var = new fx4();
                                        fx4Var.s = lt7.n("application/cea-608");
                                        list2 = Collections.singletonList(new gx4(fx4Var));
                                        i8 = 16;
                                    }
                                    String str = gx4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (lt7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (lt7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        sxbVar = sxbVar2;
                                    }
                                    arrayList = arrayList2;
                                    gx4Var = gx4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    kcc kccVar3 = kccVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    kccVar = kccVar3;
                                    r5 = new gqc(2, r30 ^ 1, sxbVar, kccVar3, new re(i8, list2, (byte) 5));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    gx4Var = gx4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = vg3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    gx4Var = gx4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new mmd(gx4Var2.d, kccVar, (ntf) bh3Var.c, bh3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(vg3Var2);
                                int i16 = 0;
                                vg3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    o61Var = new o61(r5, gx4Var, kccVar, (ntf) bh3Var.c, bh3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                gx4Var2 = gx4Var;
                                if (vg3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    vg3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                gx4Var = gx4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                sxb sxbVar3 = (ntf) bh3Var.c;
                                boolean z5 = bh3Var.a;
                                byte b2 = bh3Var.b;
                                if (z5) {
                                    sxbVar = sxbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | l05.g(b2);
                                if (list3 == null) {
                                    zv4 zv4Var = x06.b;
                                    list3 = zp9.e;
                                }
                                i3 = intValue;
                                f4Var = new l05(sxbVar, g, kccVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            gx4Var = gx4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new vu7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(vg3Var2);
                        int i162 = 0;
                        vg3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    o61Var2 = o61Var;
                }
                o61 o61Var4 = o61Var2;
                this.W = o61Var4;
                rf4 a4 = ((rf4) o61Var4.b).a();
                if ((a4 instanceof ob) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof vu7)) {
                    cu5 cu5Var = this.X;
                    long b3 = j2 != j ? kccVar.b(j2) : j3;
                    if (cu5Var.q0 != b3) {
                        cu5Var.q0 = b3;
                        bu5[] bu5VarArr = cu5Var.P;
                        int length2 = bu5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            bu5 bu5Var = bu5VarArr[i18];
                            if (bu5Var.I != b3) {
                                bu5Var.I = b3;
                                bu5Var.C = true;
                            }
                        }
                    }
                } else {
                    cu5 cu5Var2 = this.X;
                    if (cu5Var2.q0 != j4) {
                        cu5Var2.q0 = j4;
                        bu5[] bu5VarArr2 = cu5Var2.P;
                        int length3 = bu5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            bu5 bu5Var2 = bu5VarArr2[i19];
                            if (bu5Var2.I != j4) {
                                bu5Var2.I = j4;
                                bu5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((rf4) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            cu5 cu5Var3 = this.X;
            by3 by3Var = cu5Var3.r0;
            by3 by3Var2 = this.R;
            if (!Objects.equals(by3Var, by3Var2)) {
                cu5Var3.r0 = by3Var2;
                int i20 = i;
                while (true) {
                    bu5[] bu5VarArr3 = cu5Var3.P;
                    if (i20 >= bu5VarArr3.length) {
                        break;
                    }
                    if (cu5Var3.i0[i20]) {
                        bu5 bu5Var3 = bu5VarArr3[i20];
                        bu5Var3.L = by3Var2;
                        bu5Var3.C = true;
                    }
                    i20++;
                }
            }
            return vg3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }

    @Override // tn6
    public final void i() {
        this.a0 = true;
    }
}
