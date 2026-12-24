// default package

import android.util.SparseArray;
import j$.util.Objects;
import java.io.EOFException;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public class aba implements vmc {
    public boolean C;
    public ix4 D;
    public ix4 E;
    public long F;
    public boolean H;
    public long I;
    public boolean J;
    public final vaa a;
    public final ly3 d;
    public final iy3 e;
    public zaa f;
    public ix4 g;
    public fy3 h;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean z;
    public final wg1 b = new wg1();
    public int i = 1000;
    public long[] j = new long[1000];
    public long[] k = new long[1000];
    public long[] n = new long[1000];
    public int[] m = new int[1000];
    public int[] l = new int[1000];
    public umc[] o = new umc[1000];
    public final lr c = new lr(new ov9((byte) 24));
    public long t = Long.MIN_VALUE;
    public long v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;
    public boolean B = true;
    public boolean A = true;
    public boolean G = true;
    public long u = Long.MIN_VALUE;
    public int x = -1;
    public int y = -1;

    public aba(b73 b73Var, ly3 ly3Var, iy3 iy3Var) {
        this.d = ly3Var;
        this.e = iy3Var;
        this.a = new vaa(b73Var);
    }

    public final synchronized boolean A(boolean z) {
        ix4 ix4Var;
        int v = v();
        int i = this.x;
        boolean z2 = true;
        if (i != -1 && v >= i) {
            return true;
        }
        if (this.s != this.p) {
            if (!(i == -1 && this.y != -1 && v() >= this.y)) {
                if (((yaa) this.c.m(v)).a != this.g) {
                    return true;
                }
                return B(w(this.s));
            }
        }
        if (!z && !this.z && ((ix4Var = this.E) == null || ix4Var == this.g)) {
            z2 = false;
        }
        return z2;
    }

    public final boolean B(int i) {
        fy3 fy3Var = this.h;
        if (fy3Var == null || fy3Var.e() == 4) {
            return true;
        }
        return (this.m[i] & TLObject.FLAG_30) == 0 && this.h.b();
    }

    public final void C() {
        fy3 fy3Var = this.h;
        if (fy3Var == null || fy3Var.e() != 1) {
            return;
        }
        ey3 g = this.h.g();
        g.getClass();
        throw g;
    }

    public final void D(ix4 ix4Var, aj4 aj4Var) {
        dy3 dy3Var;
        boolean z;
        ix4 ix4Var2;
        ix4 ix4Var3 = this.g;
        if (ix4Var3 == null) {
            z = true;
            dy3Var = null;
        } else {
            dy3Var = ix4Var3.x;
            z = false;
        }
        this.g = ix4Var;
        dy3 dy3Var2 = ix4Var.x;
        ly3 ly3Var = this.d;
        if (ly3Var != null) {
            int E0 = ly3Var.E0(ix4Var);
            hx4 a = ix4Var.a();
            a.W = E0;
            ix4Var2 = new ix4(a);
        } else {
            ix4Var2 = ix4Var;
        }
        aj4Var.c = ix4Var2;
        aj4Var.b = this.h;
        if (ly3Var != null) {
            if (z || !Objects.equals(dy3Var, dy3Var2)) {
                fy3 fy3Var = this.h;
                iy3 iy3Var = this.e;
                fy3 g = ly3Var.g(iy3Var, ix4Var);
                this.h = g;
                aj4Var.b = g;
                if (fy3Var != null) {
                    fy3Var.c(iy3Var);
                }
            }
        }
    }

    public final synchronized long E() {
        return this.s != this.p ? this.j[w(this.s)] : this.F;
    }

    public final int F(aj4 aj4Var, bf3 bf3Var, int i, boolean z) {
        int i2;
        boolean z2 = (i & 2) != 0;
        wg1 wg1Var = this.b;
        synchronized (this) {
            bf3Var.d = false;
            int v = v();
            int i3 = this.x;
            boolean z3 = i3 != -1 && v >= i3;
            i2 = -5;
            if (this.s != this.p) {
                if (!(i3 == -1 && this.y != -1 && v() >= this.y) && !z3) {
                    ix4 ix4Var = ((yaa) this.c.m(v)).a;
                    if (z2 || ix4Var != this.g) {
                        D(ix4Var, aj4Var);
                    } else {
                        int w = w(this.s);
                        if (B(w)) {
                            bf3Var.setFlags(this.m[w]);
                            if (this.s == this.p - 1 && (z || this.z)) {
                                bf3Var.addFlag(TLObject.FLAG_29);
                            }
                            bf3Var.e = this.n[w];
                            wg1Var.a = this.l[w];
                            wg1Var.b = this.k[w];
                            wg1Var.c = this.o[w];
                            i2 = -4;
                        } else {
                            bf3Var.d = true;
                            i2 = -3;
                        }
                    }
                }
            }
            if (z || this.z || z3) {
                bf3Var.setFlags(4);
                bf3Var.e = Long.MIN_VALUE;
                i2 = -4;
            } else {
                ix4 ix4Var2 = this.E;
                if (ix4Var2 == null || (!z2 && ix4Var2 == this.g)) {
                    i2 = -3;
                } else {
                    D(ix4Var2, aj4Var);
                }
            }
        }
        if (i2 == -4 && !bf3Var.isEndOfStream()) {
            boolean z4 = (i & 1) != 0;
            if ((i & 4) == 0) {
                vaa vaaVar = this.a;
                wg1 wg1Var2 = this.b;
                if (z4) {
                    vaa.f(vaaVar.e, bf3Var, wg1Var2, vaaVar.c);
                } else {
                    vaaVar.e = vaa.f(vaaVar.e, bf3Var, wg1Var2, vaaVar.c);
                }
            }
            if (!z4) {
                this.s++;
            }
        }
        return i2;
    }

    public final void G(boolean z) {
        vaa vaaVar = this.a;
        q11 q11Var = vaaVar.d;
        if (((il) q11Var.c) != null) {
            b73 b73Var = vaaVar.a;
            synchronized (b73Var) {
                ((yh3) b73Var.d).c.z(q11Var);
                q11 q11Var2 = q11Var;
                while (q11Var2 != null) {
                    il ilVar = (il) q11Var2.c;
                    ilVar.getClass();
                    b73Var.z(ilVar);
                    q11Var2 = (q11) q11Var2.d;
                    if (q11Var2 == null || ((il) q11Var2.c) == null) {
                        q11Var2 = null;
                    }
                }
            }
            q11Var.c = null;
            q11Var.d = null;
        }
        q11 q11Var3 = vaaVar.d;
        int i = vaaVar.b;
        alf.q(((il) q11Var3.c) == null);
        q11Var3.a = 0L;
        q11Var3.b = i;
        q11 q11Var4 = vaaVar.d;
        vaaVar.e = q11Var4;
        vaaVar.f = q11Var4;
        vaaVar.g = 0L;
        vaaVar.a.B();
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
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            ((ov9) lrVar.d).accept(sparseArray.valueAt(i2));
        }
        lrVar.b = -1;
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
        vaa vaaVar = this.a;
        vaaVar.e = vaaVar.d;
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
        aba abaVar;
        Throwable th;
        int w;
        long j2;
        aba abaVar2;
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
                        abaVar = this;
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
                        abaVar2 = this;
                        p = i5;
                        j3 = j;
                    } else {
                        int i6 = i2 - i;
                        abaVar2 = this;
                        j3 = j;
                        p = abaVar2.p(w, i6, j3, true);
                    }
                    if (p == -1) {
                        return false;
                    }
                    abaVar2.t = j3;
                    abaVar2.s += p;
                    return true;
                }
            } catch (Throwable th4) {
                abaVar = this;
                th = th4;
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            abaVar = this;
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
                alf.f(z);
                this.s += i;
            }
        }
        z = false;
        alf.f(z);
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
        ix4 ix4Var = this.E;
        if (ix4Var == null || (i3 = ix4Var.v) == -1) {
            i3 = 16;
        }
        if (i5 >= i3 + 1 || z || z2) {
            this.x = i4;
            this.y = -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // vmc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j, int i, int i2, int i3, umc umcVar) {
        int i4;
        if (this.C) {
            ix4 ix4Var = this.D;
            ix4Var.getClass();
            g(ix4Var);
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
                    j3e.g("SampleQueue", "Overriding unexpected non-sync sample for format: " + this.E);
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
                h(j2, i4, (this.a.g - i2) - i3, i2, umcVar);
            }
        }
        i4 = i;
        if (this.J) {
        }
        h(j2, i4, (this.a.g - i2) - i3, i2, umcVar);
    }

    @Override // vmc
    public final void b(ye8 ye8Var, int i, int i2) {
        while (i > 0) {
            vaa vaaVar = this.a;
            int c = vaaVar.c(i);
            q11 q11Var = vaaVar.f;
            il ilVar = (il) q11Var.c;
            ye8Var.k(((int) (vaaVar.g - q11Var.a)) + ilVar.b, c, ilVar.a);
            i -= c;
            long j = vaaVar.g + c;
            vaaVar.g = j;
            q11 q11Var2 = vaaVar.f;
            if (j == q11Var2.b) {
                vaaVar.f = (q11) q11Var2.d;
            }
        }
    }

    @Override // vmc
    public final int c(ec3 ec3Var, int i, boolean z) {
        vaa vaaVar = this.a;
        int c = vaaVar.c(i);
        q11 q11Var = vaaVar.f;
        il ilVar = (il) q11Var.c;
        int read = ec3Var.read(ilVar.a, ((int) (vaaVar.g - q11Var.a)) + ilVar.b, c);
        if (read == -1) {
            if (z) {
                return -1;
            }
            throw new EOFException();
        }
        long j = vaaVar.g + read;
        vaaVar.g = j;
        q11 q11Var2 = vaaVar.f;
        if (j == q11Var2.b) {
            vaaVar.f = (q11) q11Var2.d;
        }
        return read;
    }

    @Override // vmc
    public final /* synthetic */ void e(int i, ye8 ye8Var) {
        xyb.e(this, ye8Var, i);
    }

    @Override // vmc
    public final int f(ec3 ec3Var, int i, boolean z) {
        return c(ec3Var, i, z);
    }

    @Override // vmc
    public final void g(ix4 ix4Var) {
        ix4 q = q(ix4Var);
        boolean z = false;
        this.C = false;
        this.D = ix4Var;
        synchronized (this) {
            this.B = false;
            if (!Objects.equals(q, this.E)) {
                if (!(((SparseArray) this.c.c).size() == 0)) {
                    SparseArray sparseArray = (SparseArray) this.c.c;
                    if (((yaa) sparseArray.valueAt(sparseArray.size() - 1)).a.equals(q)) {
                        SparseArray sparseArray2 = (SparseArray) this.c.c;
                        q = ((yaa) sparseArray2.valueAt(sparseArray2.size() - 1)).a;
                        this.E = q;
                        boolean z2 = this.G;
                        String str = q.t;
                        this.G = z2 & (zt7.h(str) != 1 && zt7.a(str, q.l));
                        this.H = false;
                        z = true;
                    }
                }
                this.E = q;
                boolean z22 = this.G;
                String str2 = q.t;
                this.G = z22 & (zt7.h(str2) != 1 && zt7.a(str2, q.l));
                this.H = false;
                z = true;
            }
        }
        zaa zaaVar = this.f;
        if (zaaVar == null || !z) {
            return;
        }
        zaaVar.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0083, code lost:
    
        if (((yaa) r9.valueAt(r9.size() - 1)).a.equals(r8.E) == false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized void h(long j, int i, long j2, int i2, umc umcVar) {
        int i3 = this.p;
        if (i3 > 0) {
            int w = w(i3 - 1);
            alf.f(this.k[w] + ((long) this.l[w]) <= j2);
        }
        this.z = (536870912 & i) != 0;
        this.w = Math.max(this.w, j);
        M(z(), i, j);
        int w2 = w(this.p);
        this.n[w2] = j;
        this.k[w2] = j2;
        this.l[w2] = i2;
        this.m[w2] = i;
        this.o[w2] = umcVar;
        this.j[w2] = this.F;
        if (!(((SparseArray) this.c.c).size() == 0)) {
            SparseArray sparseArray = (SparseArray) this.c.c;
        }
        ix4 ix4Var = this.E;
        ix4Var.getClass();
        ly3 ly3Var = this.d;
        ky3 h = ly3Var != null ? ly3Var.h(this.e, ix4Var) : ky3.t;
        lr lrVar = this.c;
        int z = z();
        yaa yaaVar = new yaa(ix4Var, h);
        SparseArray sparseArray2 = (SparseArray) lrVar.c;
        if (lrVar.b == -1) {
            alf.q(sparseArray2.size() == 0);
            lrVar.b = 0;
        }
        if (sparseArray2.size() > 0) {
            int keyAt = sparseArray2.keyAt(sparseArray2.size() - 1);
            alf.f(z >= keyAt);
            if (keyAt == z) {
                ((ov9) lrVar.d).accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        sparseArray2.append(z, yaaVar);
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
            umc[] umcVarArr = new umc[i6];
            int i7 = this.r;
            int i8 = i5 - i7;
            System.arraycopy(this.k, i7, jArr2, 0, i8);
            System.arraycopy(this.n, this.r, jArr3, 0, i8);
            System.arraycopy(this.m, this.r, iArr, 0, i8);
            System.arraycopy(this.l, this.r, iArr2, 0, i8);
            System.arraycopy(this.o, this.r, umcVarArr, 0, i8);
            System.arraycopy(this.j, this.r, jArr, 0, i8);
            int i9 = this.r;
            System.arraycopy(this.k, 0, jArr2, i8, i9);
            System.arraycopy(this.n, 0, jArr3, i8, i9);
            System.arraycopy(this.m, 0, iArr, i8, i9);
            System.arraycopy(this.l, 0, iArr2, i8, i9);
            System.arraycopy(this.o, 0, umcVarArr, i8, i9);
            System.arraycopy(this.j, 0, jArr, i8, i9);
            this.k = jArr2;
            this.n = jArr3;
            this.m = iArr;
            this.l = iArr2;
            this.o = umcVarArr;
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
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        while (i6 < sparseArray.size() - 1) {
            int i7 = i6 + 1;
            if (i2 < sparseArray.keyAt(i7)) {
                break;
            }
            ((ov9) lrVar.d).accept(sparseArray.valueAt(i6));
            sparseArray.removeAt(i6);
            int i8 = lrVar.b;
            if (i8 > 0) {
                lrVar.b = i8 - 1;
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
        aba abaVar;
        long j2;
        vaa vaaVar = this.a;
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
                                    abaVar = this;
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
                    abaVar = this;
                    th = th;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        }
        vaaVar.b(j2);
    }

    public final void l() {
        long j;
        vaa vaaVar = this.a;
        synchronized (this) {
            int i = this.p;
            j = i == 0 ? -1L : j(i);
        }
        vaaVar.b(j);
    }

    public final void m(long j) {
        if (this.p == 0) {
            return;
        }
        alf.f(j > t());
        o(this.q + i(j));
    }

    public final long n(int i) {
        int z = z() - i;
        boolean z2 = false;
        alf.f(z >= 0 && z <= this.p - this.s);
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
        lr lrVar = this.c;
        SparseArray sparseArray = (SparseArray) lrVar.c;
        for (int size = sparseArray.size() - 1; size >= 0 && i < sparseArray.keyAt(size); size--) {
            ((ov9) lrVar.d).accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        lrVar.b = sparseArray.size() > 0 ? Math.min(lrVar.b, sparseArray.size() - 1) : -1;
        int i5 = this.p;
        if (i5 == 0) {
            return 0L;
        }
        return this.k[w(i5 - 1)] + this.l[r9];
    }

    public final void o(int i) {
        q11 q11Var;
        vaa vaaVar = this.a;
        long n = n(i);
        int i2 = vaaVar.b;
        alf.f(n <= vaaVar.g);
        vaaVar.g = n;
        if (n != 0) {
            q11 q11Var2 = vaaVar.d;
            if (n != q11Var2.a) {
                while (true) {
                    long j = vaaVar.g;
                    long j2 = q11Var2.b;
                    q11Var = (q11) q11Var2.d;
                    if (j <= j2) {
                        break;
                    } else {
                        q11Var2 = q11Var;
                    }
                }
                q11Var.getClass();
                if (((il) q11Var.c) != null) {
                    b73 b73Var = vaaVar.a;
                    synchronized (b73Var) {
                        ((yh3) b73Var.d).c.z(q11Var);
                        q11 q11Var3 = q11Var;
                        while (q11Var3 != null) {
                            il ilVar = (il) q11Var3.c;
                            ilVar.getClass();
                            b73Var.z(ilVar);
                            q11Var3 = (q11) q11Var3.d;
                            if (q11Var3 == null || ((il) q11Var3.c) == null) {
                                q11Var3 = null;
                            }
                        }
                    }
                    q11Var.c = null;
                    q11Var.d = null;
                }
                q11 q11Var4 = new q11(q11Var2.b, i2);
                q11Var2.d = q11Var4;
                if (vaaVar.g == q11Var2.b) {
                    q11Var2 = q11Var4;
                }
                vaaVar.f = q11Var2;
                if (vaaVar.e == q11Var) {
                    vaaVar.e = q11Var4;
                    return;
                }
                return;
            }
        }
        vaaVar.a(vaaVar.d);
        q11 q11Var5 = new q11(vaaVar.g, i2);
        vaaVar.d = q11Var5;
        vaaVar.e = q11Var5;
        vaaVar.f = q11Var5;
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

    public ix4 q(ix4 ix4Var) {
        if (this.I == 0 || ix4Var.y == Long.MAX_VALUE) {
            return ix4Var;
        }
        hx4 a = ix4Var.a();
        a.x = ix4Var.y + this.I;
        return new ix4(a);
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

    public final synchronized ix4 y() {
        return this.B ? null : this.E;
    }

    public final int z() {
        return this.q + this.p;
    }

    @Override // vmc
    public final void d(long j) {
    }
}
