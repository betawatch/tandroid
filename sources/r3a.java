// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class r3a implements wec {
    public boolean C;
    public is4 D;
    public is4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final n3a a;
    public final qu3 d;
    public final nu3 e;
    public q3a f;
    public is4 g;
    public ku3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final cf1 b = new cf1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public vec[] o = new vec[1000];
    public final kq c = new kq(new d0a((byte) 19));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public r3a(ue3 ue3Var, qu3 qu3Var, nu3 nu3Var) {
        this.d = qu3Var;
        this.e = nu3Var;
        this.a = new n3a(ue3Var);
    }

    public final synchronized boolean A(boolean z) {
        is4 is4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((p3a) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((is4Var = this.E) == null || is4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        ku3 ku3Var = this.h;
        if (ku3Var == null || ku3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        ku3 ku3Var = this.h;
        if (ku3Var == null || ku3Var.e() != 1) {
            return;
        }
        ju3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(is4 is4Var, fn4 fn4Var) {
        iu3 iu3Var;
        boolean z;
        is4 is4Var2;
        is4 is4Var3 = this.g;
        if (is4Var3 == null) {
            z = true;
            iu3Var = null;
        } else {
            iu3Var = is4Var3.x;
            z = false;
        }
        this.g = is4Var;
        iu3 iu3Var2 = is4Var.x;
        qu3 qu3Var = this.d;
        if (qu3Var != null) {
            int v = qu3Var.v(is4Var);
            hs4 a = is4Var.a();
            a.W = v;
            is4Var2 = new is4(a);
        } else {
            is4Var2 = is4Var;
        }
        fn4Var.c = is4Var2;
        fn4Var.b = this.h;
        if (qu3Var != null) {
            if (z || !Objects.equals(iu3Var, iu3Var2)) {
                ku3 ku3Var = this.h;
                nu3 nu3Var = this.e;
                ku3 c = qu3Var.c(nu3Var, is4Var);
                this.h = c;
                fn4Var.b = c;
                if (ku3Var != null) {
                    ku3Var.c(nu3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(fn4 fn4Var, ic3 ic3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        cf1 cf1Var = this.b;
        synchronized (this) {
            ic3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    is4 is4Var = ((p3a) this.c.l(v)).a;
                    if (z2 || is4Var != this.g) {
                        D(is4Var, fn4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            ic3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ic3Var.addFlag(TLObject.FLAG_29);
                            }
                            ic3Var.e = this.n[w];
                            cf1Var.a = this.l[w];
                            cf1Var.b = this.k[w];
                            cf1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            ic3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                ic3Var.setFlags(4);
                ic3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                is4 is4Var2 = this.E;
                if (is4Var2 == null || (!z2 && is4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(is4Var2, fn4Var);
                }
            }
        }
        if (i2 == -4 && !ic3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                n3a n3aVar = this.a;
                cf1 cf1Var2 = this.b;
                if (z4) {
                    n3a.f(n3aVar.e, ic3Var, cf1Var2, n3aVar.c);
                } else {
                    n3aVar.e = n3a.f(n3aVar.e, ic3Var, cf1Var2, n3aVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        n3a n3aVar = this.a;
        yz0 yz0Var = n3aVar.d;
        if (((hk) yz0Var.c) != null) {
            ue3 ue3Var = n3aVar.a;
            synchronized (ue3Var) {
                ((we3) ue3Var.d).c.z(yz0Var);
                yz0 yz0Var2 = yz0Var;
                while (yz0Var2 != null) {
                    hk hkVar = (hk) yz0Var2.c;
                    hkVar.getClass();
                    ue3Var.C(hkVar);
                    yz0Var2 = (yz0) yz0Var2.d;
                    if (yz0Var2 == null || ((hk) yz0Var2.c) == null) {
                        yz0Var2 = null;
                    }
                }
            }
            yz0Var.c = null;
            yz0Var.d = null;
        }
        yz0 yz0Var3 = n3aVar.d;
        int i = n3aVar.b;
        uaf.p(((hk) yz0Var3.c) == null);
        yz0Var3.a = 0L;
        yz0Var3.b = i;
        yz0 yz0Var4 = n3aVar.d;
        n3aVar.e = yz0Var4;
        n3aVar.f = yz0Var4;
        n3aVar.g = 0L;
        n3aVar.a.E();
        this.p = 0;
        this.q = 0;
        this.r = 0;
        this.s = 0;
        this.x = -1;
        this.y = -1;
        this.A = true;
        this.t = Long.MIN_VALUE;
        this.v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.z = false;
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((d0a) kqVar.d).accept(sparseArray.valueAt(i2));
        }
        kqVar.b = -1;
        sparseArray.clear();
        if (z) {
            this.D = null;
            this.E = null;
            this.B = true;
            this.G = true;
        }
    }

    public final synchronized void H() {
        this.s = 0;
        n3a n3aVar = this.a;
        n3aVar.e = n3aVar.d;
    }

    public final synchronized boolean I(int i) {
        H();
        int i2 = this.q;
        if (i < i2 || i > this.p + i2) {
            return false;
        }
        int i3 = this.x;
        if (i3 != -1 && i >= i3) {
            return false;
        }
        int i4 = this.y;
        if (i4 != -1 && i >= i4) {
            return false;
        }
        this.t = Long.MIN_VALUE;
        this.s = i - i2;
        return true;
    }

    public final synchronized boolean J(long j, boolean z) {
        r3a r3aVar;
        Throwable th;
        int w;
        long j2;
        r3a r3aVar2;
        long j3;
        int p;
        try {
            try {
                H();
                w = w(this.s);
                long j4 = this.u;
                j2 = this.w;
                if (j4 != Long.MIN_VALUE) {
                    try {
                        j2 = Math.min(j2, j4);
                    } catch (Throwable th2) {
                        th = th2;
                        r3aVar = this;
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                th = th;
                throw th;
            }
            try {
                int i = this.s;
                int i2 = this.p;
                if ((i != i2) && j >= this.n[w] && (j <= j2 || z)) {
                    if (this.G) {
                        int i3 = i2 - i;
                        int i4 = 0;
                        while (true) {
                            if (i4 < i3) {
                                if (this.n[w] >= j) {
                                    i3 = i4;
                                    break;
                                }
                                w++;
                                if (w == this.i) {
                                    w = 0;
                                }
                                i4++;
                            } else if (!z) {
                                i3 = -1;
                            }
                        }
                        int i5 = i3;
                        r3aVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        r3aVar2 = this;
                        j3 = j;
                        p = r3aVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    r3aVar2.t = j3;
                    r3aVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                r3aVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            r3aVar = this;
            th = th;
            throw th;
        }
        return false;
    }

    public final synchronized void K(long j) {
        if (j == this.u) {
            return;
        }
        this.u = j;
        this.x = -1;
        this.y = -1;
        if (j != Long.MIN_VALUE && j <= this.w) {
            for (int i = 0; i < this.p; i++) {
                int w = w(i);
                M(this.q + i, this.m[w], this.n[w]);
                if (this.x != -1) {
                    break;
                }
            }
        }
    }

    public final synchronized void L(int i) {
        boolean z;
        if (i >= 0) {
            if (this.s + i <= this.p) {
                z = true;
                uaf.f(z);
                this.s += i;
            }
        }
        z = false;
        uaf.f(z);
        this.s += i;
    }

    public final void M(int i, int i2, long j) {
        int i3;
        long j2 = this.u;
        if (j2 == Long.MIN_VALUE || this.x != -1) {
            return;
        }
        if (j < j2) {
            this.y = -1;
            return;
        }
        int i4 = this.y;
        if (i4 == -1) {
            this.y = i;
            i4 = i;
        }
        int i5 = (i - i4) + 1;
        boolean z = (i2 & 1) != 0;
        boolean z2 = (i2 & TLObject.FLAG_29) != 0;
        is4 is4Var = this.E;
        if (is4Var == null || (i3 = is4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // wec
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, vec vecVar) {
        int i4;
        if (this.C) {
            is4 is4Var = this.D;
            is4Var.getClass();
            g(is4Var);
        }
        int i5 = i & 1;
        boolean z = i5 != 0;
        if (this.A) {
            if (!z) {
                return;
            } else {
                this.A = false;
            }
        }
        long j2 = this.I + j;
        if (this.G) {
            if (j2 < this.t) {
                return;
            }
            if (i5 == 0) {
                if (!this.H) {
                    rtd.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
                    this.H = true;
                }
                i4 = i | 1;
                if (this.J) {
                    if (!z) {
                        return;
                    }
                    synchronized (this) {
                        if (this.p == 0) {
                            r3 = j2 > this.v;
                        } else if (t() >= j2) {
                            r3 = false;
                        } else {
                            n(this.q + i(j2));
                        }
                    }
                    if (!r3) {
                        return;
                    } else {
                        this.J = false;
                    }
                }
                h(j2, i4, (this.a.g - i2) - i3, i2, vecVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, vecVar);
    }

    @Override // wec
    public final void b(m88 m88Var, int i, int i2) {
        while (i > 0) {
            n3a n3aVar = this.a;
            int c = n3aVar.c(i);
            yz0 yz0Var = n3aVar.f;
            hk hkVar = (hk) yz0Var.c;
            m88Var.k(((int) (n3aVar.g - yz0Var.a)) + hkVar.b, c, hkVar.a);
            i -= c;
            long j = n3aVar.g + c;
            n3aVar.g = j;
            yz0 yz0Var2 = n3aVar.f;
            if (j == yz0Var2.b) {
                n3aVar.f = (yz0) yz0Var2.d;
            }
        }
    }

    @Override // wec
    public final int c(p93 p93Var, int i, boolean z) {
        n3a n3aVar = this.a;
        int c = n3aVar.c(i);
        yz0 yz0Var = n3aVar.f;
        hk hkVar = (hk) yz0Var.c;
        int read = p93Var.read(hkVar.a, ((int) (n3aVar.g - yz0Var.a)) + hkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = n3aVar.g + read;
        n3aVar.g = j;
        yz0 yz0Var2 = n3aVar.f;
        if (j == yz0Var2.b) {
            n3aVar.f = (yz0) yz0Var2.d;
        }
        return read;
    }

    @Override // wec
    public final /* synthetic */ void e(int i, m88 m88Var) {
        m0c.b(this, m88Var, i);
    }

    @Override // wec
    public final int f(p93 p93Var, int i, boolean z) {
        return c(p93Var, i, z);
    }

    @Override // wec
    public final void g(is4 is4Var) {
        is4 q = q(is4Var);
        boolean z = false;
        this.C = false;
        this.D = is4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((p3a) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((p3a) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (yn7.h(str) != 1 && yn7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (yn7.h(str2) != 1 && yn7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        q3a q3aVar = this.f;
        if (q3aVar == null || !z) {
            return;
        }
        q3aVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((p3a) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, vec vecVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            uaf.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = vecVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        is4 is4Var = this.E;
        is4Var.getClass();
        qu3 qu3Var = this.d;
        pu3 e = qu3Var != null ? qu3Var.e(this.e, is4Var) : pu3.t;
        kq kqVar = this.c;
        int z = z();
        p3a p3aVar = new p3a(is4Var, e);
        SparseArray sparseArray2 = (SparseArray) kqVar.c;
        if (kqVar.b == -1) {
            uaf.p(sparseArray2.size() == 0);
            kqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            uaf.f(z >= keyAt);
            if (keyAt == z) {
                ((d0a) kqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, p3aVar);
        int i4 = this.p + 1;
        this.p = i4;
        int i5 = this.i;
        if (i4 == i5) {
            int i6 = i5 + 1000;
            long[] jArr = new long[i6];
            long[] jArr2 = new long[i6];
            long[] jArr3 = new long[i6];
            int[] iArr = new int[i6];
            int[] iArr2 = new int[i6];
            vec[] vecVarArr = new vec[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, vecVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, vecVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = vecVarArr;
            this.j = jArr;
            this.r = 0;
            this.i = i6;
        }
    }

    public final int i(long j) {
        int i = this.p;
        int w = w(i - 1);
        while (i > this.s && this.n[w] >= j) {
            i--;
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return i;
    }

    public final long j(int i) {
        this.v = Math.max(this.v, u(i));
        this.p -= i;
        int i2 = this.q + i;
        this.q = i2;
        int i3 = this.r + i;
        this.r = i3;
        int i4 = this.i;
        if (i3 >= i4) {
            this.r = i3 - i4;
        }
        int i5 = this.s - i;
        this.s = i5;
        int i6 = 0;
        if (i5 < 0) {
            this.s = 0;
        }
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((d0a) kqVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = kqVar.b;
            if (i8 > 0) {
                kqVar.b = i8 - 1;
            }
            i6 = i7;
        }
        if (this.p != 0) {
            return this.k[this.r];
        }
        int i9 = this.r;
        if (i9 == 0) {
            i9 = this.i;
        }
        return this.k[i9 - 1] + this.l[r7];
    }

    public final void k(long j, boolean z) {
        Throwable th;
        r3a r3aVar;
        long j2;
        n3a n3aVar = this.a;
        synchronized (this) {
            try {
                try {
                    int i = this.p;
                    j2 = -1;
                    if (i != 0) {
                        long[] jArr = this.n;
                        int i2 = this.r;
                        if (j >= jArr[i2]) {
                            if (z) {
                                try {
                                    int i3 = this.s;
                                    if (i3 != i) {
                                        i = i3 + 1;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    r3aVar = this;
                                    throw th;
                                }
                            }
                            int p = p(i2, i, j, false);
                            if (p != -1) {
                                j2 = j(p);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    r3aVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        n3aVar.b(j2);
    }

    public final void l() {
        long j;
        n3a n3aVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        n3aVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        uaf.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        uaf.f(z >= 0 && z <= this.p - this.s);
        int i2 = this.p - z;
        this.p = i2;
        this.w = Math.max(this.v, u(i2));
        if (z == 0 && this.z) {
            z2 = true;
        }
        this.z = z2;
        int i3 = this.x;
        if (i3 != -1 && i < i3) {
            this.x = -1;
        }
        int i4 = this.y;
        if (i4 != -1 && i < i4) {
            this.y = -1;
        }
        kq kqVar = this.c;
        SparseArray sparseArray = (SparseArray) kqVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((d0a) kqVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        kqVar.b = sparseArray.size() > 0 ? Math.min(kqVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        yz0 yz0Var;
        n3a n3aVar = this.a;
        long n = n(i);
        int i2 = n3aVar.b;
        uaf.f(n <= n3aVar.g);
        n3aVar.g = n;
        if (n != 0) {
            yz0 yz0Var2 = n3aVar.d;
            if (n != yz0Var2.a) {
                while (true) {
                    long j = n3aVar.g;
                    long j2 = yz0Var2.b;
                    yz0Var = (yz0) yz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        yz0Var2 = yz0Var;
                    }
                }
                yz0Var.getClass();
                if (((hk) yz0Var.c) != null) {
                    ue3 ue3Var = n3aVar.a;
                    synchronized (ue3Var) {
                        ((we3) ue3Var.d).c.z(yz0Var);
                        yz0 yz0Var3 = yz0Var;
                        while (yz0Var3 != null) {
                            hk hkVar = (hk) yz0Var3.c;
                            hkVar.getClass();
                            ue3Var.C(hkVar);
                            yz0Var3 = (yz0) yz0Var3.d;
                            if (yz0Var3 == null || ((hk) yz0Var3.c) == null) {
                                yz0Var3 = null;
                            }
                        }
                    }
                    yz0Var.c = null;
                    yz0Var.d = null;
                }
                yz0 yz0Var4 = new yz0(yz0Var2.b, i2);
                yz0Var2.d = yz0Var4;
                if (n3aVar.g == yz0Var2.b) {
                    yz0Var2 = yz0Var4;
                }
                n3aVar.f = yz0Var2;
                if (n3aVar.e == yz0Var) {
                    n3aVar.e = yz0Var4;
                    return;
                }
                return;
            }
        }
        n3aVar.a(n3aVar.d);
        yz0 yz0Var5 = new yz0(n3aVar.g, i2);
        n3aVar.d = yz0Var5;
        n3aVar.e = yz0Var5;
        n3aVar.f = yz0Var5;
    }

    public final int p(int i, int i2, long j, boolean z) {
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = this.n[i];
            if (j2 > j) {
                break;
            }
            if (!z || (this.m[i] & 1) != 0) {
                if (j2 == j) {
                    return i4;
                }
                i3 = i4;
            }
            i++;
            if (i == this.i) {
                i = 0;
            }
        }
        return i3;
    }

    public is4 q(is4 is4Var) {
        if (this.I == 0 || is4Var.y == Long.MAX_VALUE) {
            return is4Var;
        }
        hs4 a = is4Var.a();
        a.x = is4Var.y + this.I;
        return new is4(a);
    }

    public final synchronized long r() {
        return this.p == 0 ? Long.MIN_VALUE : this.n[this.r];
    }

    public final synchronized long s() {
        return this.w;
    }

    public final synchronized long t() {
        return Math.max(this.v, u(this.s));
    }

    public final long u(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int w = w(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.n[w]);
            if ((this.m[w] & 1) != 0) {
                return j;
            }
            w--;
            if (w == -1) {
                w = this.i - 1;
            }
        }
        return j;
    }

    public final int v() {
        return this.q + this.s;
    }

    public final int w(int i) {
        int i2 = this.r + i;
        int i3 = this.i;
        return i2 < i3 ? i2 : i2 - i3;
    }

    public final synchronized int x(long j, boolean z) {
        try {
            try {
                int w = w(this.s);
                int i = this.s;
                int i2 = this.p;
                if (!(i != i2) || j < this.n[w]) {
                    return 0;
                }
                if (j > this.w && z) {
                    return i2 - i;
                }
                int p = p(w, i2 - i, j, true);
                if (p == -1) {
                    return 0;
                }
                return p;
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final synchronized is4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // wec
    public final void d(long j) {
    }
}
