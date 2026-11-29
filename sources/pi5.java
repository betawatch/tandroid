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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class pi5 extends do6 {
    public static final AtomicInteger d0 = new AtomicInteger();
    public final boolean E;
    public final int F;
    public final p83 G;
    public final v83 H;
    public final q41 I;
    public final boolean J;
    public final boolean K;
    public final wvb L;
    public final qc3 M;
    public final List N;
    public final ps3 O;
    public final pn5 P;
    public final n08 Q;
    public final boolean R;
    public final boolean S;
    public q41 T;
    public pj5 U;
    public int V;
    public boolean W;
    public volatile boolean X;
    public boolean Y;
    public bc9 Z;
    public boolean a0;
    public long b0;
    public boolean c0;
    public final int w;
    public final int x;
    public final Uri y;

    public pi5(qc3 qc3Var, p83 p83Var, v83 v83Var, np4 np4Var, boolean z, p83 p83Var2, v83 v83Var2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, wvb wvbVar, ps3 ps3Var, q41 q41Var, pn5 pn5Var, n08 n08Var, boolean z6, boolean z7, ti8 ti8Var, String str) {
        super(p83Var, v83Var, np4Var, i, obj, j, j2, j3, str);
        this.R = z;
        this.F = i2;
        this.b0 = z3 ? j2 - j : -9223372036854775807L;
        this.x = i3;
        this.H = v83Var2;
        this.G = p83Var2;
        this.W = v83Var2 != null;
        this.S = z2;
        this.y = uri;
        this.J = z5;
        this.L = wvbVar;
        this.K = z4;
        this.M = qc3Var;
        this.N = list;
        this.O = ps3Var;
        this.I = q41Var;
        this.P = pn5Var;
        this.Q = n08Var;
        this.c0 = z6;
        this.E = z7;
        iq5 iq5Var = kq5.b;
        this.Z = bc9.e;
        this.w = d0.getAndIncrement();
    }

    public static byte[] f(String str) {
        if (wud.c(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    @Override // nc6
    public final void a() {
        q41 q41Var;
        this.U.getClass();
        if (this.T == null && (q41Var = this.I) != null) {
            h94 a = ((h94) q41Var.b).a();
            if ((a instanceof k9c) || (a instanceof js4)) {
                this.T = this.I;
                this.W = false;
            }
        }
        v83 v83Var = this.H;
        p83 p83Var = this.G;
        if (this.W) {
            p83Var.getClass();
            v83Var.getClass();
            e(p83Var, v83Var, this.S);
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

    @Override // nc6
    public final void c() {
        this.X = true;
    }

    public final void e(p83 p83Var, v83 v83Var, boolean z) {
        v83 b;
        boolean z2;
        int i = this.V;
        if (z) {
            z2 = i != 0;
            b = v83Var;
        } else {
            b = v83Var.b(i);
            z2 = false;
        }
        try {
            kc3 i2 = i(p83Var, b);
            if (z2) {
                i2.m(this.V, false);
            }
            while (!this.X && ((h94) this.T.b).b(i2, q41.f) == 0) {
                try {
                    try {
                    } catch (EOFException e) {
                        if ((this.d.f & TLObject.FLAG_14) == 0) {
                            long j = v83Var.f;
                            if (j != -1 && i2.d >= v83Var.e + j) {
                                throw q08.a(null, e);
                            }
                            throw e;
                        }
                        ((h94) this.T.b).d(0L, 0L);
                    }
                } finally {
                    this.V = (int) (i2.d - v83Var.e);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th) {
            wje.a(p83Var);
            throw th;
        }
        wje.a(p83Var);
    }

    public final int g(int i) {
        kze.p(!this.c0);
        bc9 bc9Var = this.Z;
        if (i >= bc9Var.d) {
            return 0;
        }
        return ((Integer) bc9Var.get(i)).intValue();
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
    
        if (((mp8) r13).b.equals("com.apple.streaming.transportStreamTimestamp") == false) goto L22;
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
    /* JADX WARN: Type inference failed for: r5v4, types: [h94] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [h94, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final kc3 i(p83 p83Var, v83 v83Var) {
        int i;
        kc3 kc3Var;
        long j;
        long j2;
        long j3;
        long j4;
        q41 q41Var;
        q41 q41Var2;
        int i2;
        int i3;
        np4 np4Var;
        int i4;
        ArrayList arrayList;
        int i5;
        h94 f4Var;
        ?? r5;
        boolean z;
        int i6;
        int i7;
        int i8;
        ?? r30;
        h94 vj7Var;
        wh7 wh7Var;
        long j5 = this.h;
        wvb wvbVar = this.L;
        long open = p83Var.open(v83Var);
        try {
            wvbVar.h(j5, this.J);
            kc3 kc3Var2 = new kc3(p83Var, v83Var.e, open);
            int i9 = 0;
            if (this.T == null) {
                n08 n08Var = this.Q;
                kc3Var2.f = 0;
                try {
                    n08Var.K(10);
                    kc3Var2.d(n08Var.a, 0, 10, false);
                } catch (EOFException unused) {
                    kc3Var = null;
                    j = -9223372036854775807L;
                }
                if (n08Var.D() != 4801587) {
                    j2 = -9223372036854775807L;
                    kc3Var = null;
                    j = -9223372036854775807L;
                } else {
                    n08Var.O(3);
                    int z2 = n08Var.z();
                    int i10 = z2 + 10;
                    kc3Var = null;
                    byte[] bArr = n08Var.a;
                    j = -9223372036854775807L;
                    if (i10 > bArr.length) {
                        n08Var.K(i10);
                        System.arraycopy(bArr, 0, n08Var.a, 0, 10);
                    }
                    kc3Var2.d(n08Var.a, 10, z2, false);
                    yh7 c = this.P.c(z2, n08Var.a);
                    if (c != null) {
                        wh7[] wh7VarArr = c.a;
                        int length = wh7VarArr.length;
                        int i11 = 0;
                        while (true) {
                            if (i11 >= length) {
                                wh7Var = null;
                                break;
                            }
                            wh7 wh7Var2 = wh7VarArr[i11];
                            if (mp8.class.isAssignableFrom(wh7Var2.getClass())) {
                                wh7Var = (wh7) mp8.class.cast(wh7Var2);
                            }
                            wh7Var = null;
                            if (wh7Var != null) {
                                break;
                            }
                            i11++;
                        }
                        mp8 mp8Var = (mp8) wh7Var;
                        if (mp8Var != null) {
                            System.arraycopy(mp8Var.c, 0, n08Var.a, 0, 8);
                            n08Var.N(0);
                            n08Var.M(8);
                            j2 = n08Var.u() & 8589934591L;
                        }
                    }
                    j2 = j;
                }
                kc3Var2.f = 0;
                q41 q41Var3 = this.I;
                if (q41Var3 != null) {
                    wvb wvbVar2 = (wvb) q41Var3.d;
                    h94 h94Var = (h94) q41Var3.b;
                    h94 a = h94Var.a();
                    kze.p(!((a instanceof k9c) || (a instanceof js4)));
                    boolean z3 = h94Var.a() == h94Var;
                    Class<?> cls = h94Var.getClass();
                    if (!z3) {
                        okb.g(p2f.a("Can't recreate wrapped extractors. Outer type: %s", cls));
                        return kc3Var;
                    }
                    if (h94Var instanceof z2d) {
                        vj7Var = new z2d(((np4) q41Var3.c).d, wvbVar2, (dmf) q41Var3.e, q41Var3.a);
                    } else if (h94Var instanceof lb) {
                        vj7Var = new lb(0);
                    } else if (h94Var instanceof f4) {
                        vj7Var = new f4();
                    } else if (h94Var instanceof h4) {
                        vj7Var = new h4();
                    } else {
                        if (!(h94Var instanceof vj7)) {
                            okb.g("Unexpected extractor type for recreation: ".concat(h94Var.getClass().getSimpleName()));
                            return kc3Var;
                        }
                        vj7Var = new vj7(0);
                    }
                    q41Var2 = new q41(vj7Var, (np4) q41Var3.c, wvbVar2, (dmf) q41Var3.e, q41Var3.a);
                    j3 = j5;
                    i = 0;
                    j4 = 0;
                } else {
                    Uri uri = v83Var.a;
                    Map responseHeaders = p83Var.getResponseHeaders();
                    qc3 qc3Var = this.M;
                    qc3Var.getClass();
                    np4 np4Var2 = this.d;
                    int a2 = noe.a(np4Var2.t);
                    List list = (List) responseHeaders.get("Content-Type");
                    int a3 = noe.a((list == null || list.isEmpty()) ? kc3Var : (String) list.get(0));
                    int b = noe.b(uri);
                    ArrayList arrayList2 = new ArrayList(7);
                    qc3.d(a2, arrayList2);
                    qc3.d(a3, arrayList2);
                    qc3.d(b, arrayList2);
                    int i12 = 0;
                    for (int i13 = 7; i12 < i13; i13 = 7) {
                        qc3.d(qc3.d[i12], arrayList2);
                        i12++;
                    }
                    kc3Var2.f = 0;
                    int i14 = 0;
                    kc3 kc3Var3 = kc3Var;
                    while (true) {
                        if (i14 >= arrayList2.size()) {
                            j3 = j5;
                            i = i9;
                            j4 = 0;
                            kc3Var3.getClass();
                            q41Var = new q41(kc3Var3, np4Var2, wvbVar, (dmf) qc3Var.c, qc3Var.a);
                            break;
                        }
                        int intValue = ((Integer) arrayList2.get(i14)).intValue();
                        if (intValue == 0) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new f4();
                        } else if (intValue == 1) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new h4();
                        } else if (intValue == 2) {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new lb(0);
                        } else if (intValue != 7) {
                            List list2 = this.N;
                            qhb qhbVar = qhb.B;
                            j3 = j5;
                            if (intValue != 8) {
                                if (intValue == 11) {
                                    int i15 = a3;
                                    qhb qhbVar2 = (dmf) qc3Var.c;
                                    boolean z4 = qc3Var.a;
                                    if (list2 != null) {
                                        i8 = 48;
                                    } else {
                                        mp4 mp4Var = new mp4();
                                        mp4Var.s = hi7.n("application/cea-608");
                                        list2 = Collections.singletonList(new np4(mp4Var));
                                        i8 = 16;
                                    }
                                    String str = np4Var2.l;
                                    if (TextUtils.isEmpty(str)) {
                                        r30 = z4;
                                    } else {
                                        boolean z5 = z4;
                                        if (hi7.b(str, "audio/mp4a-latm") == null) {
                                            i8 |= 2;
                                        }
                                        r30 = z5;
                                        if (hi7.b(str, "video/avc") == null) {
                                            i8 |= 4;
                                            r30 = z5;
                                        }
                                    }
                                    if (r30 != 0) {
                                        qhbVar = qhbVar2;
                                    }
                                    arrayList = arrayList2;
                                    np4Var = np4Var2;
                                    i4 = a2;
                                    i5 = i14;
                                    j4 = 0;
                                    wvb wvbVar3 = wvbVar;
                                    i2 = i15;
                                    i3 = intValue;
                                    wvbVar = wvbVar3;
                                    r5 = new k9c(2, r30 ^ 1, qhbVar, wvbVar3, new ee(i8, list2, (byte) 6));
                                } else if (intValue != 13) {
                                    i2 = a3;
                                    i3 = intValue;
                                    np4Var = np4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    r5 = kc3Var;
                                    j4 = 0;
                                } else {
                                    i3 = intValue;
                                    np4Var = np4Var2;
                                    i4 = a2;
                                    arrayList = arrayList2;
                                    i5 = i14;
                                    j4 = 0;
                                    r5 = new z2d(np4Var2.d, wvbVar, (dmf) qc3Var.c, qc3Var.a);
                                    i2 = a3;
                                }
                                r5.getClass();
                                z = r5.c(kc3Var2);
                                int i16 = 0;
                                kc3Var2.f = 0;
                                if (!z) {
                                    i = i16;
                                    q41Var = new q41(r5, np4Var, wvbVar, (dmf) qc3Var.c, qc3Var.a);
                                    break;
                                }
                                int i17 = i16;
                                np4Var2 = np4Var;
                                if (kc3Var3 == null && ((i6 = i3) == i4 || i6 == i2 || i6 == b || i6 == 11)) {
                                    kc3Var3 = r5;
                                }
                                a2 = i4;
                                i14 = i5 + 1;
                                i9 = i17;
                                arrayList2 = arrayList;
                                a3 = i2;
                                j5 = j3;
                            } else {
                                i2 = a3;
                                np4Var = np4Var2;
                                i4 = a2;
                                arrayList = arrayList2;
                                i5 = i14;
                                List list3 = list2;
                                j4 = 0;
                                qhb qhbVar3 = (dmf) qc3Var.c;
                                boolean z6 = qc3Var.a;
                                byte b2 = qc3Var.b;
                                if (z6) {
                                    qhbVar = qhbVar3;
                                    i7 = 4;
                                } else {
                                    i7 = 36;
                                }
                                int g = i7 | js4.g(b2);
                                if (list3 == null) {
                                    iq5 iq5Var = kq5.b;
                                    list3 = bc9.e;
                                }
                                i3 = intValue;
                                f4Var = new js4(qhbVar, g, wvbVar, list3, null);
                            }
                        } else {
                            j3 = j5;
                            i2 = a3;
                            i3 = intValue;
                            np4Var = np4Var2;
                            i4 = a2;
                            arrayList = arrayList2;
                            i5 = i14;
                            j4 = 0;
                            f4Var = new vj7(0, 0L);
                        }
                        r5 = f4Var;
                        r5.getClass();
                        z = r5.c(kc3Var2);
                        int i162 = 0;
                        kc3Var2.f = 0;
                        if (!z) {
                        }
                    }
                    q41Var2 = q41Var;
                }
                q41 q41Var4 = q41Var2;
                this.T = q41Var4;
                h94 a4 = ((h94) q41Var4.b).a();
                if ((a4 instanceof lb) || (a4 instanceof f4) || (a4 instanceof h4) || (a4 instanceof vj7)) {
                    pj5 pj5Var = this.U;
                    long b3 = j2 != j ? wvbVar.b(j2) : j3;
                    if (pj5Var.n0 != b3) {
                        pj5Var.n0 = b3;
                        oj5[] oj5VarArr = pj5Var.M;
                        int length2 = oj5VarArr.length;
                        for (int i18 = i; i18 < length2; i18++) {
                            oj5 oj5Var = oj5VarArr[i18];
                            if (oj5Var.I != b3) {
                                oj5Var.I = b3;
                                oj5Var.C = true;
                            }
                        }
                    }
                } else {
                    pj5 pj5Var2 = this.U;
                    if (pj5Var2.n0 != j4) {
                        pj5Var2.n0 = j4;
                        oj5[] oj5VarArr2 = pj5Var2.M;
                        int length3 = oj5VarArr2.length;
                        for (int i19 = i; i19 < length3; i19++) {
                            oj5 oj5Var2 = oj5VarArr2[i19];
                            if (oj5Var2.I != j4) {
                                oj5Var2.I = j4;
                                oj5Var2.C = true;
                            }
                        }
                    }
                }
                this.U.O.clear();
                ((h94) this.T.b).f(this.U);
            } else {
                i = 0;
            }
            pj5 pj5Var3 = this.U;
            ps3 ps3Var = pj5Var3.o0;
            ps3 ps3Var2 = this.O;
            if (!Objects.equals(ps3Var, ps3Var2)) {
                pj5Var3.o0 = ps3Var2;
                int i20 = i;
                while (true) {
                    oj5[] oj5VarArr3 = pj5Var3.M;
                    if (i20 >= oj5VarArr3.length) {
                        break;
                    }
                    if (pj5Var3.f0[i20]) {
                        oj5 oj5Var3 = oj5VarArr3[i20];
                        oj5Var3.L = ps3Var2;
                        oj5Var3.C = true;
                    }
                    i20++;
                }
            }
            return kc3Var2;
        } catch (InterruptedException unused2) {
            throw new InterruptedIOException();
        } catch (TimeoutException e) {
            throw new IOException(e);
        }
    }
}
