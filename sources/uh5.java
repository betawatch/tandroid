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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class uh5 extends kn6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final q73 G;
    public final w73 H;
    public final r31 I;
    public final boolean J;
    public final boolean K;
    public final kvb L;
    public final rb3 M;
    public final List N;
    public final rr3 O;
    public final um5 P;
    public final b08 Q;
    public final boolean R;
    public final boolean S;
    public r31 T;
    public ui5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public rb9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public uh5(rb3 rb3Var, q73 q73Var, w73 w73Var, ip4 ip4Var, boolean z, q73 q73Var2, w73 w73Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, kvb kvbVar, rr3 rr3Var, r31 r31Var, um5 um5Var, b08 b08Var, boolean z6, boolean z7, ki8 ki8Var, String str) {
        super(q73Var, w73Var, ip4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = w73Var2;
        this.G = q73Var2;
        this.W = w73Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = kvbVar;
        this.K = z4;
        this.M = rb3Var;
        this.N = list;
        this.O = rr3Var;
        this.I = r31Var;
        this.P = um5Var;
        this.Q = b08Var;
        this.c0 = z6;
        this.E = z7;
        mp5 mp5Var = op5.b;
        this.Z = rb9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (gud.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // sb6
    public final void a() {
        r31 r31Var;
        this.U.getClass();
        if (this.T == null && (r31Var = this.I) != null) {
            n84 a = ((n84) r31Var.b).a();
            if ((a instanceof z8c) || (a instanceof es4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        w73 w73Var = this.H;
        q73 q73Var = this.G;
        if (this.W) {
            q73Var.getClass();
            w73Var.getClass();
            e(q73Var, w73Var, this.S);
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

    @Override // sb6
    public final void c() {
        this.X = true;
    }

    public final void e(q73 q73Var, w73 w73Var, boolean z) {
        w73 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = w73Var;
        } else {
            b = w73Var.b(i);
            z2 = false;
        }
        try {
            lb3 i2 = i(q73Var, b);
            if (z2) {
                i2.m(this.V, false);
            }
            while (!this.X && ((n84) this.T.b).b(i2, r31.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = w73Var.f;
                            if (j != -1 && i2.d >= w73Var.e + j) {
                                throw e08.a(null, e);
                            }
                            throw e;
                        }
                        ((n84) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - w73Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            ije.a(q73Var);
            throw th;
        }
        ije.a(q73Var);
    }

    public final int g(int i) {
        yye.p(!this.c0);
        rb9 rb9Var = this.Z;
        if (i >= rb9Var.d) {
            return 0;
        }
        return ((Integer) rb9Var.get(i)).intValue();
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
    
        if (((dp8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [n84] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object, n84] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final lb3 i(q73 q73Var, w73 w73Var) {
        int i;
        lb3 lb3Var;
        long j;
        long j2;
        long j3;
        long j4;
        r31 r31Var;
        r31 r31Var2;
        int i2;
        int i3;
        ip4 ip4Var;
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
        n84 aj7Var;
        ah7 ah7Var;
        long j5 = this.h;
        kvb kvbVar = this.L;
        long open = q73Var.open(w73Var);
        try {
            kvbVar.h(j5, this.J);
            lb3 lb3Var2 = new lb3(q73Var, w73Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                b08 b08Var = this.Q;
                lb3Var2.f = 0;
                try {
                    b08Var.K(10);
                    lb3Var2.d(b08Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    lb3Var = null;
                    j = -9223372036854775807L;
                }
                if (b08Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    lb3Var = null;
                    j = -9223372036854775807L;
                } else {
                    b08Var.O(3);
                    int z2 = b08Var.z();
                    int i10 = z2 + 10;
                    lb3Var = null;
                    byte[] bArr = b08Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        b08Var.K(i10);
                        System.arraycopy(bArr, 0, b08Var.a, 0, 10);
                    }
                    lb3Var2.d(b08Var.a, 10, z2, false);
                    ch7 c = this.P.c(z2, b08Var.a);
                    if (c != null) {
                        ah7[] ah7VarArr = c.a;
                        int length = ah7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                ah7Var = null;
                                break;
                            }
                            ah7 ah7Var2 = ah7VarArr[i11];
                            if (dp8.class.isAssignableFrom(ah7Var2.getClass())) {
                                ah7Var = (ah7) dp8.class.cast(ah7Var2);
                            }
                            ah7Var = null;
                            if (ah7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        dp8 dp8Var = (dp8) ah7Var;
                        if (dp8Var != null) {
                            System.arraycopy(dp8Var.c, 0, b08Var.a, 0, 8);
                            b08Var.N(0);
                            b08Var.M(8);
                            j2 = b08Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                lb3Var2.f = 0;
                r31 r31Var3 = this.I;
                if (r31Var3 != null) {
                    kvb kvbVar2 = (kvb) r31Var3.d;
                    n84 n84Var = (n84) r31Var3.b;
                    n84 a = n84Var.a();
                    yye.p(!((a instanceof z8c) || (a instanceof es4)));
                    boolean z3 = n84Var.a() == n84Var;
                    Class<?> cls = n84Var.getClass();
                    if (!z3) {
                        wtb.i(d2f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return lb3Var;
                    }
                    if (n84Var instanceof p2d) {
                        aj7Var = new p2d(((ip4) r31Var3.c).d, kvbVar2, (rlf) r31Var3.e, r31Var3.a);
                    } else if (n84Var instanceof kb) {
                        aj7Var = new kb(0);
                    } else if (n84Var instanceof f4) {
                        aj7Var = new f4();
                    } else if (n84Var instanceof h4) {
                        aj7Var = new h4();
                    } else {
                        if (!(n84Var instanceof aj7)) {
                            wtb.i("Unexpected extractor type for recreation: ".concat(n84Var.getClass().getSimpleName()));
                            return lb3Var;
                        }
                        aj7Var = new aj7(0);
                    }
                    r31Var2 = new r31(aj7Var, (ip4) r31Var3.c, kvbVar2, (rlf) r31Var3.e, r31Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = w73Var.a;
                    Map responseHeaders = q73Var.getResponseHeaders();
                    rb3 rb3Var = this.M;
                    rb3Var.getClass();
                    ip4 ip4Var2 = this.d;
                    int a2 = wne.a(ip4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = wne.a((list == null || list.isEmpty()) ? lb3Var : (String) list.get(0));
                    int b = wne.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    rb3.d(a2, arrayList2);
                    rb3.d(a3, arrayList2);
                    rb3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        rb3.d(rb3.d[i12], arrayList2);
                        i12++;
                    }
                    lb3Var2.f = 0;
                    int i14 = 0;
                    lb3 lb3Var3 = lb3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            lb3Var3.getClass();
                            r31Var = new r31(lb3Var3, ip4Var2, kvbVar, (rlf) rb3Var.c, rb3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ip4Var = ip4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ip4Var = ip4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ip4Var = ip4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new kb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            ghb ghbVar = ghb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    ghb ghbVar2 = (rlf) rb3Var.c;
                                    boolean z4 = rb3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        hp4 hp4Var = new hp4();
                                        hp4Var.s = lh7.n("application/cea-608");
                                        list2 = Collections.singletonList(new ip4(hp4Var));
                                        i8 = 16;
                                    }
                                    String str = ip4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (lh7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (lh7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        ghbVar = ghbVar2;
                                    }
                                    arrayList = arrayList2;
                                    ip4Var = ip4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    kvb kvbVar3 = kvbVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    kvbVar = kvbVar3;
                                    r5 = new z8c(2, r30 ^ 1, ghbVar, kvbVar3, new dd(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    ip4Var = ip4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = lb3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    ip4Var = ip4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new p2d(ip4Var2.d, kvbVar, (rlf) rb3Var.c, rb3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(lb3Var2);
                                int i16 = 0;
                                lb3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    r31Var = new r31(r5, ip4Var, kvbVar, (rlf) rb3Var.c, rb3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                ip4Var2 = ip4Var;
                                if (lb3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    lb3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                ip4Var = ip4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                ghb ghbVar3 = (rlf) rb3Var.c;
                                boolean z6 = rb3Var.a;
                                byte b2 = rb3Var.b;
                                if (z6) {
                                    ghbVar = ghbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | es4.g(b2);
                                if (list3 == null) {
                                    mp5 mp5Var = op5.b;
                                    list3 = rb9.e;
                                }
                                i3 = intValue;
                                f4Var = new es4(ghbVar, g, kvbVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            ip4Var = ip4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new aj7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(lb3Var2);
                        int i162 = 0;
                        lb3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    r31Var2 = r31Var;
                }
                r31 r31Var4 = r31Var2;
                this.T = r31Var4;
                n84 a4 = ((n84) r31Var4.b).a();
                if ((a4 instanceof kb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof aj7)) {
                    ui5 ui5Var = this.U;
                    long b3 = j2 != j ? kvbVar.b(j2) : j3;
                    if (ui5Var.n0 != b3) {
                        ui5Var.n0 = b3;
                        ti5[] ti5VarArr = ui5Var.M;
                        int length2 = ti5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            ti5 ti5Var = ti5VarArr[i18];
                            if (ti5Var.I != b3) {
                                ti5Var.I = b3;
                                ti5Var.C = true;
                            }
                        }
                    }
                } else {
                    ui5 ui5Var2 = this.U;
                    if (ui5Var2.n0 != j4) {
                        ui5Var2.n0 = j4;
                        ti5[] ti5VarArr2 = ui5Var2.M;
                        int length3 = ti5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            ti5 ti5Var2 = ti5VarArr2[i19];
                            if (ti5Var2.I != j4) {
                                ti5Var2.I = j4;
                                ti5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((n84) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            ui5 ui5Var3 = this.U;
            rr3 rr3Var = ui5Var3.o0;
            rr3 rr3Var2 = this.O;
            if (!Objects.equals(rr3Var, rr3Var2)) {
                ui5Var3.o0 = rr3Var2;
                int i20 = i;
                while (true) {
                    ti5[] ti5VarArr3 = ui5Var3.M;
                    if (i20 >= ti5VarArr3.length) {
                        break;
                    }
                    if (ui5Var3.f0[i20]) {
                        ti5 ti5Var3 = ti5VarArr3[i20];
                        ti5Var3.L = rr3Var2;
                        ti5Var3.C = true;
                    }
                    i20++;
                }
            }
            return lb3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
