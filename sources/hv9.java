// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public class hv9 implements o4c {
    public boolean C;
    public ip4 D;
    public ip4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final dv9 a;
    public final zr3 d;
    public final wr3 e;
    public gv9 f;
    public ip4 g;
    public tr3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final ud1 b = new ud1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public n4c[] o = new n4c[1000];
    public final kp c = new kp(new eu9((byte) 4));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public hv9(vy6 vy6Var, zr3 zr3Var, wr3 wr3Var) {
        this.d = zr3Var;
        this.e = wr3Var;
        this.a = new dv9(vy6Var);
    }

    public final synchronized boolean A(boolean z) {
        ip4 ip4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((fv9) this.c.l(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((ip4Var = this.E) == null || ip4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        tr3 tr3Var = this.h;
        if (tr3Var == null || tr3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        tr3 tr3Var = this.h;
        if (tr3Var == null || tr3Var.e() != 1) {
            return;
        }
        sr3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(ip4 ip4Var, vn4 vn4Var) {
        rr3 rr3Var;
        boolean z;
        ip4 ip4Var2;
        ip4 ip4Var3 = this.g;
        if (ip4Var3 == null) {
            z = true;
            rr3Var = null;
        } else {
            rr3Var = ip4Var3.x;
            z = false;
        }
        this.g = ip4Var;
        rr3 rr3Var2 = ip4Var.x;
        zr3 zr3Var = this.d;
        if (zr3Var != null) {
            int x = zr3Var.x(ip4Var);
            hp4 a = ip4Var.a();
            a.W = x;
            ip4Var2 = new ip4(a);
        } else {
            ip4Var2 = ip4Var;
        }
        vn4Var.c = ip4Var2;
        vn4Var.b = this.h;
        if (zr3Var != null) {
            if (z || !Objects.equals(rr3Var, rr3Var2)) {
                tr3 tr3Var = this.h;
                wr3 wr3Var = this.e;
                tr3 c = zr3Var.c(wr3Var, ip4Var);
                this.h = c;
                vn4Var.b = c;
                if (tr3Var != null) {
                    tr3Var.c(wr3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(vn4 vn4Var, ba3 ba3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        ud1 ud1Var = this.b;
        synchronized (this) {
            ba3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    ip4 ip4Var = ((fv9) this.c.l(v)).a;
                    if (z2 || ip4Var != this.g) {
                        D(ip4Var, vn4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            ba3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                ba3Var.addFlag(TLObject.FLAG_29);
                            }
                            ba3Var.e = this.n[w];
                            ud1Var.a = this.l[w];
                            ud1Var.b = this.k[w];
                            ud1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            ba3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                ba3Var.setFlags(4);
                ba3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                ip4 ip4Var2 = this.E;
                if (ip4Var2 == null || (!z2 && ip4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(ip4Var2, vn4Var);
                }
            }
        }
        if (i2 == -4 && !ba3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                dv9 dv9Var = this.a;
                ud1 ud1Var2 = this.b;
                if (z4) {
                    dv9.f(dv9Var.e, ba3Var, ud1Var2, dv9Var.c);
                } else {
                    dv9Var.e = dv9.f(dv9Var.e, ba3Var, ud1Var2, dv9Var.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        dv9 dv9Var = this.a;
        uy0 uy0Var = dv9Var.d;
        if (((mj) uy0Var.c) != null) {
            vy6 vy6Var = dv9Var.a;
            synchronized (vy6Var) {
                ((nc3) vy6Var.d).c.z(uy0Var);
                uy0 uy0Var2 = uy0Var;
                while (uy0Var2 != null) {
                    mj mjVar = (mj) uy0Var2.c;
                    mjVar.getClass();
                    vy6Var.h0(mjVar);
                    uy0Var2 = (uy0) uy0Var2.d;
                    if (uy0Var2 == null || ((mj) uy0Var2.c) == null) {
                        uy0Var2 = null;
                    }
                }
            }
            uy0Var.c = null;
            uy0Var.d = null;
        }
        uy0 uy0Var3 = dv9Var.d;
        int i = dv9Var.b;
        yye.p(((mj) uy0Var3.c) == null);
        uy0Var3.a = 0L;
        uy0Var3.b = i;
        uy0 uy0Var4 = dv9Var.d;
        dv9Var.e = uy0Var4;
        dv9Var.f = uy0Var4;
        dv9Var.g = 0L;
        dv9Var.a.y0();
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
        kp kpVar = this.c;
        SparseArray sparseArray = (SparseArray) kpVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((eu9) kpVar.d).accept(sparseArray.valueAt(i2));
        }
        kpVar.b = -1;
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
        dv9 dv9Var = this.a;
        dv9Var.e = dv9Var.d;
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
        hv9 hv9Var;
        Throwable th;
        int w;
        long j2;
        hv9 hv9Var2;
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
                        hv9Var = this;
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
                        hv9Var2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        hv9Var2 = this;
                        j3 = j;
                        p = hv9Var2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    hv9Var2.t = j3;
                    hv9Var2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                hv9Var = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            hv9Var = this;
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
                yye.f(z);
                this.s += i;
            }
        }
        z = false;
        yye.f(z);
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
        ip4 ip4Var = this.E;
        if (ip4Var == null || (i3 = ip4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // o4c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, n4c n4cVar) {
        int i4;
        if (this.C) {
            ip4 ip4Var = this.D;
            ip4Var.getClass();
            g(ip4Var);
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
                    bid.f("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, n4cVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, n4cVar);
    }

    @Override // o4c
    public final void b(b08 b08Var, int i, int i2) {
        while (i > 0) {
            dv9 dv9Var = this.a;
            int c = dv9Var.c(i);
            uy0 uy0Var = dv9Var.f;
            mj mjVar = (mj) uy0Var.c;
            b08Var.k(((int) (dv9Var.g - uy0Var.a)) + mjVar.b, c, mjVar.a);
            i -= c;
            long j = dv9Var.g + c;
            dv9Var.g = j;
            uy0 uy0Var2 = dv9Var.f;
            if (j == uy0Var2.b) {
                dv9Var.f = (uy0) uy0Var2.d;
            }
        }
    }

    @Override // o4c
    public final int c(i73 i73Var, int i, boolean z) {
        dv9 dv9Var = this.a;
        int c = dv9Var.c(i);
        uy0 uy0Var = dv9Var.f;
        mj mjVar = (mj) uy0Var.c;
        int read = i73Var.read(mjVar.a, ((int) (dv9Var.g - uy0Var.a)) + mjVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = dv9Var.g + read;
        dv9Var.g = j;
        uy0 uy0Var2 = dv9Var.f;
        if (j == uy0Var2.b) {
            dv9Var.f = (uy0) uy0Var2.d;
        }
        return read;
    }

    @Override // o4c
    public final /* synthetic */ void e(int i, b08 b08Var) {
        mqb.b(this, b08Var, i);
    }

    @Override // o4c
    public final int f(i73 i73Var, int i, boolean z) {
        return c(i73Var, i, z);
    }

    @Override // o4c
    public final void g(ip4 ip4Var) {
        ip4 q = q(ip4Var);
        boolean z = false;
        this.C = false;
        this.D = ip4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((fv9) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((fv9) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (lh7.h(str) != 1 && lh7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (lh7.h(str2) != 1 && lh7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        gv9 gv9Var = this.f;
        if (gv9Var == null || !z) {
            return;
        }
        gv9Var.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((fv9) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, n4c n4cVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            yye.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = n4cVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        ip4 ip4Var = this.E;
        ip4Var.getClass();
        zr3 zr3Var = this.d;
        yr3 f = zr3Var != null ? zr3Var.f(this.e, ip4Var) : yr3.t;
        kp kpVar = this.c;
        int z = z();
        fv9 fv9Var = new fv9(ip4Var, f);
        SparseArray sparseArray2 = (SparseArray) kpVar.c;
        if (kpVar.b == -1) {
            yye.p(sparseArray2.size() == 0);
            kpVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            yye.f(z >= keyAt);
            if (keyAt == z) {
                ((eu9) kpVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, fv9Var);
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
            n4c[] n4cVarArr = new n4c[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, n4cVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, n4cVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = n4cVarArr;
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
        kp kpVar = this.c;
        SparseArray sparseArray = (SparseArray) kpVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((eu9) kpVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = kpVar.b;
            if (i8 > 0) {
                kpVar.b = i8 - 1;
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
        hv9 hv9Var;
        long j2;
        dv9 dv9Var = this.a;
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
                                    hv9Var = this;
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
                    hv9Var = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        dv9Var.b(j2);
    }

    public final void l() {
        long j;
        dv9 dv9Var = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        dv9Var.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        yye.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        yye.f(z >= 0 && z <= this.p - this.s);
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
        kp kpVar = this.c;
        SparseArray sparseArray = (SparseArray) kpVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((eu9) kpVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        kpVar.b = sparseArray.size() > 0 ? Math.min(kpVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        uy0 uy0Var;
        dv9 dv9Var = this.a;
        long n = n(i);
        int i2 = dv9Var.b;
        yye.f(n <= dv9Var.g);
        dv9Var.g = n;
        if (n != 0) {
            uy0 uy0Var2 = dv9Var.d;
            if (n != uy0Var2.a) {
                while (true) {
                    long j = dv9Var.g;
                    long j2 = uy0Var2.b;
                    uy0Var = (uy0) uy0Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        uy0Var2 = uy0Var;
                    }
                }
                uy0Var.getClass();
                if (((mj) uy0Var.c) != null) {
                    vy6 vy6Var = dv9Var.a;
                    synchronized (vy6Var) {
                        ((nc3) vy6Var.d).c.z(uy0Var);
                        uy0 uy0Var3 = uy0Var;
                        while (uy0Var3 != null) {
                            mj mjVar = (mj) uy0Var3.c;
                            mjVar.getClass();
                            vy6Var.h0(mjVar);
                            uy0Var3 = (uy0) uy0Var3.d;
                            if (uy0Var3 == null || ((mj) uy0Var3.c) == null) {
                                uy0Var3 = null;
                            }
                        }
                    }
                    uy0Var.c = null;
                    uy0Var.d = null;
                }
                uy0 uy0Var4 = new uy0(uy0Var2.b, i2);
                uy0Var2.d = uy0Var4;
                if (dv9Var.g == uy0Var2.b) {
                    uy0Var2 = uy0Var4;
                }
                dv9Var.f = uy0Var2;
                if (dv9Var.e == uy0Var) {
                    dv9Var.e = uy0Var4;
                    return;
                }
                return;
            }
        }
        dv9Var.a(dv9Var.d);
        uy0 uy0Var5 = new uy0(dv9Var.g, i2);
        dv9Var.d = uy0Var5;
        dv9Var.e = uy0Var5;
        dv9Var.f = uy0Var5;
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

    public ip4 q(ip4 ip4Var) {
        if (this.I == 0 || ip4Var.y == Long.MAX_VALUE) {
            return ip4Var;
        }
        hp4 a = ip4Var.a();
        a.x = ip4Var.y + this.I;
        return new ip4(a);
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

    public final synchronized ip4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // o4c
    public final void d(long j) {
    }
}
