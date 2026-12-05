// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public class pz9 implements j9c {
    public boolean C;
    public mr4 D;
    public mr4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final lz9 a;
    public final st3 d;
    public final pt3 e;
    public oz9 f;
    public mr4 g;
    public mt3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final te1 b = new te1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public i9c[] o = new i9c[1000];
    public final xp c = new xp(new zv9((byte) 19));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public pz9(z17 z17Var, st3 st3Var, pt3 pt3Var) {
        this.d = st3Var;
        this.e = pt3Var;
        this.a = new lz9(z17Var);
    }

    public final synchronized boolean A(boolean z) {
        mr4 mr4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((nz9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((mr4Var = this.E) == null || mr4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        mt3 mt3Var = this.h;
        if (mt3Var == null || mt3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        mt3 mt3Var = this.h;
        if (mt3Var == null || mt3Var.e() != 1) {
            return;
        }
        lt3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(mr4 mr4Var, nm4 nm4Var) {
        kt3 kt3Var;
        boolean z;
        mr4 mr4Var2;
        mr4 mr4Var3 = this.g;
        if (mr4Var3 == null) {
            z = true;
            kt3Var = null;
        } else {
            kt3Var = mr4Var3.x;
            z = false;
        }
        this.g = mr4Var;
        kt3 kt3Var2 = mr4Var.x;
        st3 st3Var = this.d;
        if (st3Var != null) {
            int x = st3Var.x(mr4Var);
            lr4 a = mr4Var.a();
            a.W = x;
            mr4Var2 = new mr4(a);
        } else {
            mr4Var2 = mr4Var;
        }
        nm4Var.c = mr4Var2;
        nm4Var.b = this.h;
        if (st3Var != null) {
            if (z || !Objects.equals(kt3Var, kt3Var2)) {
                mt3 mt3Var = this.h;
                pt3 pt3Var = this.e;
                mt3 c = st3Var.c(pt3Var, mr4Var);
                this.h = c;
                nm4Var.b = c;
                if (mt3Var != null) {
                    mt3Var.c(pt3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(nm4 nm4Var, rb3 rb3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        te1 te1Var = this.b;
        synchronized (this) {
            rb3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    mr4 mr4Var = ((nz9) this.c.l(v)).a;
                    if (z2 || mr4Var != this.g) {
                        D(mr4Var, nm4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            rb3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                rb3Var.addFlag(TLObject.FLAG_29);
                            }
                            rb3Var.e = this.n[w];
                            te1Var.a = this.l[w];
                            te1Var.b = this.k[w];
                            te1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            rb3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                rb3Var.setFlags(4);
                rb3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                mr4 mr4Var2 = this.E;
                if (mr4Var2 == null || (!z2 && mr4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(mr4Var2, nm4Var);
                }
            }
        }
        if (i2 == -4 && !rb3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                lz9 lz9Var = this.a;
                te1 te1Var2 = this.b;
                if (z4) {
                    lz9.f(lz9Var.e, rb3Var, te1Var2, lz9Var.c);
                } else {
                    lz9Var.e = lz9.f(lz9Var.e, rb3Var, te1Var2, lz9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        lz9 lz9Var = this.a;
        sz0 sz0Var = lz9Var.d;
        if (((vj) sz0Var.c) != null) {
            z17 z17Var = lz9Var.a;
            synchronized (z17Var) {
                ((de3) z17Var.d).c.z(sz0Var);
                sz0 sz0Var2 = sz0Var;
                while (sz0Var2 != null) {
                    vj vjVar = (vj) sz0Var2.c;
                    vjVar.getClass();
                    z17Var.i0(vjVar);
                    sz0Var2 = (sz0) sz0Var2.d;
                    if (sz0Var2 == null || ((vj) sz0Var2.c) == null) {
                        sz0Var2 = null;
                    }
                }
            }
            sz0Var.c = null;
            sz0Var.d = null;
        }
        sz0 sz0Var3 = lz9Var.d;
        int i = lz9Var.b;
        q4f.p(((vj) sz0Var3.c) == null);
        sz0Var3.a = 0L;
        sz0Var3.b = i;
        sz0 sz0Var4 = lz9Var.d;
        lz9Var.e = sz0Var4;
        lz9Var.f = sz0Var4;
        lz9Var.g = 0L;
        lz9Var.a.B0();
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
        xp xpVar = this.c;
        SparseArray sparseArray = (SparseArray) xpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((zv9) xpVar.d).accept(sparseArray.valueAt(i2));
        }
        xpVar.b = -1;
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
        lz9 lz9Var = this.a;
        lz9Var.e = lz9Var.d;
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
        pz9 pz9Var;
        Throwable th;
        int w;
        long j2;
        pz9 pz9Var2;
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
                        pz9Var = this;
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
                        pz9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        pz9Var2 = this;
                        j3 = j;
                        p = pz9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    pz9Var2.t = j3;
                    pz9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                pz9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            pz9Var = this;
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
                q4f.f(z);
                this.s += i;
            }
        }
        z = false;
        q4f.f(z);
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
        mr4 mr4Var = this.E;
        if (mr4Var == null || (i3 = mr4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // j9c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, i9c i9cVar) {
        int i4;
        if (this.C) {
            mr4 mr4Var = this.D;
            mr4Var.getClass();
            g(mr4Var);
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
                    qnd.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, i9cVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, i9cVar);
    }

    @Override // j9c
    public final void b(l48 l48Var, int i, int i2) {
        while (i > 0) {
            lz9 lz9Var = this.a;
            int c = lz9Var.c(i);
            sz0 sz0Var = lz9Var.f;
            vj vjVar = (vj) sz0Var.c;
            l48Var.k(((int) (lz9Var.g - sz0Var.a)) + vjVar.b, c, vjVar.a);
            i -= c;
            long j = lz9Var.g + c;
            lz9Var.g = j;
            sz0 sz0Var2 = lz9Var.f;
            if (j == sz0Var2.b) {
                lz9Var.f = (sz0) sz0Var2.d;
            }
        }
    }

    @Override // j9c
    public final int c(y83 y83Var, int i, boolean z) {
        lz9 lz9Var = this.a;
        int c = lz9Var.c(i);
        sz0 sz0Var = lz9Var.f;
        vj vjVar = (vj) sz0Var.c;
        int read = y83Var.read(vjVar.a, ((int) (lz9Var.g - sz0Var.a)) + vjVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = lz9Var.g + read;
        lz9Var.g = j;
        sz0 sz0Var2 = lz9Var.f;
        if (j == sz0Var2.b) {
            lz9Var.f = (sz0) sz0Var2.d;
        }
        return read;
    }

    @Override // j9c
    public final /* synthetic */ void e(int i, l48 l48Var) {
        wub.b(this, l48Var, i);
    }

    @Override // j9c
    public final int f(y83 y83Var, int i, boolean z) {
        return c(y83Var, i, z);
    }

    @Override // j9c
    public final void g(mr4 mr4Var) {
        mr4 q = q(mr4Var);
        boolean z = false;
        this.C = false;
        this.D = mr4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((nz9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((nz9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (uk7.h(str) != 1 && uk7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (uk7.h(str2) != 1 && uk7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        oz9 oz9Var = this.f;
        if (oz9Var == null || !z) {
            return;
        }
        oz9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((nz9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, i9c i9cVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            q4f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = i9cVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        mr4 mr4Var = this.E;
        mr4Var.getClass();
        st3 st3Var = this.d;
        rt3 f = st3Var != null ? st3Var.f(this.e, mr4Var) : rt3.t;
        xp xpVar = this.c;
        int z = z();
        nz9 nz9Var = new nz9(mr4Var, f);
        SparseArray sparseArray2 = (SparseArray) xpVar.c;
        if (xpVar.b == -1) {
            q4f.p(sparseArray2.size() == 0);
            xpVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            q4f.f(z >= keyAt);
            if (keyAt == z) {
                ((zv9) xpVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, nz9Var);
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
            i9c[] i9cVarArr = new i9c[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, i9cVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, i9cVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = i9cVarArr;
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
        xp xpVar = this.c;
        SparseArray sparseArray = (SparseArray) xpVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((zv9) xpVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = xpVar.b;
            if (i8 > 0) {
                xpVar.b = i8 - 1;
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
        pz9 pz9Var;
        long j2;
        lz9 lz9Var = this.a;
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
                                    pz9Var = this;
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
                    pz9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        lz9Var.b(j2);
    }

    public final void l() {
        long j;
        lz9 lz9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        lz9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        q4f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        q4f.f(z >= 0 && z <= this.p - this.s);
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
        xp xpVar = this.c;
        SparseArray sparseArray = (SparseArray) xpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((zv9) xpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        xpVar.b = sparseArray.size() > 0 ? Math.min(xpVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        sz0 sz0Var;
        lz9 lz9Var = this.a;
        long n = n(i);
        int i2 = lz9Var.b;
        q4f.f(n <= lz9Var.g);
        lz9Var.g = n;
        if (n != 0) {
            sz0 sz0Var2 = lz9Var.d;
            if (n != sz0Var2.a) {
                while (true) {
                    long j = lz9Var.g;
                    long j2 = sz0Var2.b;
                    sz0Var = (sz0) sz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        sz0Var2 = sz0Var;
                    }
                }
                sz0Var.getClass();
                if (((vj) sz0Var.c) != null) {
                    z17 z17Var = lz9Var.a;
                    synchronized (z17Var) {
                        ((de3) z17Var.d).c.z(sz0Var);
                        sz0 sz0Var3 = sz0Var;
                        while (sz0Var3 != null) {
                            vj vjVar = (vj) sz0Var3.c;
                            vjVar.getClass();
                            z17Var.i0(vjVar);
                            sz0Var3 = (sz0) sz0Var3.d;
                            if (sz0Var3 == null || ((vj) sz0Var3.c) == null) {
                                sz0Var3 = null;
                            }
                        }
                    }
                    sz0Var.c = null;
                    sz0Var.d = null;
                }
                sz0 sz0Var4 = new sz0(sz0Var2.b, i2);
                sz0Var2.d = sz0Var4;
                if (lz9Var.g == sz0Var2.b) {
                    sz0Var2 = sz0Var4;
                }
                lz9Var.f = sz0Var2;
                if (lz9Var.e == sz0Var) {
                    lz9Var.e = sz0Var4;
                    return;
                }
                return;
            }
        }
        lz9Var.a(lz9Var.d);
        sz0 sz0Var5 = new sz0(lz9Var.g, i2);
        lz9Var.d = sz0Var5;
        lz9Var.e = sz0Var5;
        lz9Var.f = sz0Var5;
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

    public mr4 q(mr4 mr4Var) {
        if (this.I == 0 || mr4Var.y == Long.MAX_VALUE) {
            return mr4Var;
        }
        lr4 a = mr4Var.a();
        a.x = mr4Var.y + this.I;
        return new mr4(a);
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

    public final synchronized mr4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // j9c
    public final void d(long j) {
    }
}
