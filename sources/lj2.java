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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class lj2 implements ky9, vda, le6, pe6 {
    public final iy9[] E;
    public final aj2 F;
    public gj2 G;
    public dr4 H;
    public c83 I;
    public long J;
    public long K;
    public int L;
    public nh0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public long R;
    public boolean S;
    public final int a;
    public final int[] b;
    public final dr4[] c;
    public final boolean[] d;
    public final oc3 e;
    public final c83 f;
    public final wp h;
    public final rdf n;
    public final o17 r;
    public final l41 s;
    public final ArrayList w;
    public final List x;
    public final iy9 y;

    public lj2(int i, int[] iArr, dr4[] dr4VarArr, oc3 oc3Var, c83 c83Var, o17 o17Var, long j, qt3 qt3Var, nt3 nt3Var, rdf rdfVar, wp wpVar, boolean z, long j2, bf9 bf9Var) {
        this.a = i;
        this.b = iArr;
        this.c = dr4VarArr;
        this.e = oc3Var;
        this.f = c83Var;
        this.h = wpVar;
        this.n = rdfVar;
        this.r = bf9Var != null ? new o17((Object) bf9Var, (byte) 5) : new o17("ChunkSampleStream");
        this.s = new l41((byte) 2);
        ArrayList arrayList = new ArrayList();
        this.w = arrayList;
        this.x = DesugarCollections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.E = new iy9[length];
        this.d = new boolean[length];
        int i2 = length + 1;
        int[] iArr2 = new int[i2];
        iy9[] iy9VarArr = new iy9[i2];
        qt3Var.getClass();
        iy9 iy9Var = new iy9(o17Var, qt3Var, nt3Var);
        this.y = iy9Var;
        iArr2[0] = i;
        iy9VarArr[0] = iy9Var;
        int i3 = 0;
        while (i3 < length) {
            iy9 iy9Var2 = new iy9(o17Var, null, null);
            this.E[i3] = iy9Var2;
            int i4 = i3 + 1;
            iy9VarArr[i4] = iy9Var2;
            iArr2[i4] = this.b[i3];
            i3 = i4;
        }
        this.F = new aj2((Object) iArr2, (Object) iy9VarArr, (byte) 8);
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

    public final void A() {
        int B = B(this.y.v(), this.L - 1);
        while (true) {
            int i = this.L;
            if (i > B) {
                return;
            }
            this.L = i + 1;
            nh0 nh0Var = (nh0) this.w.get(i);
            dr4 dr4Var = nh0Var.d;
            if (!dr4Var.equals(this.H)) {
                this.h.i(this.a, dr4Var, nh0Var.e, nh0Var.f, nh0Var.h);
            }
            this.H = dr4Var;
        }
    }

    public final int B(int i, int i2) {
        ArrayList arrayList;
        do {
            i2++;
            arrayList = this.w;
            if (i2 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (((nh0) arrayList.get(i2)).d(0) <= i);
        return i2 - 1;
    }

    public final void C(c83 c83Var) {
        this.I = c83Var;
        iy9 iy9Var = this.y;
        iy9Var.l();
        kt3 kt3Var = iy9Var.h;
        if (kt3Var != null) {
            kt3Var.c(iy9Var.e);
            iy9Var.h = null;
            iy9Var.g = null;
        }
        for (iy9 iy9Var2 : this.E) {
            iy9Var2.l();
            kt3 kt3Var2 = iy9Var2.h;
            if (kt3Var2 != null) {
                kt3Var2.c(iy9Var2.e);
                iy9Var2.h = null;
                iy9Var2.g = null;
            }
        }
        this.r.h0(this);
    }

    @Override // le6
    public final void R0(oe6 oe6Var, long j, long j2, int i) {
        gj2 gj2Var = (gj2) oe6Var;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        if (i != 0) {
            u7b u7bVar = gj2Var.r;
            ie6Var.d = u7bVar.c;
            ie6Var.e = u7bVar.d;
            ie6Var.f = j2;
            ie6Var.g = u7bVar.b;
        }
        this.h.v(new je6(ie6Var), gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, i);
    }

    @Override // ky9
    public final int a() {
        if (this.N) {
            return 2;
        }
        return this.O ? 4 : 0;
    }

    @Override // pe6
    public final void b() {
        iy9 iy9Var = this.y;
        iy9Var.G(true);
        kt3 kt3Var = iy9Var.h;
        if (kt3Var != null) {
            kt3Var.c(iy9Var.e);
            iy9Var.h = null;
            iy9Var.g = null;
        }
        for (iy9 iy9Var2 : this.E) {
            iy9Var2.G(true);
            kt3 kt3Var2 = iy9Var2.h;
            if (kt3Var2 != null) {
                kt3Var2.c(iy9Var2.e);
                iy9Var2.h = null;
                iy9Var2.g = null;
            }
        }
        for (mc3 mc3Var : this.e.h) {
            m41 m41Var = mc3Var.a;
            if (m41Var != null) {
                m41Var.a.release();
            }
        }
        c83 c83Var = this.I;
        if (c83Var != null) {
            synchronized (c83Var) {
                ll8 ll8Var = (ll8) c83Var.E.remove(this);
                if (ll8Var != null) {
                    iy9 iy9Var3 = ll8Var.a;
                    iy9Var3.G(true);
                    kt3 kt3Var3 = iy9Var3.h;
                    if (kt3Var3 != null) {
                        kt3Var3.c(null);
                        iy9Var3.h = null;
                        iy9Var3.g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0299  */
    @Override // le6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final me6 c2(oe6 oe6Var, long j, long j2, IOException iOException, int i) {
        rdf rdfVar;
        boolean z;
        boolean z2;
        ArrayList arrayList;
        boolean z3;
        long j3;
        boolean z4;
        me6 me6Var;
        boolean a;
        gj2 gj2Var = (gj2) oe6Var;
        u7b u7bVar = gj2Var.r;
        dr4 dr4Var = gj2Var.d;
        long j4 = gj2Var.h;
        long j5 = u7bVar.b;
        boolean z5 = gj2Var instanceof nh0;
        ArrayList arrayList2 = this.w;
        int size = arrayList2.size() - 1;
        boolean z6 = (j5 != 0 && z5 && x(size)) ? false : true;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar2 = gj2Var.r;
        ie6Var.d = u7bVar2.c;
        ie6Var.e = u7bVar2.d;
        ie6Var.f = j2;
        ie6Var.g = j5;
        je6 je6Var = new je6(ie6Var);
        hic.i0(j4);
        hic.i0(gj2Var.n);
        ld ldVar = new ld(iOException, i, (byte) 8);
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        hea heaVar = oc3Var.b;
        rdf rdfVar2 = this.n;
        if (z6) {
            ll8 ll8Var = oc3Var.g;
            if (ll8Var != null) {
                long j6 = ll8Var.d;
                boolean z7 = j6 != -9223372036854775807L && j6 < j4;
                ml8 ml8Var = ll8Var.e;
                if (ml8Var.f.d) {
                    if (!ml8Var.n) {
                        if (z7) {
                            if (ml8Var.h) {
                                ml8Var.n = true;
                                ml8Var.h = false;
                                h83 h83Var = (h83) ml8Var.b.a;
                                h83Var.I.removeCallbacks(h83Var.x);
                                h83Var.D();
                            }
                        }
                    }
                    z2 = z5;
                    arrayList = arrayList2;
                    rdfVar = rdfVar2;
                    z = z6;
                    z3 = true;
                    z4 = true;
                    if (z4) {
                        if (z) {
                            me6Var = o17.y;
                            if (z2) {
                                w2f.p(t(size) == gj2Var ? z3 : false);
                                if (arrayList.isEmpty()) {
                                    this.J = this.K;
                                }
                            }
                            if (me6Var == null) {
                                rdfVar.getClass();
                                long w3 = rdf.w3(ldVar);
                                me6Var = w3 != -9223372036854775807L ? new me6(0, w3) : o17.E;
                            }
                            me6 me6Var2 = me6Var;
                            a = me6Var2.a();
                            this.h.r(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                            if (!a) {
                                this.G = null;
                                rdfVar.getClass();
                                this.f.t(this);
                            }
                            return me6Var2;
                        }
                        bmd.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
                    }
                    me6Var = null;
                    if (me6Var == null) {
                    }
                    me6 me6Var22 = me6Var;
                    a = me6Var22.a();
                    this.h.r(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                    if (!a) {
                    }
                    return me6Var22;
                }
            }
            if (!oc3Var.j.d && (gj2Var instanceof eq6) && (iOException instanceof im5) && ((im5) iOException).c == 404) {
                mc3 mc3Var = mc3VarArr[oc3Var.i.e(gj2Var.d)];
                long c = mc3Var.c();
                if (c != -1 && c != 0) {
                    i83 i83Var = mc3Var.d;
                    i83Var.getClass();
                    if (((eq6) gj2Var).b() > ((i83Var.Q() + mc3Var.f) + c) - 1) {
                        oc3Var.m = true;
                        z2 = z5;
                        arrayList = arrayList2;
                        rdfVar = rdfVar2;
                        z = z6;
                        z3 = true;
                        z4 = true;
                        if (z4) {
                        }
                        me6Var = null;
                        if (me6Var == null) {
                        }
                        me6 me6Var222 = me6Var;
                        a = me6Var222.a();
                        this.h.r(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                        if (!a) {
                        }
                        return me6Var222;
                    }
                }
            }
            mc3 mc3Var2 = mc3VarArr[oc3Var.i.e(dr4Var)];
            fh9 fh9Var = mc3Var2.b;
            uh0 uh0Var = mc3Var2.c;
            uh0 F = heaVar.F(fh9Var.b);
            if (F == null || uh0Var.equals(F)) {
                f94 f94Var = oc3Var.i;
                js5 js5Var = mc3Var2.b.b;
                rdfVar = rdfVar2;
                z = z6;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                z2 = z5;
                int length = f94Var.length();
                arrayList = arrayList2;
                int i2 = 0;
                for (int i3 = 0; i3 < length; i3++) {
                    if (f94Var.a(i3, elapsedRealtime)) {
                        i2++;
                    }
                }
                HashSet hashSet = new HashSet();
                for (int i4 = 0; i4 < js5Var.size(); i4++) {
                    hashSet.add(Integer.valueOf(((uh0) js5Var.get(i4)).c));
                }
                int size2 = hashSet.size();
                HashSet hashSet2 = new HashSet();
                ArrayList f = heaVar.f(js5Var);
                for (int i5 = 0; i5 < f.size(); i5++) {
                    hashSet2.add(Integer.valueOf(((uh0) f.get(i5)).c));
                }
                ge6 ge6Var = new ge6(false, size2, size2 - hashSet2.size(), length, i2);
                if (ge6Var.a(2) || ge6Var.a(1)) {
                    rdfVar.getClass();
                    he6 u3 = rdf.u3(ge6Var, ldVar);
                    if (u3 != null) {
                        long j7 = u3.b;
                        byte b = u3.a;
                        if (ge6Var.a(b)) {
                            if (b == 2) {
                                f94 f94Var2 = oc3Var.i;
                                z4 = f94Var2.p(f94Var2.e(dr4Var), j7);
                                z3 = true;
                            } else {
                                z3 = true;
                                if (b == 1) {
                                    long elapsedRealtime2 = SystemClock.elapsedRealtime() + j7;
                                    String str = uh0Var.b;
                                    HashMap hashMap = (HashMap) heaVar.a;
                                    if (hashMap.containsKey(str)) {
                                        Long l = (Long) hashMap.get(str);
                                        String str2 = hic.a;
                                        j3 = Math.max(elapsedRealtime2, l.longValue());
                                    } else {
                                        j3 = elapsedRealtime2;
                                    }
                                    hashMap.put(str, Long.valueOf(j3));
                                    int i6 = uh0Var.c;
                                    if (i6 != Integer.MIN_VALUE) {
                                        Integer valueOf = Integer.valueOf(i6);
                                        HashMap hashMap2 = (HashMap) heaVar.b;
                                        if (hashMap2.containsKey(valueOf)) {
                                            Long l2 = (Long) hashMap2.get(valueOf);
                                            String str3 = hic.a;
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
                            me6Var = null;
                            if (me6Var == null) {
                            }
                            me6 me6Var2222 = me6Var;
                            a = me6Var2222.a();
                            this.h.r(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
                            if (!a) {
                            }
                            return me6Var2222;
                        }
                    }
                }
            }
            z2 = z5;
            arrayList = arrayList2;
            rdfVar = rdfVar2;
            z = z6;
            z3 = true;
            z4 = true;
            if (z4) {
            }
            me6Var = null;
            if (me6Var == null) {
            }
            me6 me6Var22222 = me6Var;
            a = me6Var22222.a();
            this.h.r(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
            if (!a) {
            }
            return me6Var22222;
        }
        z2 = z5;
        arrayList = arrayList2;
        rdfVar = rdfVar2;
        z = z6;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        me6Var = null;
        if (me6Var == null) {
        }
        me6 me6Var222222 = me6Var;
        a = me6Var222222.a();
        this.h.r(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n, iOException, !a);
        if (!a) {
        }
        return me6Var222222;
    }

    @Override // vda
    public final long e() {
        if (y()) {
            return this.J;
        }
        if (this.S) {
            return Long.MIN_VALUE;
        }
        return v().n;
    }

    @Override // vda
    public final boolean f() {
        return this.r.Z();
    }

    @Override // le6
    public final void f0(oe6 oe6Var, long j, long j2) {
        gj2 gj2Var = (gj2) oe6Var;
        this.G = null;
        oc3 oc3Var = this.e;
        mc3[] mc3VarArr = oc3Var.h;
        if (gj2Var instanceof lt5) {
            int e = oc3Var.i.e(((lt5) gj2Var).d);
            mc3 mc3Var = mc3VarArr[e];
            if (mc3Var.d == null) {
                m41 m41Var = mc3Var.a;
                m41Var.getClass();
                hj2 a = m41Var.a();
                if (a != null) {
                    fh9 fh9Var = mc3Var.b;
                    mc3VarArr[e] = new mc3(mc3Var.e, fh9Var, mc3Var.c, mc3Var.a, mc3Var.f, new oi2(a, fh9Var.c, (byte) 1));
                }
            }
        }
        ll8 ll8Var = oc3Var.g;
        if (ll8Var != null) {
            long j3 = ll8Var.d;
            if (j3 == -9223372036854775807L || gj2Var.n > j3) {
                ll8Var.d = gj2Var.n;
            }
            ll8Var.e.h = true;
        }
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar = gj2Var.r;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.n.getClass();
        this.h.q(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        this.f.t(this);
    }

    @Override // ky9
    public final void g() {
        o17 o17Var = this.r;
        o17Var.g();
        this.y.C();
        if (o17Var.Z()) {
            return;
        }
        oc3 oc3Var = this.e;
        hi0 hi0Var = oc3Var.l;
        if (hi0Var != null) {
            throw hi0Var;
        }
        oc3Var.a.g();
    }

    @Override // ky9
    public final boolean i() {
        return !y() && this.y.A(this.S);
    }

    @Override // ky9
    public final int m(long j) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return 0;
        }
        boolean z2 = this.S;
        iy9 iy9Var = this.y;
        int x = iy9Var.x(j, z2);
        nh0 nh0Var = this.M;
        if (nh0Var != null) {
            x = Math.min(x, nh0Var.d(0) - iy9Var.v());
        }
        iy9Var.L(x);
        A();
        return x;
    }

    @Override // ky9
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        boolean z = !this.P && z();
        if (y() || z || this.Q) {
            return -3;
        }
        nh0 nh0Var = this.M;
        iy9 iy9Var = this.y;
        if (nh0Var != null && nh0Var.d(0) <= iy9Var.v()) {
            return -3;
        }
        A();
        return iy9Var.F(em4Var, rb3Var, i, this.S);
    }

    /* JADX WARN: Code restructure failed: missing block: B:61:0x00ca, code lost:
    
        if (r2 != false) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0468  */
    @Override // vda
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean r(xe6 xe6Var) {
        long j;
        List list;
        l41 l41Var;
        long j2;
        boolean z;
        mc3[] mc3VarArr;
        long j3;
        o17 o17Var;
        l41 l41Var2;
        List list2;
        boolean z2;
        long j4;
        long j5;
        long j6;
        Object ox2Var;
        x79 x79Var;
        long j7;
        boolean z3;
        boolean z4;
        gj2 gj2Var;
        boolean z5;
        long j8;
        if (this.S) {
            return false;
        }
        o17 o17Var2 = this.r;
        if (o17Var2.Z() || o17Var2.V()) {
            return false;
        }
        boolean y = y();
        if (y) {
            list = Collections.EMPTY_LIST;
            j = this.J;
        } else {
            j = v().n;
            list = this.x;
        }
        List list3 = list;
        oc3 oc3Var = this.e;
        hi0 hi0Var = oc3Var.l;
        l41 l41Var3 = this.s;
        if (hi0Var == null) {
            l41Var = l41Var3;
            long j9 = xe6Var.a;
            long j10 = j - j9;
            j2 = -9223372036854775807L;
            z = y;
            long T = hic.T(oc3Var.j.b(oc3Var.k).b) + hic.T(oc3Var.j.a) + j;
            ll8 ll8Var = oc3Var.g;
            if (ll8Var != null) {
                ml8 ml8Var = ll8Var.e;
                y73 y73Var = ml8Var.f;
                sfd sfdVar = ml8Var.b;
                if (!y73Var.d) {
                    z3 = false;
                } else if (ml8Var.n) {
                    z3 = true;
                } else {
                    Map.Entry ceilingEntry = ml8Var.e.ceilingEntry(Long.valueOf(y73Var.h));
                    if (ceilingEntry == null || ((Long) ceilingEntry.getValue()).longValue() >= T) {
                        z3 = false;
                    } else {
                        long longValue = ((Long) ceilingEntry.getKey()).longValue();
                        h83 h83Var = (h83) sfdVar.a;
                        long j11 = h83Var.P;
                        if (j11 == -9223372036854775807L || j11 < longValue) {
                            h83Var.P = longValue;
                        }
                        z3 = true;
                    }
                    if (z3 && ml8Var.h) {
                        ml8Var.n = true;
                        ml8Var.h = false;
                        h83 h83Var2 = (h83) sfdVar.a;
                        h83Var2.I.removeCallbacks(h83Var2.x);
                        h83Var2.D();
                    }
                }
            }
            long T2 = hic.T(hic.E(oc3Var.f));
            y73 y73Var2 = oc3Var.j;
            long j12 = y73Var2.a;
            long T3 = j12 == -9223372036854775807L ? -9223372036854775807L : T2 - hic.T(j12 + y73Var2.b(oc3Var.k).b);
            eq6 eq6Var = list3.isEmpty() ? null : (eq6) cq1.m(1, list3);
            int length = oc3Var.i.length();
            fq6[] fq6VarArr = new fq6[length];
            int i = 0;
            while (true) {
                mc3VarArr = oc3Var.h;
                if (i >= length) {
                    break;
                }
                mc3 mc3Var = mc3VarArr[i];
                i83 i83Var = mc3Var.d;
                long j13 = T3;
                long j14 = mc3Var.f;
                long j15 = mc3Var.e;
                rdf rdfVar = fq6.z;
                if (i83Var == null) {
                    fq6VarArr[i] = rdfVar;
                } else {
                    i83Var.getClass();
                    long l = i83Var.l(j15, T2) + j14;
                    long b = mc3Var.b(T2);
                    if (eq6Var != null) {
                        j7 = eq6Var.b();
                    } else {
                        i83 i83Var2 = mc3Var.d;
                        i83Var2.getClass();
                        j7 = hic.j(i83Var2.w(j, j15) + j14, l, b);
                    }
                    long j16 = j7;
                    if (j16 < l) {
                        fq6VarArr[i] = rdfVar;
                    } else {
                        fq6VarArr[i] = new nc3(oc3Var.b(i), j16, b);
                    }
                }
                i++;
                T3 = j13;
            }
            long j17 = T3;
            long j18 = 0;
            if (!oc3Var.j.d || mc3VarArr[0].c() == 0) {
                j3 = -9223372036854775807L;
            } else {
                long d = mc3VarArr[0].d(mc3VarArr[0].b(T2));
                y73 y73Var3 = oc3Var.j;
                long j19 = y73Var3.a;
                long min = Math.min(j19 == -9223372036854775807L ? -9223372036854775807L : T2 - hic.T(j19 + y73Var3.b(oc3Var.k).b), d) - j9;
                j18 = 0;
                j3 = Math.max(0L, min);
            }
            o17Var = o17Var2;
            l41Var2 = l41Var;
            long j20 = j18;
            oc3Var.i.b(j9, j10, j3, list3, fq6VarArr);
            int d2 = oc3Var.i.d();
            SystemClock.elapsedRealtime();
            mc3 b2 = oc3Var.b(d2);
            long j21 = b2.e;
            long j22 = b2.f;
            i83 i83Var3 = b2.d;
            uh0 uh0Var = b2.c;
            m41 m41Var = b2.a;
            fh9 fh9Var = b2.b;
            if (m41Var != null) {
                x79 x79Var2 = m41Var.r == null ? fh9Var.e : null;
                if (i83Var3 == null) {
                    list2 = list3;
                    x79Var = fh9Var.c();
                } else {
                    list2 = list3;
                    x79Var = null;
                }
                if (x79Var2 != null || x79Var != null) {
                    g93 g93Var = oc3Var.e;
                    dr4 n = oc3Var.i.n();
                    int o = oc3Var.i.o();
                    Object r = oc3Var.i.r();
                    if (x79Var2 != null) {
                        x79 a = x79Var2.a(x79Var, uh0Var.a);
                        if (a != null) {
                            x79Var2 = a;
                        }
                    } else {
                        x79Var.getClass();
                        x79Var2 = x79Var;
                    }
                    l41Var2.c = new lt5(g93Var, vne.a(fh9Var, uh0Var.a, x79Var2, 0), n, o, r, b2.a);
                    z4 = l41Var2.b;
                    gj2Var = (gj2) l41Var2.c;
                    l41Var2.c = null;
                    l41Var2.b = false;
                    if (gj2Var != null) {
                        long j23 = this.R;
                        if (j23 != Long.MIN_VALUE && gj2Var.h >= j23) {
                            z5 = true;
                            if (!z4) {
                                j8 = -9223372036854775807L;
                            } else {
                                if (!z5) {
                                    if (gj2Var == null) {
                                        return false;
                                    }
                                    this.G = gj2Var;
                                    boolean z6 = gj2Var instanceof nh0;
                                    aj2 aj2Var = this.F;
                                    if (z6) {
                                        nh0 nh0Var = (nh0) gj2Var;
                                        if (z) {
                                            long j24 = nh0Var.h;
                                            long j25 = this.J;
                                            if (j24 < j25) {
                                                this.y.t = j25;
                                                for (iy9 iy9Var : this.E) {
                                                    iy9Var.t = this.J;
                                                }
                                                this.O = this.N;
                                            }
                                            this.N = false;
                                            this.J = j2;
                                        }
                                        nh0Var.y = aj2Var;
                                        iy9[] iy9VarArr = (iy9[]) aj2Var.c;
                                        int[] iArr = new int[iy9VarArr.length];
                                        for (int i2 = 0; i2 < iy9VarArr.length; i2++) {
                                            iArr[i2] = iy9VarArr[i2].z();
                                        }
                                        nh0Var.E = iArr;
                                        this.w.add(nh0Var);
                                    } else if (gj2Var instanceof lt5) {
                                        ((lt5) gj2Var).w = aj2Var;
                                    }
                                    o17Var.y0(gj2Var, this, this.n.v3(gj2Var.c));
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
            y73 y73Var4 = oc3Var.j;
            boolean z7 = y73Var4.d && oc3Var.k == y73Var4.l.size() + (-1);
            boolean z8 = (z7 && j21 == -9223372036854775807L) ? false : true;
            if (b2.c() == j20) {
                l41Var2.b = z8;
            } else {
                i83Var3.getClass();
                boolean z9 = z8;
                long l2 = i83Var3.l(j21, T2) + j22;
                long b3 = b2.b(T2);
                if (z7) {
                    long d3 = b2.d(b3);
                    z2 = z9 & ((d3 - b2.e(b3)) + d3 >= j21);
                } else {
                    z2 = z9;
                }
                if (eq6Var != null) {
                    j5 = eq6Var.b();
                    j4 = b3;
                } else {
                    i83Var3.getClass();
                    j4 = b3;
                    j5 = hic.j(i83Var3.w(j, j21) + j22, l2, j4);
                }
                long j26 = j5;
                if (j26 < l2) {
                    oc3Var.l = new hi0();
                } else {
                    if (j26 <= j4) {
                        long j27 = j;
                        if (!oc3Var.m || j26 < j4) {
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
                                g93 g93Var2 = oc3Var.e;
                                int i3 = oc3Var.d;
                                dr4 n2 = oc3Var.i.n();
                                int o2 = oc3Var.i.o();
                                Object r2 = oc3Var.i.r();
                                long e = b2.e(j26);
                                i83Var3.getClass();
                                x79 v = i83Var3.v(j26 - j22);
                                if (m41Var == null) {
                                    ox2Var = new csa(g93Var2, vne.a(fh9Var, uh0Var.a, v, b2.f(j26, j17) ? 0 : 8), n2, o2, r2, e, b2.d(j26), j26, i3, n2);
                                } else {
                                    int i4 = 1;
                                    int i5 = 1;
                                    while (true) {
                                        n2 = n2;
                                        if (i4 >= min2) {
                                            break;
                                        }
                                        i83Var3.getClass();
                                        x79 a2 = v.a(i83Var3.v((j26 + i4) - j22), uh0Var.a);
                                        if (a2 == null) {
                                            break;
                                        }
                                        i5++;
                                        i4++;
                                        v = a2;
                                    }
                                    long j30 = (j26 + i5) - j6;
                                    long d4 = b2.d(j30);
                                    ox2Var = new ox2(g93Var2, vne.a(fh9Var, uh0Var.a, v, b2.f(j30, j17) ? 0 : 8), n2, o2, r2, e, d4, j29, (j21 == -9223372036854775807L || j21 > d4) ? -9223372036854775807L : j21, j26, i5, jk7.k(n2.t) ? e : -fh9Var.c, b2.a);
                                }
                                l41Var2.c = ox2Var;
                            } else {
                                l41Var2.b = true;
                            }
                        }
                    }
                    l41Var2.b = z2;
                }
            }
            z4 = l41Var2.b;
            gj2Var = (gj2) l41Var2.c;
            l41Var2.c = null;
            l41Var2.b = false;
            if (gj2Var != null) {
            }
            z5 = false;
            if (!z4) {
            }
            this.J = j8;
            this.S = true;
            return true;
        }
        z = y;
        l41Var = l41Var3;
        j2 = -9223372036854775807L;
        o17Var = o17Var2;
        l41Var2 = l41Var;
        z4 = l41Var2.b;
        gj2Var = (gj2) l41Var2.c;
        l41Var2.c = null;
        l41Var2.b = false;
        if (gj2Var != null) {
        }
        z5 = false;
        if (!z4) {
        }
        this.J = j8;
        this.S = true;
        return true;
    }

    @Override // vda
    public final long s() {
        if (this.S) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.J;
        }
        long j = this.K;
        nh0 v = v();
        if (!v.c()) {
            ArrayList arrayList = this.w;
            v = arrayList.size() > 1 ? (nh0) z00.g(2, arrayList) : null;
        }
        if (v != null) {
            j = Math.max(j, v.n);
        }
        return Math.max(j, this.y.s());
    }

    public final nh0 t(int i) {
        ArrayList arrayList = this.w;
        nh0 nh0Var = (nh0) arrayList.get(i);
        hic.Y(i, arrayList.size(), arrayList);
        this.L = Math.max(this.L, arrayList.size());
        int i2 = 0;
        this.y.o(nh0Var.d(0));
        while (true) {
            iy9[] iy9VarArr = this.E;
            if (i2 >= iy9VarArr.length) {
                return nh0Var;
            }
            iy9 iy9Var = iy9VarArr[i2];
            i2++;
            iy9Var.o(nh0Var.d(i2));
        }
    }

    @Override // vda
    public final void u(long j) {
        boolean z;
        o17 o17Var = this.r;
        if (o17Var.V() || y()) {
            return;
        }
        boolean Z = o17Var.Z();
        List list = this.x;
        oc3 oc3Var = this.e;
        ArrayList arrayList = this.w;
        if (Z) {
            gj2 gj2Var = this.G;
            gj2Var.getClass();
            boolean z2 = gj2Var instanceof nh0;
            if (z2 && x(arrayList.size() - 1)) {
                return;
            }
            long j2 = this.R;
            if (j2 == Long.MIN_VALUE || gj2Var.h < j2) {
                if (!(oc3Var.l == null ? oc3Var.i.g(j, gj2Var, list) : false)) {
                    return;
                }
            }
            o17Var.w();
            if (z2) {
                this.M = (nh0) gj2Var;
                return;
            }
            return;
        }
        int min = Math.min(arrayList.size(), (oc3Var.l != null || oc3Var.i.length() < 2) ? list.size() : oc3Var.i.k(j, list));
        if (this.R != Long.MIN_VALUE) {
            z = false;
            while (min > 0 && ((nh0) arrayList.get(min - 1)).h >= this.R) {
                min--;
                z = true;
            }
        } else {
            z = false;
        }
        if (min < arrayList.size()) {
            w2f.p(!o17Var.Z());
            int size = arrayList.size();
            while (true) {
                if (min >= size) {
                    min = -1;
                    break;
                } else if (!x(min)) {
                    break;
                } else {
                    min++;
                }
            }
            if (min != -1) {
                long j3 = v().n;
                nh0 t = t(min);
                if (arrayList.isEmpty()) {
                    this.J = this.K;
                }
                this.S = false;
                this.h.B(t.h, this.a, j3);
            }
        }
        if (z) {
            this.J = -9223372036854775807L;
            this.S = true;
        }
    }

    public final nh0 v() {
        return (nh0) z00.g(1, this.w);
    }

    @Override // le6
    public final void w(oe6 oe6Var, long j, long j2, boolean z) {
        gj2 gj2Var = (gj2) oe6Var;
        this.G = null;
        this.M = null;
        ie6 ie6Var = new ie6(gj2Var.a, gj2Var.b, j);
        u7b u7bVar = gj2Var.r;
        ie6Var.d = u7bVar.c;
        ie6Var.e = u7bVar.d;
        ie6Var.f = j2;
        ie6Var.g = u7bVar.b;
        je6 je6Var = new je6(ie6Var);
        this.n.getClass();
        this.h.o(je6Var, gj2Var.c, this.a, gj2Var.d, gj2Var.e, gj2Var.f, gj2Var.h, gj2Var.n);
        if (z) {
            return;
        }
        if (y()) {
            this.y.G(false);
            for (iy9 iy9Var : this.E) {
                iy9Var.G(false);
            }
        } else if (gj2Var instanceof nh0) {
            ArrayList arrayList = this.w;
            t(arrayList.size() - 1);
            if (arrayList.isEmpty()) {
                this.J = this.K;
            }
        }
        this.f.t(this);
    }

    public final boolean x(int i) {
        int v;
        nh0 nh0Var = (nh0) this.w.get(i);
        if (this.y.v() > nh0Var.d(0)) {
            return true;
        }
        int i2 = 0;
        do {
            iy9[] iy9VarArr = this.E;
            if (i2 >= iy9VarArr.length) {
                return false;
            }
            v = iy9VarArr[i2].v();
            i2++;
        } while (v <= nh0Var.d(i2));
        return true;
    }

    public final boolean y() {
        return this.J != -9223372036854775807L;
    }

    public final boolean z() {
        return ((!this.N && !this.O) || this.S || this.r.V()) ? false : true;
    }
}
