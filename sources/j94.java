// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class j94 extends ui0 {
    public long N;
    public q2a O;
    public vc3 P;
    public boolean Q;
    public et4 R;
    public et4 S;
    public final ui2 T;
    public final vy U;
    public final xb3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public j94(int i, ui2 ui2Var, vy vyVar) {
        super(i);
        this.T = ui2Var;
        this.U = vyVar;
        this.V = new xb3(0, 0);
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
                        vc3 vc3Var = this.P;
                        xb3 xb3Var = this.V;
                        if (vc3Var.f(xb3Var) && R(xb3Var)) {
                            if (!T(xb3Var)) {
                                N(xb3Var);
                                this.P.h(xb3Var);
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
                        xb3 b = this.O.b();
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
        } catch (cb4 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // ui0
    public final int G(et4 et4Var) {
        return y69.b(xn7.h(et4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        et4 et4Var = this.S;
        if (et4Var == null) {
            if (this.P != null && l4i.b(this.R.t) == 1) {
                vc3 vc3Var = this.P;
                vc3Var.g(false);
                et4 et4Var2 = vc3Var.j;
                if (et4Var2 != null) {
                    et4Var = Q(et4Var2);
                    this.S = et4Var;
                }
                return false;
            }
            et4Var = Q(this.R);
            this.S = et4Var;
        }
        q2a d = this.U.d(et4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(et4 et4Var);

    public final boolean R(xb3 xb3Var) {
        ey3 ey3Var = this.c;
        ey3Var.b();
        int A = A(ey3Var, xb3Var, 0);
        if (A == -5) {
            rfe.b("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        xb3Var.c();
        if (xb3Var.isEndOfStream()) {
            return true;
        }
        this.T.L(this.b, xb3Var.e);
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
            ey3 ey3Var = this.c;
            ey3Var.b();
            xb3 xb3Var = this.V;
            int A = A(ey3Var, xb3Var, 2);
            if (A == -4 && xb3Var.isEndOfStream()) {
                et4[] et4VarArr = this.s;
                et4VarArr.getClass();
                ey3Var.c = et4VarArr[0];
            }
            et4 et4Var = (et4) ey3Var.c;
            et4Var.getClass();
            et4 P = P(et4Var);
            this.R = P;
            O(P);
            et4 et4Var2 = this.R;
            if (et4Var2 != null) {
                z = this.U.g(3, et4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (l4i.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(xb3 xb3Var) {
        if (xb3Var.isEndOfStream()) {
            return false;
        }
        long j = xb3Var.e - this.N;
        xb3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        xb3Var.clear();
        return true;
    }

    public boolean U(et4 et4Var) {
        return false;
    }

    @Override // ui0
    public final ju6 h() {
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
        vc3 vc3Var = this.P;
        if (vc3Var != null) {
            vc3Var.i();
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
    public final void y(et4[] et4VarArr, long j, long j2, h77 h77Var) {
        this.N = j;
    }

    public void N(xb3 xb3Var) {
    }

    public void O(et4 et4Var) {
    }

    public et4 P(et4 et4Var) {
        return et4Var;
    }

    public et4 Q(et4 et4Var) {
        return et4Var;
    }
}
