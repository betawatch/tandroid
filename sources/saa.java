// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public class saa implements z5e {
    public boolean C;
    public cx4 D;
    public cx4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final naa a;
    public final fy3 d;
    public final cy3 e;
    public raa f;
    public cx4 g;
    public zx3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final qg1 b = new qg1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public y5e[] o = new y5e[1000];
    public final jr c = new jr(new jv9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public saa(t63 t63Var, fy3 fy3Var, cy3 cy3Var) {
        this.d = fy3Var;
        this.e = cy3Var;
        this.a = new naa(t63Var);
    }

    public final synchronized boolean A(boolean z) {
        cx4 cx4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((qaa) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((cx4Var = this.E) == null || cx4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        zx3 zx3Var = this.h;
        if (zx3Var == null || zx3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        zx3 zx3Var = this.h;
        if (zx3Var == null || zx3Var.e() != 1) {
            return;
        }
        yx3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(cx4 cx4Var, ti4 ti4Var) {
        xx3 xx3Var;
        boolean z;
        cx4 cx4Var2;
        cx4 cx4Var3 = this.g;
        if (cx4Var3 == null) {
            z = true;
            xx3Var = null;
        } else {
            xx3Var = cx4Var3.x;
            z = false;
        }
        this.g = cx4Var;
        xx3 xx3Var2 = cx4Var.x;
        fy3 fy3Var = this.d;
        if (fy3Var != null) {
            int C0 = fy3Var.C0(cx4Var);
            bx4 a = cx4Var.a();
            a.W = C0;
            cx4Var2 = new cx4(a);
        } else {
            cx4Var2 = cx4Var;
        }
        ti4Var.c = cx4Var2;
        ti4Var.b = this.h;
        if (fy3Var != null) {
            if (z || !Objects.equals(xx3Var, xx3Var2)) {
                zx3 zx3Var = this.h;
                cy3 cy3Var = this.e;
                zx3 f = fy3Var.f(cy3Var, cx4Var);
                this.h = f;
                ti4Var.b = f;
                if (zx3Var != null) {
                    zx3Var.c(cy3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(ti4 ti4Var, te3 te3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        qg1 qg1Var = this.b;
        synchronized (this) {
            te3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    cx4 cx4Var = ((qaa) this.c.m(v)).a;
                    if (z2 || cx4Var != this.g) {
                        D(cx4Var, ti4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            te3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                te3Var.addFlag(TLObject.FLAG_29);
                            }
                            te3Var.e = this.n[w];
                            qg1Var.a = this.l[w];
                            qg1Var.b = this.k[w];
                            qg1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            te3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                te3Var.setFlags(4);
                te3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                cx4 cx4Var2 = this.E;
                if (cx4Var2 == null || (!z2 && cx4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(cx4Var2, ti4Var);
                }
            }
        }
        if (i2 == -4 && !te3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                naa naaVar = this.a;
                qg1 qg1Var2 = this.b;
                if (z4) {
                    naa.f(naaVar.e, te3Var, qg1Var2, naaVar.c);
                } else {
                    naaVar.e = naa.f(naaVar.e, te3Var, qg1Var2, naaVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        naa naaVar = this.a;
        k11 k11Var = naaVar.d;
        if (((gl) k11Var.c) != null) {
            t63 t63Var = naaVar.a;
            synchronized (t63Var) {
                ((qh3) t63Var.d).c.z(k11Var);
                k11 k11Var2 = k11Var;
                while (k11Var2 != null) {
                    gl glVar = (gl) k11Var2.c;
                    glVar.getClass();
                    t63Var.z(glVar);
                    k11Var2 = (k11) k11Var2.d;
                    if (k11Var2 == null || ((gl) k11Var2.c) == null) {
                        k11Var2 = null;
                    }
                }
            }
            k11Var.c = null;
            k11Var.d = null;
        }
        k11 k11Var3 = naaVar.d;
        int i = naaVar.b;
        i4h.q(((gl) k11Var3.c) == null);
        k11Var3.a = 0L;
        k11Var3.b = i;
        k11 k11Var4 = naaVar.d;
        naaVar.e = k11Var4;
        naaVar.f = k11Var4;
        naaVar.g = 0L;
        naaVar.a.B();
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
        jr jrVar = this.c;
        SparseArray sparseArray = (SparseArray) jrVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((jv9) jrVar.d).accept(sparseArray.valueAt(i2));
        }
        jrVar.b = -1;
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
        naa naaVar = this.a;
        naaVar.e = naaVar.d;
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
        saa saaVar;
        Throwable th;
        int w;
        long j2;
        saa saaVar2;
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
                        saaVar = this;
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
                        saaVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        saaVar2 = this;
                        j3 = j;
                        p = saaVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    saaVar2.t = j3;
                    saaVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                saaVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            saaVar = this;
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
                i4h.f(z);
                this.s += i;
            }
        }
        z = false;
        i4h.f(z);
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
        cx4 cx4Var = this.E;
        if (cx4Var == null || (i3 = cx4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // z5e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, y5e y5eVar) {
        int i4;
        if (this.C) {
            cx4 cx4Var = this.D;
            cx4Var.getClass();
            g(cx4Var);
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
                    rmf.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, y5eVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, y5eVar);
    }

    @Override // z5e
    public final void b(te8 te8Var, int i, int i2) {
        while (i > 0) {
            naa naaVar = this.a;
            int c = naaVar.c(i);
            k11 k11Var = naaVar.f;
            gl glVar = (gl) k11Var.c;
            te8Var.k(((int) (naaVar.g - k11Var.a)) + glVar.b, c, glVar.a);
            i -= c;
            long j = naaVar.g + c;
            naaVar.g = j;
            k11 k11Var2 = naaVar.f;
            if (j == k11Var2.b) {
                naaVar.f = (k11) k11Var2.d;
            }
        }
    }

    @Override // z5e
    public final int c(wb3 wb3Var, int i, boolean z) {
        naa naaVar = this.a;
        int c = naaVar.c(i);
        k11 k11Var = naaVar.f;
        gl glVar = (gl) k11Var.c;
        int read = wb3Var.read(glVar.a, ((int) (naaVar.g - k11Var.a)) + glVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = naaVar.g + read;
        naaVar.g = j;
        k11 k11Var2 = naaVar.f;
        if (j == k11Var2.b) {
            naaVar.f = (k11) k11Var2.d;
        }
        return read;
    }

    @Override // z5e
    public final /* synthetic */ void e(int i, te8 te8Var) {
        ayb.e(this, te8Var, i);
    }

    @Override // z5e
    public final int f(wb3 wb3Var, int i, boolean z) {
        return c(wb3Var, i, z);
    }

    @Override // z5e
    public final void g(cx4 cx4Var) {
        cx4 q = q(cx4Var);
        boolean z = false;
        this.C = false;
        this.D = cx4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((qaa) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((qaa) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (vt7.h(str) != 1 && vt7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (vt7.h(str2) != 1 && vt7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        raa raaVar = this.f;
        if (raaVar == null || !z) {
            return;
        }
        raaVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((qaa) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, y5e y5eVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            i4h.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = y5eVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        cx4 cx4Var = this.E;
        cx4Var.getClass();
        fy3 fy3Var = this.d;
        ey3 g = fy3Var != null ? fy3Var.g(this.e, cx4Var) : ey3.t;
        jr jrVar = this.c;
        int z = z();
        qaa qaaVar = new qaa(cx4Var, g);
        SparseArray sparseArray2 = (SparseArray) jrVar.c;
        if (jrVar.b == -1) {
            i4h.q(sparseArray2.size() == 0);
            jrVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            i4h.f(z >= keyAt);
            if (keyAt == z) {
                ((jv9) jrVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, qaaVar);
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
            y5e[] y5eVarArr = new y5e[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, y5eVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, y5eVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = y5eVarArr;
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
        jr jrVar = this.c;
        SparseArray sparseArray = (SparseArray) jrVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((jv9) jrVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = jrVar.b;
            if (i8 > 0) {
                jrVar.b = i8 - 1;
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
        saa saaVar;
        long j2;
        naa naaVar = this.a;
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
                                    saaVar = this;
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
                    saaVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        naaVar.b(j2);
    }

    public final void l() {
        long j;
        naa naaVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        naaVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        i4h.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        i4h.f(z >= 0 && z <= this.p - this.s);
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
        jr jrVar = this.c;
        SparseArray sparseArray = (SparseArray) jrVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((jv9) jrVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        jrVar.b = sparseArray.size() > 0 ? Math.min(jrVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        k11 k11Var;
        naa naaVar = this.a;
        long n = n(i);
        int i2 = naaVar.b;
        i4h.f(n <= naaVar.g);
        naaVar.g = n;
        if (n != 0) {
            k11 k11Var2 = naaVar.d;
            if (n != k11Var2.a) {
                while (true) {
                    long j = naaVar.g;
                    long j2 = k11Var2.b;
                    k11Var = (k11) k11Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        k11Var2 = k11Var;
                    }
                }
                k11Var.getClass();
                if (((gl) k11Var.c) != null) {
                    t63 t63Var = naaVar.a;
                    synchronized (t63Var) {
                        ((qh3) t63Var.d).c.z(k11Var);
                        k11 k11Var3 = k11Var;
                        while (k11Var3 != null) {
                            gl glVar = (gl) k11Var3.c;
                            glVar.getClass();
                            t63Var.z(glVar);
                            k11Var3 = (k11) k11Var3.d;
                            if (k11Var3 == null || ((gl) k11Var3.c) == null) {
                                k11Var3 = null;
                            }
                        }
                    }
                    k11Var.c = null;
                    k11Var.d = null;
                }
                k11 k11Var4 = new k11(k11Var2.b, i2);
                k11Var2.d = k11Var4;
                if (naaVar.g == k11Var2.b) {
                    k11Var2 = k11Var4;
                }
                naaVar.f = k11Var2;
                if (naaVar.e == k11Var) {
                    naaVar.e = k11Var4;
                    return;
                }
                return;
            }
        }
        naaVar.a(naaVar.d);
        k11 k11Var5 = new k11(naaVar.g, i2);
        naaVar.d = k11Var5;
        naaVar.e = k11Var5;
        naaVar.f = k11Var5;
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

    public cx4 q(cx4 cx4Var) {
        if (this.I == 0 || cx4Var.y == Long.MAX_VALUE) {
            return cx4Var;
        }
        bx4 a = cx4Var.a();
        a.x = cx4Var.y + this.I;
        return new cx4(a);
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

    public final synchronized cx4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // z5e
    public final void d(long j) {
    }
}
