// default package

import android.os.SystemClock;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gk2 implements t3a, hja, sh6, wh6 {
    public final r3a[] E;
    public final vj2 F;
    public bk2 G;
    public is4 H;
    public t83 I;
    public long J;
    public long K;
    public int L;
    public zh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final is4[] c;
    public final boolean[] d;
    public final fd3 e;
    public final t83 f;
    public final kq h;
    public final klf n;
    public final b57 r;
    public final t41 s;
    public final ArrayList w;
    public final List x;
    public final r3a y;

    public gk2(int i, int[] iArr, is4[] is4VarArr, fd3 fd3Var, t83 t83Var, ue3 ue3Var, long j, qu3 qu3Var, nu3 nu3Var, klf klfVar, kq kqVar, boolean z, long j2, ok9 ok9Var) {
        this.a = i;
        this.b = iArr;
        this.c = is4VarArr;
        this.e = fd3Var;
        this.f = t83Var;
        this.h = kqVar;
        this.n = klfVar;
        this.r = ok9Var != null ? new b57((Object) ok9Var, (byte) 5) : new b57("ChunkSampleStream");
        this.s = new t41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new r3a[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        r3a[] r3aVarArr = new r3a[i2];
        qu3Var.getClass();
        r3a r3aVar = new r3a(ue3Var, qu3Var, nu3Var);
        this.y = r3aVar;
        iArr2[0] = i;
        r3aVarArr[0] = r3aVar;
        int i3 = 0;
        while (i3 < length) {
            r3a r3aVar2 = new r3a(ue3Var, null, null);
            this.E[i3] = r3aVar2;
            int i4 = i3 + 1;
            r3aVarArr[i4] = r3aVar2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new vj2((Object) iArr2, (Object) r3aVarArr, (byte) 8);
        this.J = j;
        this.K = j;
        this.R = Long.MIN_VALUE;
        this.N = z;
        if (!z || j2 == -9223372036854775807L) {
            return;
        }
        this.N = false;
        this.O = j2 < j;
    }

    public final boolean A() {
        return this.J != -9223372036854775807L;
    }

    public final boolean B() {
        return ((!this.N && !this.O) || this.S || this.r.W()) ? false : true;
    }

    public final void C() {
        int D = D(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i > D) {
                return;
            }
            this.L = i + 1;
            zh0 zh0Var = (zh0) this.w.get(i);
            is4 is4Var = zh0Var.d;
            if (!is4Var.equals(this.H)) {
                this.h.i(this.a, is4Var, zh0Var.e, zh0Var.f, zh0Var.h);
            }
            this.H = is4Var;
        }
    }

    public final int D(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((zh0) arrayList.get(i2)).e(0) <= i);
        return i2 - 1;
    }

    public final void E(t83 t83Var) {
        this.I = t83Var;
        r3a r3aVar = this.y;
        r3aVar.l();
        ku3 ku3Var = r3aVar.h;
        if (ku3Var != null) {
            ku3Var.c(r3aVar.e);
            r3aVar.h = null;
            r3aVar.g = null;
        }
        for (r3a r3aVar2 : this.E) {
            r3aVar2.l();
            ku3 ku3Var2 = r3aVar2.h;
            if (ku3Var2 != null) {
                ku3Var2.c(r3aVar2.e);
                r3aVar2.h = null;
                r3aVar2.g = null;
            }
        }
        this.r.g0(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0298  */
    @Override // sh6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final th6 K(vh6 vh6Var, long j, long j2, IOException iOException, int i) {
        klf klfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        th6 th6Var;
        boolean a;
        bk2 bk2Var = (bk2) vh6Var;
        udb udbVar = bk2Var.r;
        is4 is4Var = bk2Var.d;
        long j4 = bk2Var.h;
        long j5 = udbVar.b;
        boolean z5 = bk2Var instanceof zh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && z(size)) ? false : true;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar2 = bk2Var.r;
        ph6Var.d = udbVar2.c;
        ph6Var.e = udbVar2.d;
        ph6Var.f = j2;
        ph6Var.g = j5;
        qh6 qh6Var = new qh6(ph6Var);
        spc.i0(j4);
        spc.i0(bk2Var.n);
        qd qdVar = new qd(iOException, i, (byte) 7);
        fd3 fd3Var = this.e;
        dd3[] dd3VarArr = fd3Var.h;
        yja yjaVar = fd3Var.b;
        klf klfVar2 = this.n;
        if (z6) {
            sq8 sq8Var = fd3Var.g;
            if (sq8Var != null) {
                long j6 = sq8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                tq8 tq8Var = sq8Var.e;
                if (tq8Var.f.d) {
                    if (!tq8Var.n) {
                        if (z7) {
                            if (tq8Var.h) {
                                tq8Var.n = true;
                                tq8Var.h = false;
                                y83 y83Var = (y83) tq8Var.b.a;
                                y83Var.I.removeCallbacks(y83Var.x);
                                y83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    klfVar = klfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            th6Var = b57.y;
                            if (z2) {
                                uaf.p(x(size) == bk2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (th6Var == null) {
                                klfVar.getClass();
                                long w3 = klf.w3(qdVar);
                                th6Var = w3 != -9223372036854775807L ? new th6(0, w3) : b57.E;
                            }
                            th6 th6Var2 = th6Var;
                            a = th6Var2.a();
                            this.h.s(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                klfVar.getClass();
                                this.f.f(this);
                            }
                            return th6Var2;
                        }
                        rtd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    th6Var = null;
                    if (th6Var == null) {
                    }
                    th6 th6Var22 = th6Var;
                    a = th6Var22.a();
                    this.h.s(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return th6Var22;
                }
            }
            if (!fd3Var.j.d && (bk2Var instanceof cu6) && (iOException instanceof kp5) && ((kp5) iOException).c == 404) {
                dd3 dd3Var = dd3VarArr[fd3Var.i.e(bk2Var.d)];
                long c = dd3Var.c();
                if (c != -1 && c != 0) {
                    z83 z83Var = dd3Var.d;
                    z83Var.getClass();
                    if (((cu6) bk2Var).b() > ((z83Var.c2() + dd3Var.f) + c) - 1) {
                        fd3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        klfVar = klfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        th6Var = null;
                        if (th6Var == null) {
                        }
                        th6 th6Var222 = th6Var;
                        a = th6Var222.a();
                        this.h.s(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return th6Var222;
                    }
                }
            }
            dd3 dd3Var2 = dd3VarArr[fd3Var.i.e(is4Var)];
            tm9 tm9Var = dd3Var2.b;
            gi0 gi0Var = dd3Var2.c;
            gi0 b0 = yjaVar.b0(tm9Var.b);
            if (b0 == null || gi0Var.equals(b0)) {
                aa4 aa4Var = fd3Var.i;
                lv5 lv5Var = dd3Var2.b.b;
                klfVar = klfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = aa4Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (aa4Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < lv5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((gi0) lv5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList h = yjaVar.h(lv5Var);
                for (int i5 = 0; i5 < h.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((gi0) h.get(i5)).c));
                }
                nh6 nh6Var = new nh6(false, size2, size2 - hashSet2.size(), length, i2);
                if (nh6Var.a(2) || nh6Var.a(1)) {
                    klfVar.getClass();
                    oh6 u3 = klf.u3(nh6Var, qdVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (nh6Var.a(b)) {
                            if (b == 2) {
                                aa4 aa4Var2 = fd3Var.i;
                                z4 = aa4Var2.p(aa4Var2.e(is4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = gi0Var.b;
                                    HashMap hashMap = (HashMap) yjaVar.b;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = spc.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = gi0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) yjaVar.c;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = spc.a;
                                            elapsedRealtime2 = Math.max(elapsedRealtime2, l2.longValue());
                                        }
                                        hashMap2.put(valueOf, Long.valueOf(elapsedRealtime2));
                                    }
                                    z4 = true;
                                }
                                z4 = false;
                            }
                            if (z4) {
                            }
                            th6Var = null;
                            if (th6Var == null) {
                            }
                            th6 th6Var2222 = th6Var;
                            a = th6Var2222.a();
                            this.h.s(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return th6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            klfVar = klfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            th6Var = null;
            if (th6Var == null) {
            }
            th6 th6Var22222 = th6Var;
            a = th6Var22222.a();
            this.h.s(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
            if (!a) {
            }
            return th6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        klfVar = klfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        th6Var = null;
        if (th6Var == null) {
        }
        th6 th6Var222222 = th6Var;
        a = th6Var222222.a();
        this.h.s(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, iOException, !a);
        if (!a) {
        }
        return th6Var222222;
    }

    @Override // t3a
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // wh6
    public final void b() {
        r3a r3aVar = this.y;
        r3aVar.G(true);
        ku3 ku3Var = r3aVar.h;
        if (ku3Var != null) {
            ku3Var.c(r3aVar.e);
            r3aVar.h = null;
            r3aVar.g = null;
        }
        for (r3a r3aVar2 : this.E) {
            r3aVar2.G(true);
            ku3 ku3Var2 = r3aVar2.h;
            if (ku3Var2 != null) {
                ku3Var2.c(r3aVar2.e);
                r3aVar2.h = null;
                r3aVar2.g = null;
            }
        }
        for (dd3 dd3Var : this.e.h) {
            u41 u41Var = dd3Var.a;
            if (u41Var != null) {
                u41Var.a.release();
            }
        }
        t83 t83Var = this.I;
        if (t83Var != null) {
            synchronized (t83Var) {
                sq8 sq8Var = (sq8) t83Var.E.remove(this);
                if (sq8Var != null) {
                    r3a r3aVar3 = sq8Var.a;
                    r3aVar3.G(true);
                    ku3 ku3Var3 = r3aVar3.h;
                    if (ku3Var3 != null) {
                        ku3Var3.c(null);
                        r3aVar3.h = null;
                        r3aVar3.g = null;
                    }
                }
            }
        }
    }

    @Override // sh6
    public final void d(vh6 vh6Var, long j, long j2, boolean z) {
        bk2 bk2Var = (bk2) vh6Var;
        this.G = null;
        this.M = null;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.n.getClass();
        this.h.p(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        if (z) {
            return;
        }
        if (A()) {
            this.y.G(false);
            for (r3a r3aVar : this.E) {
                r3aVar.G(false);
            }
        } else if (bk2Var instanceof zh0) {
            ArrayList arrayList = this.w;
            x(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.f(this);
    }

    @Override // t3a
    public final void f() {
        b57 b57Var = this.r;
        b57Var.f();
        this.y.C();
        if (b57Var.a0()) {
            return;
        }
        fd3 fd3Var = this.e;
        ti0 ti0Var = fd3Var.l;
        if (ti0Var != null) {
            throw ti0Var;
        }
        fd3Var.a.f();
    }

    @Override // hja
    public final boolean g() {
        return this.r.a0();
    }

    @Override // hja
    public final long h() {
        if (A()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return y().n;
    }

    @Override // t3a
    public final boolean j() {
        return !A() && this.y.A(this.S);
    }

    @Override // sh6
    public final void m(vh6 vh6Var, long j, long j2) {
        bk2 bk2Var = (bk2) vh6Var;
        this.G = null;
        fd3 fd3Var = this.e;
        dd3[] dd3VarArr = fd3Var.h;
        if (bk2Var instanceof nw5) {
            int e = fd3Var.i.e(((nw5) bk2Var).d);
            dd3 dd3Var = dd3VarArr[e];
            if (dd3Var.d == null) {
                u41 u41Var = dd3Var.a;
                u41Var.getClass();
                ck2 a = u41Var.a();
                if (a != null) {
                    tm9 tm9Var = dd3Var.b;
                    dd3VarArr[e] = new dd3(dd3Var.e, tm9Var, dd3Var.c, dd3Var.a, dd3Var.f, new jj2(a, tm9Var.c, (byte) 1));
                }
            }
        }
        sq8 sq8Var = fd3Var.g;
        if (sq8Var != null) {
            long j3 = sq8Var.d;
            if (j3 == -9223372036854775807L || bk2Var.n > j3) {
                sq8Var.d = bk2Var.n;
            }
            sq8Var.e.h = true;
        }
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        udb udbVar = bk2Var.r;
        ph6Var.d = udbVar.c;
        ph6Var.e = udbVar.d;
        ph6Var.f = j2;
        ph6Var.g = udbVar.b;
        qh6 qh6Var = new qh6(ph6Var);
        this.n.getClass();
        this.h.r(qh6Var, bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n);
        this.f.f(this);
    }

    @Override // t3a
    public final int o(long j) {
        boolean z = !this.P && B();
        if (A() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        r3a r3aVar = this.y;
        int x = r3aVar.x(j, z2);
        zh0 zh0Var = this.M;
        if (zh0Var != null) {
            x = Math.min(x, zh0Var.e(0) - r3aVar.v());
        }
        r3aVar.L(x);
        C();
        return x;
    }

    @Override // t3a
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        boolean z = !this.P && B();
        if (A() || z || this.Q) {
            return -3;
        }
        zh0 zh0Var = this.M;
        r3a r3aVar = this.y;
        if (zh0Var != null && zh0Var.e(0) <= r3aVar.v()) {
            return -3;
        }
        C();
        return r3aVar.F(fn4Var, ic3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // hja
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean t(ei6 ei6Var) {
        long j;
        List list;
        t41 t41Var;
        long j2;
        boolean z;
        dd3[] dd3VarArr;
        long j3;
        b57 b57Var;
        t41 t41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object ey2Var;
        od9 od9Var;
        long j7;
        boolean z3;
        boolean z4;
        bk2 bk2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        b57 b57Var2 = this.r;
        if (b57Var2.a0() || b57Var2.W()) {
            return false;
        }
        boolean A = A();
        if (A) {
            list = Collections.EMPTY_LIST;
            j = this.J;
        } else {
            j = y().n;
            list = this.x;
        }
        List list3 = list;
        fd3 fd3Var = this.e;
        ti0 ti0Var = fd3Var.l;
        t41 t41Var3 = this.s;
        if (ti0Var == null) {
            t41Var = t41Var3;
            long j9 = ei6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = A;
            long T = spc.T(fd3Var.j.b(fd3Var.k).b) + spc.T(fd3Var.j.a) + j;
            sq8 sq8Var = fd3Var.g;
            if (sq8Var != null) {
                tq8 tq8Var = sq8Var.e;
                p83 p83Var = tq8Var.f;
                d65 d65Var = tq8Var.b;
                if (!p83Var.d) {
                    z3 = false;
                } else if (tq8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = tq8Var.e.ceilingEntry(Long.valueOf(p83Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        y83 y83Var = (y83) d65Var.a;
                        long j11 = y83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            y83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && tq8Var.h) {
                        tq8Var.n = true;
                        tq8Var.h = false;
                        y83 y83Var2 = (y83) d65Var.a;
                        y83Var2.I.removeCallbacks(y83Var2.x);
                        y83Var2.D();
                    }
                }
            }
            long T2 = spc.T(spc.E(fd3Var.f));
            p83 p83Var2 = fd3Var.j;
            long j12 = p83Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - spc.T(j12 + p83Var2.b(fd3Var.k).b);
            cu6 cu6Var = list3.isEmpty() ? null : (cu6) xr1.p(1, list3);
            int length = fd3Var.i.length();
            du6[] du6VarArr = new du6[length];
            int i = 0;
            while (true) {
                dd3VarArr = fd3Var.h;
                if (i >= length) {
                    break;
                }
                dd3 dd3Var = dd3VarArr[i];
                z83 z83Var = dd3Var.d;
                long j13 = T3;
                long j14 = dd3Var.f;
                long j15 = dd3Var.e;
                klf klfVar = du6.z;
                if (z83Var == null) {
                    du6VarArr[i] = klfVar;
                } else {
                    z83Var.getClass();
                    long I = z83Var.I(j15, T2) + j14;
                    long b = dd3Var.b(T2);
                    if (cu6Var != null) {
                        j7 = cu6Var.b();
                    } else {
                        z83 z83Var2 = dd3Var.d;
                        z83Var2.getClass();
                        j7 = spc.j(z83Var2.K0(j, j15) + j14, I, b);
                    }
                    long j16 = j7;
                    if (j16 < I) {
                        du6VarArr[i] = klfVar;
                    } else {
                        du6VarArr[i] = new ed3(fd3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!fd3Var.j.d || dd3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = dd3VarArr[0].d(dd3VarArr[0].b(T2));
                p83 p83Var3 = fd3Var.j;
                long j19 = p83Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - spc.T(j19 + p83Var3.b(fd3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            b57Var = b57Var2;
            t41Var2 = t41Var;
            long j20 = j18;
            fd3Var.i.b(j9, j10, j3, list3, du6VarArr);
            int d2 = fd3Var.i.d();
            SystemClock.elapsedRealtime();
            dd3 b2 = fd3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            z83 z83Var3 = b2.d;
            gi0 gi0Var = b2.c;
            u41 u41Var = b2.a;
            tm9 tm9Var = b2.b;
            if (u41Var != null) {
                od9 od9Var2 = u41Var.r == null ? tm9Var.e : null;
                if (z83Var3 == null) {
                    list2 = list3;
                    od9Var = tm9Var.d();
                } else {
                    list2 = list3;
                    od9Var = null;
                }
                if (od9Var2 != null || od9Var != null) {
                    x93 x93Var = fd3Var.e;
                    is4 n = fd3Var.i.n();
                    int o = fd3Var.i.o();
                    Object r = fd3Var.i.r();
                    if (od9Var2 != null) {
                        od9 a = od9Var2.a(od9Var, gi0Var.a);
                        if (a != null) {
                            od9Var2 = a;
                        }
                    } else {
                        od9Var.getClass();
                        od9Var2 = od9Var;
                    }
                    t41Var2.c = new nw5(x93Var, yue.a(tm9Var, gi0Var.a, od9Var2, 0), n, o, r, b2.a);
                    z4 = t41Var2.b;
                    bk2Var = (bk2) t41Var2.c;
                    t41Var2.c = null;
                    t41Var2.b = false;
                    if (bk2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && bk2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (bk2Var == null) {
                                        return false;
                                    }
                                    this.G = bk2Var;
                                    boolean z6 = bk2Var instanceof zh0;
                                    vj2 vj2Var = this.F;
                                    if (z6) {
                                        zh0 zh0Var = (zh0) bk2Var;
                                        if (z) {
                                            long j24 = zh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (r3a r3aVar : this.E) {
                                                    r3aVar.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        zh0Var.y = vj2Var;
                                        r3a[] r3aVarArr = (r3a[]) vj2Var.c;
                                        int[] iArr = new int[r3aVarArr.length];
                                        for (int i2 = 0; i2 < r3aVarArr.length; i2++) {
                                            iArr[i2] = r3aVarArr[i2].z();
                                        }
                                        zh0Var.E = iArr;
                                        this.w.add(zh0Var);
                                    } else if (bk2Var instanceof nw5) {
                                        ((nw5) bk2Var).w = vj2Var;
                                    }
                                    b57Var.x0(bk2Var, this, this.n.v3(bk2Var.c));
                                    return true;
                                }
                                j8 = j2;
                            }
                            this.J = j8;
                            this.S = true;
                            return true;
                        }
                    }
                    z5 = false;
                    if (!z4) {
                    }
                    this.J = j8;
                    this.S = true;
                    return true;
                }
            } else {
                list2 = list3;
            }
            p83 p83Var4 = fd3Var.j;
            boolean z7 = p83Var4.d && fd3Var.k == p83Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                t41Var2.b = z8;
            } else {
                z83Var3.getClass();
                boolean z9 = z8;
                long I2 = z83Var3.I(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (cu6Var != null) {
                    j5 = cu6Var.b();
                    j4 = b3;
                } else {
                    z83Var3.getClass();
                    j4 = b3;
                    j5 = spc.j(z83Var3.K0(j, j21) + j22, I2, j4);
                }
                long j26 = j5;
                if (j26 < I2) {
                    fd3Var.l = new ti0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!fd3Var.m || j26 < j4) {
                            if (!z2 || b2.e(j26) < j21) {
                                long j28 = 1;
                                int min2 = (int) Math.min(1L, (j4 - j26) + 1);
                                if (j21 != -9223372036854775807L) {
                                    while (min2 > 1) {
                                        j6 = j28;
                                        if (b2.e((min2 + j26) - j6) < j21) {
                                            break;
                                        }
                                        min2--;
                                        j28 = j6;
                                    }
                                }
                                j6 = j28;
                                long j29 = list2.isEmpty() ? j27 : -9223372036854775807L;
                                x93 x93Var2 = fd3Var.e;
                                int i3 = fd3Var.d;
                                is4 n2 = fd3Var.i.n();
                                int o2 = fd3Var.i.o();
                                Object r2 = fd3Var.i.r();
                                long e = b2.e(j26);
                                z83Var3.getClass();
                                od9 T4 = z83Var3.T(j26 - j22);
                                if (u41Var == null) {
                                    ey2Var = new fya(x93Var2, yue.a(tm9Var, gi0Var.a, T4, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        z83Var3.getClass();
                                        od9 a2 = T4.a(z83Var3.T((j26 + i4) - j22), gi0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        T4 = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    ey2Var = new ey2(x93Var2, yue.a(tm9Var, gi0Var.a, T4, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, yn7.k(n2.t) ? e : -tm9Var.c, b2.a);
                                }
                                t41Var2.c = ey2Var;
                            } else {
                                t41Var2.b = true;
                            }
                        }
                    }
                    t41Var2.b = z2;
                }
            }
            z4 = t41Var2.b;
            bk2Var = (bk2) t41Var2.c;
            t41Var2.c = null;
            t41Var2.b = false;
            if (bk2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = A;
        t41Var = t41Var3;
        j2 = -9223372036854775807L;
        b57Var = b57Var2;
        t41Var2 = t41Var;
        z4 = t41Var2.b;
        bk2Var = (bk2) t41Var2.c;
        t41Var2.c = null;
        t41Var2.b = false;
        if (bk2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // sh6
    public final void u(vh6 vh6Var, long j, long j2, int i) {
        bk2 bk2Var = (bk2) vh6Var;
        ph6 ph6Var = new ph6(bk2Var.a, bk2Var.b, j);
        if (i != 0) {
            udb udbVar = bk2Var.r;
            ph6Var.d = udbVar.c;
            ph6Var.e = udbVar.d;
            ph6Var.f = j2;
            ph6Var.g = udbVar.b;
        }
        this.h.v(new qh6(ph6Var), bk2Var.c, this.a, bk2Var.d, bk2Var.e, bk2Var.f, bk2Var.h, bk2Var.n, i);
    }

    @Override // hja
    public final long v() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (A()) {
            return this.J;
        }
        long j = this.K;
        zh0 y = y();
        if (!y.d()) {
            ArrayList arrayList = this.w;
            y = arrayList.size() > 1 ? (zh0) o40.h(2, arrayList) : null;
        }
        if (y != null) {
            j = Math.max(j, y.n);
        }
        return Math.max(j, this.y.s());
    }

    @Override // hja
    public final void w(long j) {
        boolean z;
        b57 b57Var = this.r;
        if (b57Var.W() || A()) {
            return;
        }
        boolean a0 = b57Var.a0();
        List list = this.x;
        fd3 fd3Var = this.e;
        ArrayList arrayList = this.w;
        if (a0) {
            bk2 bk2Var = this.G;
            bk2Var.getClass();
            boolean z2 = bk2Var instanceof zh0;
            if (z2 && z(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || bk2Var.h < j2) {
                if (!(fd3Var.l == null ? fd3Var.i.g(j, bk2Var, list) : false)) {
                    return;
                }
            }
            b57Var.n();
            if (z2) {
                this.M = (zh0) bk2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (fd3Var.l != null || fd3Var.i.length() < 2) ? list.size() : fd3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((zh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            uaf.p(!b57Var.a0());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!z(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = y().n;
                zh0 x = x(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.B(x.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final zh0 x(int i) {
        ArrayList arrayList = this.w;
        zh0 zh0Var = (zh0) arrayList.get(i);
        spc.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(zh0Var.e(0));
        while (true) {
            r3a[] r3aVarArr = this.E;
            if (i2 >= r3aVarArr.length) {
                return zh0Var;
            }
            r3a r3aVar = r3aVarArr[i2];
            i2++;
            r3aVar.o(zh0Var.e(i2));
        }
    }

    public final zh0 y() {
        return (zh0) o40.h(1, this.w);
    }

    public final boolean z(int i) {
        int v;
        zh0 zh0Var = (zh0) this.w.get(i);
        if (this.y.v() > zh0Var.e(0)) {
            return true;
        }
        int i2 = 0;
        do {
            r3a[] r3aVarArr = this.E;
            if (i2 >= r3aVarArr.length) {
                return false;
            }
            v = r3aVarArr[i2].v();
            i2++;
        } while (v <= zh0Var.e(i2));
        return true;
    }
}
