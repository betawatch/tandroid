// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class cd4 extends qj0 {
    public long N;
    public u9a O;
    public xf3 P;
    public boolean Q;
    public gx4 R;
    public gx4 S;
    public final nl2 T;
    public final mz U;
    public final ze3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public cd4(int i, nl2 nl2Var, mz mzVar) {
        super(i);
        this.T = nl2Var;
        this.U = mzVar;
        this.V = new ze3(0, 0);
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
                        xf3 xf3Var = this.P;
                        ze3 ze3Var = this.V;
                        if (xf3Var.f(ze3Var) && R(ze3Var)) {
                            if (!T(ze3Var)) {
                                N(ze3Var);
                                this.P.h(ze3Var);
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
                        ze3 b = this.O.b();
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
        } catch (ve4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // qj0
    public final int G(gx4 gx4Var) {
        return hd9.b(lt7.h(gx4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        gx4 gx4Var = this.S;
        if (gx4Var == null) {
            if (this.P != null && cpf.b(this.R.t) == 1) {
                xf3 xf3Var = this.P;
                xf3Var.g(false);
                gx4 gx4Var2 = xf3Var.j;
                if (gx4Var2 != null) {
                    gx4Var = Q(gx4Var2);
                    this.S = gx4Var;
                }
                return false;
            }
            gx4Var = Q(this.R);
            this.S = gx4Var;
        }
        u9a d = this.U.d(gx4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(gx4 gx4Var);

    public final boolean R(ze3 ze3Var) {
        yi4 yi4Var = this.c;
        yi4Var.k();
        int A = A(yi4Var, ze3Var, 0);
        if (A == -5) {
            qac.g("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        ze3Var.c();
        if (ze3Var.isEndOfStream()) {
            return true;
        }
        this.T.L(this.b, ze3Var.e);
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
            yi4 yi4Var = this.c;
            yi4Var.k();
            ze3 ze3Var = this.V;
            int A = A(yi4Var, ze3Var, 2);
            if (A == -4 && ze3Var.isEndOfStream()) {
                gx4[] gx4VarArr = this.s;
                gx4VarArr.getClass();
                yi4Var.c = gx4VarArr[0];
            }
            gx4 gx4Var = (gx4) yi4Var.c;
            gx4Var.getClass();
            gx4 P = P(gx4Var);
            this.R = P;
            O(P);
            gx4 gx4Var2 = this.R;
            if (gx4Var2 != null) {
                z = this.U.g(3, gx4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (cpf.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(ze3 ze3Var) {
        if (ze3Var.isEndOfStream()) {
            return false;
        }
        long j = ze3Var.e - this.N;
        ze3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        ze3Var.clear();
        return true;
    }

    public boolean U(gx4 gx4Var) {
        return false;
    }

    @Override // qj0
    public final tz6 h() {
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
        xf3 xf3Var = this.P;
        if (xf3Var != null) {
            xf3Var.i();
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
    public final void y(gx4[] gx4VarArr, long j, long j2, qc7 qc7Var) {
        this.N = j;
    }

    public void N(ze3 ze3Var) {
    }

    public void O(gx4 gx4Var) {
    }

    public gx4 P(gx4 gx4Var) {
        return gx4Var;
    }

    public gx4 Q(gx4 gx4Var) {
        return gx4Var;
    }
}
