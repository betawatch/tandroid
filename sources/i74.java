// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class i74 extends oi0 {
    public long N;
    public sw9 O;
    public gb3 P;
    public boolean Q;
    public qq4 R;
    public qq4 S;
    public final hh2 T;
    public final ry U;
    public final ia3 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public i74(int i, hh2 hh2Var, ry ryVar) {
        super(i);
        this.T = hh2Var;
        this.U = ryVar;
        this.V = new ia3(0, 0);
    }

    @Override // oi0
    public final void B(long j, long j2) {
        boolean z;
        boolean L;
        boolean z2;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        L = K() ? L() : false;
                        gb3 gb3Var = this.P;
                        ia3 ia3Var = this.V;
                        if (gb3Var.f(ia3Var) && R(ia3Var)) {
                            if (!T(ia3Var)) {
                                N(ia3Var);
                                this.P.h(ia3Var);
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
                        ia3 b = this.O.b();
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
        } catch (b94 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // oi0
    public final int G(qq4 qq4Var) {
        return dd8.b(rj7.h(qq4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        qq4 qq4Var = this.S;
        if (qq4Var == null) {
            if (this.P != null && qdi.b(this.R.t) == 1) {
                gb3 gb3Var = this.P;
                gb3Var.g(false);
                qq4 qq4Var2 = gb3Var.j;
                if (qq4Var2 != null) {
                    qq4Var = Q(qq4Var2);
                    this.S = qq4Var;
                }
                return false;
            }
            qq4Var = Q(this.R);
            this.S = qq4Var;
        }
        sw9 d = this.U.d(qq4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(qq4 qq4Var);

    public final boolean R(ia3 ia3Var) {
        oj3 oj3Var = this.c;
        oj3Var.j();
        int A = A(oj3Var, ia3Var, 0);
        if (A == -5) {
            une.b("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        ia3Var.c();
        if (ia3Var.isEndOfStream()) {
            return true;
        }
        this.T.M(this.b, ia3Var.e);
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
            oj3 oj3Var = this.c;
            oj3Var.j();
            ia3 ia3Var = this.V;
            int A = A(oj3Var, ia3Var, 2);
            if (A == -4 && ia3Var.isEndOfStream()) {
                qq4[] qq4VarArr = this.s;
                qq4VarArr.getClass();
                oj3Var.c = qq4VarArr[0];
            }
            qq4 qq4Var = (qq4) oj3Var.c;
            qq4Var.getClass();
            qq4 P = P(qq4Var);
            this.R = P;
            O(P);
            qq4 qq4Var2 = this.R;
            if (qq4Var2 != null) {
                z = this.U.g(3, qq4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (qdi.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(ia3 ia3Var) {
        if (ia3Var.isEndOfStream()) {
            return false;
        }
        long j = ia3Var.e - this.N;
        ia3Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        ia3Var.clear();
        return true;
    }

    public boolean U(qq4 qq4Var) {
        return false;
    }

    @Override // oi0
    public final mq6 h() {
        return this.T;
    }

    @Override // oi0
    public final boolean l() {
        return this.Q;
    }

    @Override // oi0
    public final boolean m() {
        return true;
    }

    @Override // oi0
    public final void p(boolean z, boolean z2) {
        this.T.M(this.b, 0L);
    }

    @Override // oi0
    public final void v() {
        gb3 gb3Var = this.P;
        if (gb3Var != null) {
            gb3Var.i();
        }
    }

    @Override // oi0
    public final void w() {
        this.W = true;
    }

    @Override // oi0
    public final void x() {
        this.W = false;
    }

    @Override // oi0
    public final void y(qq4[] qq4VarArr, long j, long j2, k37 k37Var) {
        this.N = j;
    }

    public void N(ia3 ia3Var) {
    }

    public void O(qq4 qq4Var) {
    }

    public qq4 P(qq4 qq4Var) {
        return qq4Var;
    }

    public qq4 Q(qq4 qq4Var) {
        return qq4Var;
    }
}
