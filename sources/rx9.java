// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public class rx9 implements a7c {
    public boolean C;
    public kq4 D;
    public kq4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final nx9 a;
    public final xs3 d;
    public final us3 e;
    public qx9 f;
    public kq4 g;
    public rs3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final ge1 b = new ge1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public z6c[] o = new z6c[1000];
    public final jp c = new jp(new dw9((byte) 15));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public rx9(v07 v07Var, xs3 xs3Var, us3 us3Var) {
        this.d = xs3Var;
        this.e = us3Var;
        this.a = new nx9(v07Var);
    }

    public final synchronized boolean A(boolean z) {
        kq4 kq4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((px9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((kq4Var = this.E) == null || kq4Var == this.g)) {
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

    public final void D(kq4 kq4Var, jl4 jl4Var) {
        ps3 ps3Var;
        boolean z;
        kq4 kq4Var2;
        kq4 kq4Var3 = this.g;
        if (kq4Var3 == null) {
            z = true;
            ps3Var = null;
        } else {
            ps3Var = kq4Var3.x;
            z = false;
        }
        this.g = kq4Var;
        ps3 ps3Var2 = kq4Var.x;
        xs3 xs3Var = this.d;
        if (xs3Var != null) {
            int x = xs3Var.x(kq4Var);
            jq4 a = kq4Var.a();
            a.W = x;
            kq4Var2 = new kq4(a);
        } else {
            kq4Var2 = kq4Var;
        }
        jl4Var.c = kq4Var2;
        jl4Var.b = this.h;
        if (xs3Var != null) {
            if (z || !Objects.equals(ps3Var, ps3Var2)) {
                rs3 rs3Var = this.h;
                us3 us3Var = this.e;
                rs3 c = xs3Var.c(us3Var, kq4Var);
                this.h = c;
                jl4Var.b = c;
                if (rs3Var != null) {
                    rs3Var.c(us3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(jl4 jl4Var, ya3 ya3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        ge1 ge1Var = this.b;
        synchronized (this) {
            ya3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    kq4 kq4Var = ((px9) this.c.l(v)).a;
                    if (z2 || kq4Var != this.g) {
                        D(kq4Var, jl4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            ya3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ya3Var.addFlag(TLObject.FLAG_29);
                            }
                            ya3Var.e = this.n[w];
                            ge1Var.a = this.l[w];
                            ge1Var.b = this.k[w];
                            ge1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            ya3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                ya3Var.setFlags(4);
                ya3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                kq4 kq4Var2 = this.E;
                if (kq4Var2 == null || (!z2 && kq4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(kq4Var2, jl4Var);
                }
            }
        }
        if (i2 == -4 && !ya3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                nx9 nx9Var = this.a;
                ge1 ge1Var2 = this.b;
                if (z4) {
                    nx9.f(nx9Var.e, ya3Var, ge1Var2, nx9Var.c);
                } else {
                    nx9Var.e = nx9.f(nx9Var.e, ya3Var, ge1Var2, nx9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        nx9 nx9Var = this.a;
        fz0 fz0Var = nx9Var.d;
        if (((mj) fz0Var.c) != null) {
            v07 v07Var = nx9Var.a;
            synchronized (v07Var) {
                ((kd3) v07Var.d).c.z(fz0Var);
                fz0 fz0Var2 = fz0Var;
                while (fz0Var2 != null) {
                    mj mjVar = (mj) fz0Var2.c;
                    mjVar.getClass();
                    v07Var.h0(mjVar);
                    fz0Var2 = (fz0) fz0Var2.d;
                    if (fz0Var2 == null || ((mj) fz0Var2.c) == null) {
                        fz0Var2 = null;
                    }
                }
            }
            fz0Var.c = null;
            fz0Var.d = null;
        }
        fz0 fz0Var3 = nx9Var.d;
        int i = nx9Var.b;
        x1f.p(((mj) fz0Var3.c) == null);
        fz0Var3.a = 0L;
        fz0Var3.b = i;
        fz0 fz0Var4 = nx9Var.d;
        nx9Var.e = fz0Var4;
        nx9Var.f = fz0Var4;
        nx9Var.g = 0L;
        nx9Var.a.A0();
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((dw9) jpVar.d).accept(sparseArray.valueAt(i2));
        }
        jpVar.b = -1;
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
        nx9 nx9Var = this.a;
        nx9Var.e = nx9Var.d;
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
        rx9 rx9Var;
        Throwable th;
        int w;
        long j2;
        rx9 rx9Var2;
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
                        rx9Var = this;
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
                        rx9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        rx9Var2 = this;
                        j3 = j;
                        p = rx9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    rx9Var2.t = j3;
                    rx9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                rx9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            rx9Var = this;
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
                x1f.f(z);
                this.s += i;
            }
        }
        z = false;
        x1f.f(z);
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
        kq4 kq4Var = this.E;
        if (kq4Var == null || (i3 = kq4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // a7c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, z6c z6cVar) {
        int i4;
        if (this.C) {
            kq4 kq4Var = this.D;
            kq4Var.getClass();
            g(kq4Var);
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
                    ald.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, z6cVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, z6cVar);
    }

    @Override // a7c
    public final void b(m28 m28Var, int i, int i2) {
        while (i > 0) {
            nx9 nx9Var = this.a;
            int c = nx9Var.c(i);
            fz0 fz0Var = nx9Var.f;
            mj mjVar = (mj) fz0Var.c;
            m28Var.k(((int) (nx9Var.g - fz0Var.a)) + mjVar.b, c, mjVar.a);
            i -= c;
            long j = nx9Var.g + c;
            nx9Var.g = j;
            fz0 fz0Var2 = nx9Var.f;
            if (j == fz0Var2.b) {
                nx9Var.f = (fz0) fz0Var2.d;
            }
        }
    }

    @Override // a7c
    public final int c(f83 f83Var, int i, boolean z) {
        nx9 nx9Var = this.a;
        int c = nx9Var.c(i);
        fz0 fz0Var = nx9Var.f;
        mj mjVar = (mj) fz0Var.c;
        int read = f83Var.read(mjVar.a, ((int) (nx9Var.g - fz0Var.a)) + mjVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = nx9Var.g + read;
        nx9Var.g = j;
        fz0 fz0Var2 = nx9Var.f;
        if (j == fz0Var2.b) {
            nx9Var.f = (fz0) fz0Var2.d;
        }
        return read;
    }

    @Override // a7c
    public final /* synthetic */ void e(int i, m28 m28Var) {
        nsb.b(this, m28Var, i);
    }

    @Override // a7c
    public final int f(f83 f83Var, int i, boolean z) {
        return c(f83Var, i, z);
    }

    @Override // a7c
    public final void g(kq4 kq4Var) {
        kq4 q = q(kq4Var);
        boolean z = false;
        this.C = false;
        this.D = kq4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((px9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((px9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (pj7.h(str) != 1 && pj7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (pj7.h(str2) != 1 && pj7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        qx9 qx9Var = this.f;
        if (qx9Var == null || !z) {
            return;
        }
        qx9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((px9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, z6c z6cVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            x1f.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = z6cVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        kq4 kq4Var = this.E;
        kq4Var.getClass();
        xs3 xs3Var = this.d;
        ws3 f = xs3Var != null ? xs3Var.f(this.e, kq4Var) : ws3.t;
        jp jpVar = this.c;
        int z = z();
        px9 px9Var = new px9(kq4Var, f);
        SparseArray sparseArray2 = (SparseArray) jpVar.c;
        if (jpVar.b == -1) {
            x1f.p(sparseArray2.size() == 0);
            jpVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            x1f.f(z >= keyAt);
            if (keyAt == z) {
                ((dw9) jpVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, px9Var);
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
            z6c[] z6cVarArr = new z6c[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, z6cVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, z6cVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = z6cVarArr;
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((dw9) jpVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = jpVar.b;
            if (i8 > 0) {
                jpVar.b = i8 - 1;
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
        rx9 rx9Var;
        long j2;
        nx9 nx9Var = this.a;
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
                                    rx9Var = this;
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
                    rx9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        nx9Var.b(j2);
    }

    public final void l() {
        long j;
        nx9 nx9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        nx9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        x1f.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        x1f.f(z >= 0 && z <= this.p - this.s);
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
        jp jpVar = this.c;
        SparseArray sparseArray = (SparseArray) jpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((dw9) jpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        jpVar.b = sparseArray.size() > 0 ? Math.min(jpVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        fz0 fz0Var;
        nx9 nx9Var = this.a;
        long n = n(i);
        int i2 = nx9Var.b;
        x1f.f(n <= nx9Var.g);
        nx9Var.g = n;
        if (n != 0) {
            fz0 fz0Var2 = nx9Var.d;
            if (n != fz0Var2.a) {
                while (true) {
                    long j = nx9Var.g;
                    long j2 = fz0Var2.b;
                    fz0Var = (fz0) fz0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        fz0Var2 = fz0Var;
                    }
                }
                fz0Var.getClass();
                if (((mj) fz0Var.c) != null) {
                    v07 v07Var = nx9Var.a;
                    synchronized (v07Var) {
                        ((kd3) v07Var.d).c.z(fz0Var);
                        fz0 fz0Var3 = fz0Var;
                        while (fz0Var3 != null) {
                            mj mjVar = (mj) fz0Var3.c;
                            mjVar.getClass();
                            v07Var.h0(mjVar);
                            fz0Var3 = (fz0) fz0Var3.d;
                            if (fz0Var3 == null || ((mj) fz0Var3.c) == null) {
                                fz0Var3 = null;
                            }
                        }
                    }
                    fz0Var.c = null;
                    fz0Var.d = null;
                }
                fz0 fz0Var4 = new fz0(fz0Var2.b, i2);
                fz0Var2.d = fz0Var4;
                if (nx9Var.g == fz0Var2.b) {
                    fz0Var2 = fz0Var4;
                }
                nx9Var.f = fz0Var2;
                if (nx9Var.e == fz0Var) {
                    nx9Var.e = fz0Var4;
                    return;
                }
                return;
            }
        }
        nx9Var.a(nx9Var.d);
        fz0 fz0Var5 = new fz0(nx9Var.g, i2);
        nx9Var.d = fz0Var5;
        nx9Var.e = fz0Var5;
        nx9Var.f = fz0Var5;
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

    public kq4 q(kq4 kq4Var) {
        if (this.I == 0 || kq4Var.y == Long.MAX_VALUE) {
            return kq4Var;
        }
        jq4 a = kq4Var.a();
        a.x = kq4Var.y + this.I;
        return new kq4(a);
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

    public final synchronized kq4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // a7c
    public final void d(long j) {
    }
}
