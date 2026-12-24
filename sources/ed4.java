// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class ed4 extends qj0 {
    public long N;
    public uaa O;
    public zf3 P;
    public boolean Q;
    public ix4 R;
    public ix4 S;
    public final pl2 T;
    public final mz U;
    public final bf3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public ed4(int i, pl2 pl2Var, mz mzVar) {
        super(i);
        this.T = pl2Var;
        this.U = mzVar;
        this.V = new bf3(0, 0);
    }

    @Override // qj0
    public final void B(long j, long j2) {
        boolean z;
        boolean L;
        boolean z2;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        L = K() ? L() : false;
                        zf3 zf3Var = this.P;
                        bf3 bf3Var = this.V;
                        if (zf3Var.f(bf3Var) && R(bf3Var)) {
                            if (!T(bf3Var)) {
                                N(bf3Var);
                                this.P.h(bf3Var);
                            }
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    } while (L | z2);
                    return;
                }
                if (K()) {
                    do {
                        bf3 b = this.O.b();
                        if (b != null) {
                            if (!this.Y) {
                                if (R(b)) {
                                    if (T(b)) {
                                        z = true;
                                    } else {
                                        this.Y = true;
                                    }
                                }
                            }
                            boolean isEndOfStream = b.isEndOfStream();
                            if (this.O.g()) {
                                this.Y = false;
                                this.Q = isEndOfStream;
                                z = !isEndOfStream;
                            }
                        }
                        z = false;
                    } while (z);
                }
            }
        } catch (xe4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // qj0
    public final int G(ix4 ix4Var) {
        return dg9.b(zt7.h(ix4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        ix4 ix4Var = this.S;
        if (ix4Var == null) {
            if (this.P != null && kqf.b(this.R.t) == 1) {
                zf3 zf3Var = this.P;
                zf3Var.g(false);
                ix4 ix4Var2 = zf3Var.j;
                if (ix4Var2 != null) {
                    ix4Var = Q(ix4Var2);
                    this.S = ix4Var;
                }
                return false;
            }
            ix4Var = Q(this.R);
            this.S = ix4Var;
        }
        uaa d = this.U.d(ix4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(ix4 ix4Var);

    public final boolean R(bf3 bf3Var) {
        aj4 aj4Var = this.c;
        aj4Var.k();
        int A = A(aj4Var, bf3Var, 0);
        if (A == -5) {
            w5c.h("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        bf3Var.c();
        if (bf3Var.isEndOfStream()) {
            return true;
        }
        this.T.L(this.b, bf3Var.e);
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x002b, code lost:
    
        if (r5 == (-5)) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0009, code lost:
    
        if (r0 == false) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean S() {
        boolean z;
        if (this.R == null) {
            aj4 aj4Var = this.c;
            aj4Var.k();
            bf3 bf3Var = this.V;
            int A = A(aj4Var, bf3Var, 2);
            if (A == -4 && bf3Var.isEndOfStream()) {
                ix4[] ix4VarArr = this.s;
                ix4VarArr.getClass();
                aj4Var.c = ix4VarArr[0];
            }
            ix4 ix4Var = (ix4) aj4Var.c;
            ix4Var.getClass();
            ix4 P = P(ix4Var);
            this.R = P;
            O(P);
            ix4 ix4Var2 = this.R;
            if (ix4Var2 != null) {
                z = this.U.g(3, ix4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (kqf.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(bf3 bf3Var) {
        if (bf3Var.isEndOfStream()) {
            return false;
        }
        long j = bf3Var.e - this.N;
        bf3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        bf3Var.clear();
        return true;
    }

    public boolean U(ix4 ix4Var) {
        return false;
    }

    @Override // qj0
    public final i07 h() {
        return this.T;
    }

    @Override // qj0
    public final boolean l() {
        return this.Q;
    }

    @Override // qj0
    public final boolean m() {
        return true;
    }

    @Override // qj0
    public final void q(boolean z, boolean z2) {
        this.T.L(this.b, 0L);
    }

    @Override // qj0
    public final void v() {
        zf3 zf3Var = this.P;
        if (zf3Var != null) {
            zf3Var.i();
        }
    }

    @Override // qj0
    public final void w() {
        this.W = true;
    }

    @Override // qj0
    public final void x() {
        this.W = false;
    }

    @Override // qj0
    public final void y(ix4[] ix4VarArr, long j, long j2, fd7 fd7Var) {
        this.N = j;
    }

    public void N(bf3 bf3Var) {
    }

    public void O(ix4 ix4Var) {
    }

    public ix4 P(ix4 ix4Var) {
        return ix4Var;
    }

    public ix4 Q(ix4 ix4Var) {
        return ix4Var;
    }
}
