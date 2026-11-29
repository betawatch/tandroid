// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public class rv9 implements y4c {
    public boolean C;
    public np4 D;
    public np4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final nv9 a;
    public final xs3 d;
    public final us3 e;
    public qv9 f;
    public np4 g;
    public rs3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final se1 b = new se1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public x4c[] o = new x4c[1000];
    public final kq c = new kq(new ou9((byte) 10));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public rv9(oz6 oz6Var, xs3 xs3Var, us3 us3Var) {
        this.d = xs3Var;
        this.e = us3Var;
        this.a = new nv9(oz6Var);
    }

    public final synchronized boolean A(boolean z) {
        np4 np4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((pv9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((np4Var = this.E) == null || np4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        rs3 rs3Var = this.h;
        if (rs3Var == null || rs3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        rs3 rs3Var = this.h;
        if (rs3Var == null || rs3Var.e() != 1) {
            return;
        }
        qs3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(np4 np4Var, pk4 pk4Var) {
        ps3 ps3Var;
        boolean z;
        np4 np4Var2;
        np4 np4Var3 = this.g;
        if (np4Var3 == null) {
            z = true;
            ps3Var = null;
        } else {
            ps3Var = np4Var3.x;
            z = false;
        }
        this.g = np4Var;
        ps3 ps3Var2 = np4Var.x;
        xs3 xs3Var = this.d;
        if (xs3Var != null) {
            int x = xs3Var.x(np4Var);
            mp4 a = np4Var.a();
            a.W = x;
            np4Var2 = new np4(a);
        } else {
            np4Var2 = np4Var;
        }
        pk4Var.c = np4Var2;
        pk4Var.b = this.h;
        if (xs3Var != null) {
            if (z || !Objects.equals(ps3Var, ps3Var2)) {
                rs3 rs3Var = this.h;
                us3 us3Var = this.e;
                rs3 c = xs3Var.c(us3Var, np4Var);
                this.h = c;
                pk4Var.b = c;
                if (rs3Var != null) {
                    rs3Var.c(us3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(pk4 pk4Var, ab3 ab3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        se1 se1Var = this.b;
        synchronized (this) {
            ab3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    np4 np4Var = ((pv9) this.c.l(v)).a;
                    if (z2 || np4Var != this.g) {
                        D(np4Var, pk4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            ab3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ab3Var.addFlag(TLObject.FLAG_29);
                            }
                            ab3Var.e = this.n[w];
                            se1Var.a = this.l[w];
                            se1Var.b = this.k[w];
                            se1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            ab3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                ab3Var.setFlags(4);
                ab3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                np4 np4Var2 = this.E;
                if (np4Var2 == null || (!z2 && np4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(np4Var2, pk4Var);
                }
            }
        }
        if (i2 == -4 && !ab3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                nv9 nv9Var = this.a;
                se1 se1Var2 = this.b;
                if (z4) {
                    nv9.f(nv9Var.e, ab3Var, se1Var2, nv9Var.c);
                } else {
                    nv9Var.e = nv9.f(nv9Var.e, ab3Var, se1Var2, nv9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        nv9 nv9Var = this.a;
        tz0 tz0Var = nv9Var.d;
        if (((nk) tz0Var.c) != null) {
            oz6 oz6Var = nv9Var.a;
            synchronized (oz6Var) {
                ((md3) oz6Var.d).c.z(tz0Var);
                tz0 tz0Var2 = tz0Var;
                while (tz0Var2 != null) {
                    nk nkVar = (nk) tz0Var2.c;
                    nkVar.getClass();
                    oz6Var.d0(nkVar);
                    tz0Var2 = (tz0) tz0Var2.d;
                    if (tz0Var2 == null || ((nk) tz0Var2.c) == null) {
                        tz0Var2 = null;
                    }
                }
            }
            tz0Var.c = null;
            tz0Var.d = null;
        }
        tz0 tz0Var3 = nv9Var.d;
        int i = nv9Var.b;
        kze.p(((nk) tz0Var3.c) == null);
        tz0Var3.a = 0L;
        tz0Var3.b = i;
        tz0 tz0Var4 = nv9Var.d;
        nv9Var.e = tz0Var4;
        nv9Var.f = tz0Var4;
        nv9Var.g = 0L;
        nv9Var.a.w0();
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
            ((ou9) kqVar.d).accept(sparseArray.valueAt(i2));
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
        nv9 nv9Var = this.a;
        nv9Var.e = nv9Var.d;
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
        rv9 rv9Var;
        Throwable th;
        int w;
        long j2;
        rv9 rv9Var2;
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
                        rv9Var = this;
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
                        rv9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        rv9Var2 = this;
                        j3 = j;
                        p = rv9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    rv9Var2.t = j3;
                    rv9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                rv9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            rv9Var = this;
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
                kze.f(z);
                this.s += i;
            }
        }
        z = false;
        kze.f(z);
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
        np4 np4Var = this.E;
        if (np4Var == null || (i3 = np4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // y4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, x4c x4cVar) {
        int i4;
        if (this.C) {
            np4 np4Var = this.D;
            np4Var.getClass();
            g(np4Var);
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
                    rid.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, x4cVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, x4cVar);
    }

    @Override // y4c
    public final void b(n08 n08Var, int i, int i2) {
        while (i > 0) {
            nv9 nv9Var = this.a;
            int c = nv9Var.c(i);
            tz0 tz0Var = nv9Var.f;
            nk nkVar = (nk) tz0Var.c;
            n08Var.k(((int) (nv9Var.g - tz0Var.a)) + nkVar.b, c, nkVar.a);
            i -= c;
            long j = nv9Var.g + c;
            nv9Var.g = j;
            tz0 tz0Var2 = nv9Var.f;
            if (j == tz0Var2.b) {
                nv9Var.f = (tz0) tz0Var2.d;
            }
        }
    }

    @Override // y4c
    public final int c(h83 h83Var, int i, boolean z) {
        nv9 nv9Var = this.a;
        int c = nv9Var.c(i);
        tz0 tz0Var = nv9Var.f;
        nk nkVar = (nk) tz0Var.c;
        int read = h83Var.read(nkVar.a, ((int) (nv9Var.g - tz0Var.a)) + nkVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = nv9Var.g + read;
        nv9Var.g = j;
        tz0 tz0Var2 = nv9Var.f;
        if (j == tz0Var2.b) {
            nv9Var.f = (tz0) tz0Var2.d;
        }
        return read;
    }

    @Override // y4c
    public final /* synthetic */ void e(int i, n08 n08Var) {
        yqb.b(this, n08Var, i);
    }

    @Override // y4c
    public final int f(h83 h83Var, int i, boolean z) {
        return c(h83Var, i, z);
    }

    @Override // y4c
    public final void g(np4 np4Var) {
        np4 q = q(np4Var);
        boolean z = false;
        this.C = false;
        this.D = np4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((pv9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((pv9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (hi7.h(str) != 1 && hi7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (hi7.h(str2) != 1 && hi7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        qv9 qv9Var = this.f;
        if (qv9Var == null || !z) {
            return;
        }
        qv9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((pv9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, x4c x4cVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            kze.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = x4cVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        np4 np4Var = this.E;
        np4Var.getClass();
        xs3 xs3Var = this.d;
        ws3 f = xs3Var != null ? xs3Var.f(this.e, np4Var) : ws3.t;
        kq kqVar = this.c;
        int z = z();
        pv9 pv9Var = new pv9(np4Var, f);
        SparseArray sparseArray2 = (SparseArray) kqVar.c;
        if (kqVar.b == -1) {
            kze.p(sparseArray2.size() == 0);
            kqVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            kze.f(z >= keyAt);
            if (keyAt == z) {
                ((ou9) kqVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, pv9Var);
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
            x4c[] x4cVarArr = new x4c[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, x4cVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, x4cVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = x4cVarArr;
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
            ((ou9) kqVar.d).accept(sparseArray.valueAt(i6));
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
        rv9 rv9Var;
        long j2;
        nv9 nv9Var = this.a;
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
                                    rv9Var = this;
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
                    rv9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        nv9Var.b(j2);
    }

    public final void l() {
        long j;
        nv9 nv9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        nv9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        kze.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        kze.f(z >= 0 && z <= this.p - this.s);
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
            ((ou9) kqVar.d).accept(sparseArray.valueAt(size));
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
        tz0 tz0Var;
        nv9 nv9Var = this.a;
        long n = n(i);
        int i2 = nv9Var.b;
        kze.f(n <= nv9Var.g);
        nv9Var.g = n;
        if (n != 0) {
            tz0 tz0Var2 = nv9Var.d;
            if (n != tz0Var2.a) {
                while (true) {
                    long j = nv9Var.g;
                    long j2 = tz0Var2.b;
                    tz0Var = (tz0) tz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        tz0Var2 = tz0Var;
                    }
                }
                tz0Var.getClass();
                if (((nk) tz0Var.c) != null) {
                    oz6 oz6Var = nv9Var.a;
                    synchronized (oz6Var) {
                        ((md3) oz6Var.d).c.z(tz0Var);
                        tz0 tz0Var3 = tz0Var;
                        while (tz0Var3 != null) {
                            nk nkVar = (nk) tz0Var3.c;
                            nkVar.getClass();
                            oz6Var.d0(nkVar);
                            tz0Var3 = (tz0) tz0Var3.d;
                            if (tz0Var3 == null || ((nk) tz0Var3.c) == null) {
                                tz0Var3 = null;
                            }
                        }
                    }
                    tz0Var.c = null;
                    tz0Var.d = null;
                }
                tz0 tz0Var4 = new tz0(tz0Var2.b, i2);
                tz0Var2.d = tz0Var4;
                if (nv9Var.g == tz0Var2.b) {
                    tz0Var2 = tz0Var4;
                }
                nv9Var.f = tz0Var2;
                if (nv9Var.e == tz0Var) {
                    nv9Var.e = tz0Var4;
                    return;
                }
                return;
            }
        }
        nv9Var.a(nv9Var.d);
        tz0 tz0Var5 = new tz0(nv9Var.g, i2);
        nv9Var.d = tz0Var5;
        nv9Var.e = tz0Var5;
        nv9Var.f = tz0Var5;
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

    public np4 q(np4 np4Var) {
        if (this.I == 0 || np4Var.y == Long.MAX_VALUE) {
            return np4Var;
        }
        mp4 a = np4Var.a();
        a.x = np4Var.y + this.I;
        return new np4(a);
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

    public final synchronized np4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // y4c
    public final void d(long j) {
    }
}
