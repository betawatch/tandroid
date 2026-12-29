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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class kn5 extends hu6 {
    public static final AtomicInteger g0 = new AtomicInteger();
    public final boolean H;
    public final int I;
    public final i93 J;
    public final o93 K;
    public final i51 L;
    public final boolean M;
    public final boolean N;
    public final bre O;
    public final ae3 P;
    public final List Q;
    public final xu3 R;
    public final ls5 S;
    public final r88 T;
    public final boolean U;
    public final boolean V;
    public i51 W;
    public ko5 X;
    public int Y;
    public boolean Z;
    public volatile boolean a0;
    public boolean b0;
    public gj9 c0;
    public boolean d0;
    public long e0;
    public boolean f0;
    public final int w;
    public final int x;
    public final Uri y;

    public kn5(ae3 ae3Var, i93 i93Var, o93 o93Var, et4 et4Var, boolean z, i93 i93Var2, o93 o93Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, bre breVar, xu3 xu3Var, i51 i51Var, ls5 ls5Var, r88 r88Var, boolean z6, boolean z7, mq8 mq8Var, String str) {
        super(i93Var, o93Var, et4Var, i, obj, j, j2, j3, str);
        this.U = z;
        this.I = i2;
        this.e0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.K = o93Var2;
        this.J = i93Var2;
        this.Z = o93Var2 != null;
        this.V = z2;
        this.y = uri;
        this.M = z5;
        this.O = breVar;
        this.N = z4;
        this.P = ae3Var;
        this.Q = list;
        this.R = xu3Var;
        this.L = i51Var;
        this.S = ls5Var;
        this.T = r88Var;
        this.f0 = z6;
        this.H = z7;
        yr4 yr4Var = fv5.b;
        this.c0 = gj9.e;
        this.w = g0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (aug.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // nh6
    public final void a() {
        i51 i51Var;
        this.X.getClass();
        if (this.W == null && (i51Var = this.L) != null) {
            xb4 a = ((xb4) i51Var.b).a();
            if ((a instanceof e5f) || (a instanceof iw4)) {
                this.W = this.L;
                this.Z = false;
            }
        }
        o93 o93Var = this.K;
        i93 i93Var = this.J;
        if (this.Z) {
            i93Var.getClass();
            o93Var.getClass();
            d(i93Var, o93Var, this.V);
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

    public final void d(i93 i93Var, o93 o93Var, boolean z) {
        o93 b;
        boolean z2;
        int i = this.Y;
        if (z) {
            z2 = i != 0;
            b = o93Var;
        } else {
            b = o93Var.b(i);
            z2 = false;
        }
        try {
            td3 i2 = i(i93Var, b);
            if (z2) {
                i2.h(this.Y, false);
            }
            while (!this.a0 && ((xb4) this.W.b).b(i2, i51.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = o93Var.f;
                            if (j != -1 && i2.d >= o93Var.e + j) {
                                throw u88.a(null, e);
                            }
                            throw e;
                        }
                        ((xb4) this.W.b).d(0L, 0L);
                    }
                } finally {
                    this.Y = (int) (i2.d - o93Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            zjh.a(i93Var);
            throw th;
        }
        zjh.a(i93Var);
    }

    @Override // nh6
    public final void e() {
        this.a0 = true;
    }

    public final int g(int i) {
        wyh.q(!this.f0);
        gj9 gj9Var = this.c0;
        if (i >= gj9Var.d) {
            return 0;
        }
        return ((Integer) gj9Var.get(i)).intValue();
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
    
        if (((gx8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [xb4] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, xb4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final td3 i(i93 i93Var, o93 o93Var) {
        int i;
        td3 td3Var;
        long j;
        long j2;
        long j3;
        long j4;
        i51 i51Var;
        i51 i51Var2;
        int i2;
        int i3;
        et4 et4Var;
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
        xb4 hp7Var;
        mn7 mn7Var;
        long j5 = this.h;
        bre breVar = this.O;
        long open = i93Var.open(o93Var);
        try {
            breVar.h(j5, this.M);
            td3 td3Var2 = new td3(i93Var, o93Var.e, open);
            int i9 = 0;
            if (this.W == null) {
                r88 r88Var = this.T;
                td3Var2.f = 0;
                try {
                    r88Var.K(10);
                    td3Var2.i(r88Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    td3Var = null;
                    j = -9223372036854775807L;
                }
                if (r88Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    td3Var = null;
                    j = -9223372036854775807L;
                } else {
                    r88Var.O(3);
                    int z2 = r88Var.z();
                    int i10 = z2 + 10;
                    td3Var = null;
                    byte[] bArr = r88Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        r88Var.K(i10);
                        System.arraycopy(bArr, 0, r88Var.a, 0, 10);
                    }
                    td3Var2.i(r88Var.a, 10, z2, false);
                    on7 c = this.S.c(z2, r88Var.a);
                    if (c != null) {
                        mn7[] mn7VarArr = c.a;
                        int length = mn7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                mn7Var = null;
                                break;
                            }
                            mn7 mn7Var2 = mn7VarArr[i11];
                            if (gx8.class.isAssignableFrom(mn7Var2.getClass())) {
                                mn7Var = (mn7) gx8.class.cast(mn7Var2);
                            }
                            mn7Var = null;
                            if (mn7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        gx8 gx8Var = (gx8) mn7Var;
                        if (gx8Var != null) {
                            System.arraycopy(gx8Var.c, 0, r88Var.a, 0, 8);
                            r88Var.N(0);
                            r88Var.M(8);
                            j2 = r88Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                td3Var2.f = 0;
                i51 i51Var3 = this.L;
                if (i51Var3 != null) {
                    bre breVar2 = (bre) i51Var3.d;
                    xb4 xb4Var = (xb4) i51Var3.b;
                    xb4 a = xb4Var.a();
                    wyh.q(!((a instanceof e5f) || (a instanceof iw4)));
                    wyh.s(xb4Var.a() == xb4Var, "Can't recreate wrapped extractors. Outer type: %s", xb4Var.getClass());
                    if (xb4Var instanceof f1g) {
                        hp7Var = new f1g(((et4) i51Var3.c).d, breVar2, (yji) i51Var3.e, i51Var3.a);
                    } else if (xb4Var instanceof mb) {
                        hp7Var = new mb(0);
                    } else if (xb4Var instanceof f4) {
                        hp7Var = new f4();
                    } else if (xb4Var instanceof h4) {
                        hp7Var = new h4();
                    } else {
                        if (!(xb4Var instanceof hp7)) {
                            rfe.b("Unexpected extractor type for recreation: ".concat(xb4Var.getClass().getSimpleName()));
                            return td3Var;
                        }
                        hp7Var = new hp7(0);
                    }
                    i51Var2 = new i51(hp7Var, (et4) i51Var3.c, breVar2, (yji) i51Var3.e, i51Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = o93Var.a;
                    Map responseHeaders = i93Var.getResponseHeaders();
                    ae3 ae3Var = this.P;
                    ae3Var.getClass();
                    et4 et4Var2 = this.d;
                    int a2 = ooh.a(et4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = ooh.a((list == null || list.isEmpty()) ? td3Var : (String) list.get(0));
                    int b = ooh.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    ae3.d(a2, arrayList2);
                    ae3.d(a3, arrayList2);
                    ae3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        ae3.d(ae3.d[i12], arrayList2);
                        i12++;
                    }
                    td3Var2.f = 0;
                    int i14 = 0;
                    td3 td3Var3 = td3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            td3Var3.getClass();
                            i51Var = new i51(td3Var3, et4Var2, breVar, (yji) ae3Var.c, ae3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            et4Var = et4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            et4Var = et4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            et4Var = et4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new mb(0);
                        } else if (intValue != 7) {
                            List list2 = this.Q;
                            dpb dpbVar = dpb.E;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    dpb dpbVar2 = (yji) ae3Var.c;
                                    boolean z3 = ae3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        dt4 dt4Var = new dt4();
                                        dt4Var.s = xn7.n("application/cea-608");
                                        list2 = Collections.singletonList(new et4(dt4Var));
                                        i8 = 16;
                                    }
                                    String str = et4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z3;
                                    } else {
                                        boolean z4 = z3;
                                        if (xn7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z4;
                                        if (xn7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z4;
                                        }
                                    }
                                    if (r30 != 0) {
                                        dpbVar = dpbVar2;
                                    }
                                    arrayList = arrayList2;
                                    et4Var = et4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    bre breVar3 = breVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    breVar = breVar3;
                                    r5 = new e5f(2, r30 ^ 1, dpbVar, breVar3, new ne(i8, list2, (byte) 5));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    et4Var = et4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = td3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    et4Var = et4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new f1g(et4Var2.d, breVar, (yji) ae3Var.c, ae3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(td3Var2);
                                int i16 = 0;
                                td3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    i51Var = new i51(r5, et4Var, breVar, (yji) ae3Var.c, ae3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                et4Var2 = et4Var;
                                if (td3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    td3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                et4Var = et4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                dpb dpbVar3 = (yji) ae3Var.c;
                                boolean z5 = ae3Var.a;
                                byte b2 = ae3Var.b;
                                if (z5) {
                                    dpbVar = dpbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | iw4.g(b2);
                                if (list3 == null) {
                                    yr4 yr4Var = fv5.b;
                                    list3 = gj9.e;
                                }
                                i3 = intValue;
                                f4Var = new iw4(dpbVar, g, breVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            et4Var = et4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new hp7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(td3Var2);
                        int i162 = 0;
                        td3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    i51Var2 = i51Var;
                }
                i51 i51Var4 = i51Var2;
                this.W = i51Var4;
                xb4 a4 = ((xb4) i51Var4.b).a();
                if ((a4 instanceof mb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof hp7)) {
                    ko5 ko5Var = this.X;
                    long b3 = j2 != j ? breVar.b(j2) : j3;
                    if (ko5Var.q0 != b3) {
                        ko5Var.q0 = b3;
                        jo5[] jo5VarArr = ko5Var.P;
                        int length2 = jo5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            jo5 jo5Var = jo5VarArr[i18];
                            if (jo5Var.I != b3) {
                                jo5Var.I = b3;
                                jo5Var.C = true;
                            }
                        }
                    }
                } else {
                    ko5 ko5Var2 = this.X;
                    if (ko5Var2.q0 != j4) {
                        ko5Var2.q0 = j4;
                        jo5[] jo5VarArr2 = ko5Var2.P;
                        int length3 = jo5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            jo5 jo5Var2 = jo5VarArr2[i19];
                            if (jo5Var2.I != j4) {
                                jo5Var2.I = j4;
                                jo5Var2.C = true;
                            }
                        }
                    }
                }
                this.X.R.clear();
                ((xb4) this.W.b).f(this.X);
            } else {
                i = 0;
            }
            ko5 ko5Var3 = this.X;
            xu3 xu3Var = ko5Var3.r0;
            xu3 xu3Var2 = this.R;
            if (!Objects.equals(xu3Var, xu3Var2)) {
                ko5Var3.r0 = xu3Var2;
                int i20 = i;
                while (true) {
                    jo5[] jo5VarArr3 = ko5Var3.P;
                    if (i20 >= jo5VarArr3.length) {
                        break;
                    }
                    if (ko5Var3.i0[i20]) {
                        jo5 jo5Var3 = jo5VarArr3[i20];
                        jo5Var3.L = xu3Var2;
                        jo5Var3.C = true;
                    }
                    i20++;
                }
            }
            return td3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
