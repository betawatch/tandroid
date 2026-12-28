// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class i94 extends ui0 {
    public long N;
    public x0a O;
    public uc3 P;
    public boolean Q;
    public dt4 R;
    public dt4 S;
    public final ti2 T;
    public final vy U;
    public final wb3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public i94(int i, ti2 ti2Var, vy vyVar) {
        super(i);
        this.T = ti2Var;
        this.U = vyVar;
        this.V = new wb3(0, 0);
    }

    @Override // ui0
    public final void B(long j, long j2) {
        boolean z;
        boolean L;
        boolean z2;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        L = K() ? L() : false;
                        uc3 uc3Var = this.P;
                        wb3 wb3Var = this.V;
                        if (uc3Var.f(wb3Var) && R(wb3Var)) {
                            if (!T(wb3Var)) {
                                N(wb3Var);
                                this.P.h(wb3Var);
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
                        wb3 b = this.O.b();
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
        } catch (bb4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // ui0
    public final int G(dt4 dt4Var) {
        return g59.b(sm7.h(dt4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        dt4 dt4Var = this.S;
        if (dt4Var == null) {
            if (this.P != null && t0i.b(this.R.t) == 1) {
                uc3 uc3Var = this.P;
                uc3Var.g(false);
                dt4 dt4Var2 = uc3Var.j;
                if (dt4Var2 != null) {
                    dt4Var = Q(dt4Var2);
                    this.S = dt4Var;
                }
                return false;
            }
            dt4Var = Q(this.R);
            this.S = dt4Var;
        }
        x0a d = this.U.d(dt4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(dt4 dt4Var);

    public final boolean R(wb3 wb3Var) {
        dy3 dy3Var = this.c;
        dy3Var.b();
        int A = A(dy3Var, wb3Var, 0);
        if (A == -5) {
            vce.b("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        wb3Var.c();
        if (wb3Var.isEndOfStream()) {
            return true;
        }
        this.T.L(this.b, wb3Var.e);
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
            dy3 dy3Var = this.c;
            dy3Var.b();
            wb3 wb3Var = this.V;
            int A = A(dy3Var, wb3Var, 2);
            if (A == -4 && wb3Var.isEndOfStream()) {
                dt4[] dt4VarArr = this.s;
                dt4VarArr.getClass();
                dy3Var.c = dt4VarArr[0];
            }
            dt4 dt4Var = (dt4) dy3Var.c;
            dt4Var.getClass();
            dt4 P = P(dt4Var);
            this.R = P;
            O(P);
            dt4 dt4Var2 = this.R;
            if (dt4Var2 != null) {
                z = this.U.g(3, dt4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (t0i.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(wb3 wb3Var) {
        if (wb3Var.isEndOfStream()) {
            return false;
        }
        long j = wb3Var.e - this.N;
        wb3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        wb3Var.clear();
        return true;
    }

    public boolean U(dt4 dt4Var) {
        return false;
    }

    @Override // ui0
    public final ct6 h() {
        return this.T;
    }

    @Override // ui0
    public final boolean l() {
        return this.Q;
    }

    @Override // ui0
    public final boolean m() {
        return true;
    }

    @Override // ui0
    public final void q(boolean z, boolean z2) {
        this.T.L(this.b, 0L);
    }

    @Override // ui0
    public final void v() {
        uc3 uc3Var = this.P;
        if (uc3Var != null) {
            uc3Var.i();
        }
    }

    @Override // ui0
    public final void w() {
        this.W = true;
    }

    @Override // ui0
    public final void x() {
        this.W = false;
    }

    @Override // ui0
    public final void y(dt4[] dt4VarArr, long j, long j2, a67 a67Var) {
        this.N = j;
    }

    public void N(wb3 wb3Var) {
    }

    public void O(dt4 dt4Var) {
    }

    public dt4 P(dt4 dt4Var) {
        return dt4Var;
    }

    public dt4 Q(dt4 dt4Var) {
        return dt4Var;
    }
}
