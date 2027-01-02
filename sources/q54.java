// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class q54 extends ni0 {
    public long N;
    public ks9 O;
    public ba3 P;
    public boolean Q;
    public wo4 R;
    public wo4 S;
    public final mg2 T;
    public final qy U;
    public final d93 V;
    public boolean W;
    public boolean X;
    public boolean Y;

    public q54(int i, mg2 mg2Var, qy qyVar) {
        super(i);
        this.T = mg2Var;
        this.U = qyVar;
        this.V = new d93(0, 0);
    }

    @Override // ni0
    public final void B(long j, long j2) {
        boolean z;
        boolean L;
        boolean z2;
        try {
            if (this.W && !this.Q && S()) {
                if (this.P != null) {
                    do {
                        L = K() ? L() : false;
                        ba3 ba3Var = this.P;
                        d93 d93Var = this.V;
                        if (ba3Var.f(d93Var) && R(d93Var)) {
                            if (!T(d93Var)) {
                                N(d93Var);
                                this.P.h(d93Var);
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
                        d93 b = this.O.b();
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
        } catch (j74 e) {
            this.W = false;
            this.U.a(e);
        }
    }

    @Override // ni0
    public final int G(wo4 wo4Var) {
        return s98.b(ch7.h(wo4Var.t) == this.b ? 4 : 0, 0, 0, 0);
    }

    public final boolean K() {
        if (this.O != null) {
            return true;
        }
        wo4 wo4Var = this.S;
        if (wo4Var == null) {
            if (this.P != null && nei.b(this.R.t) == 1) {
                ba3 ba3Var = this.P;
                ba3Var.g(false);
                wo4 wo4Var2 = ba3Var.j;
                if (wo4Var2 != null) {
                    wo4Var = Q(wo4Var2);
                    this.S = wo4Var;
                }
                return false;
            }
            wo4Var = Q(this.R);
            this.S = wo4Var;
        }
        ks9 d = this.U.d(wo4Var);
        if (d != null) {
            this.O = d;
            return true;
        }
        return false;
    }

    public abstract boolean L();

    public abstract void M(wo4 wo4Var);

    public final boolean R(d93 d93Var) {
        nf3 nf3Var = this.c;
        nf3Var.t();
        int A = A(nf3Var, d93Var, 0);
        if (A == -5) {
            fce.b("Format changes are not supported.");
            return false;
        }
        if (A != -4) {
            return false;
        }
        d93Var.d();
        if (d93Var.isEndOfStream()) {
            return true;
        }
        this.T.K(this.b, d93Var.e);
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
            nf3 nf3Var = this.c;
            nf3Var.t();
            d93 d93Var = this.V;
            int A = A(nf3Var, d93Var, 2);
            if (A == -4 && d93Var.isEndOfStream()) {
                wo4[] wo4VarArr = this.s;
                wo4VarArr.getClass();
                nf3Var.c = wo4VarArr[0];
            }
            wo4 wo4Var = (wo4) nf3Var.c;
            wo4Var.getClass();
            wo4 P = P(wo4Var);
            this.R = P;
            O(P);
            wo4 wo4Var2 = this.R;
            if (wo4Var2 != null) {
                z = this.U.g(3, wo4Var2) && !U(this.R);
                this.X = z;
            }
            return false;
        }
        z = this.X;
        if (z) {
            if (nei.b(this.R.t) != 2 || K()) {
                M(this.R);
                this.X = false;
            }
            return false;
        }
        return true;
    }

    public boolean T(d93 d93Var) {
        if (d93Var.isEndOfStream()) {
            return false;
        }
        long j = d93Var.e - this.N;
        d93Var.e = j;
        if (this.P == null || j >= 0) {
            return false;
        }
        d93Var.clear();
        return true;
    }

    public boolean U(wo4 wo4Var) {
        return false;
    }

    @Override // ni0
    public final go6 i() {
        return this.T;
    }

    @Override // ni0
    public final boolean l() {
        return this.Q;
    }

    @Override // ni0
    public final boolean m() {
        return true;
    }

    @Override // ni0
    public final void p(boolean z, boolean z2) {
        this.T.K(this.b, 0L);
    }

    @Override // ni0
    public final void v() {
        ba3 ba3Var = this.P;
        if (ba3Var != null) {
            ba3Var.i();
        }
    }

    @Override // ni0
    public final void w() {
        this.W = true;
    }

    @Override // ni0
    public final void x() {
        this.W = false;
    }

    @Override // ni0
    public final void y(wo4[] wo4VarArr, long j, long j2, c17 c17Var) {
        this.N = j;
    }

    public void N(d93 d93Var) {
    }

    public void O(wo4 wo4Var) {
    }

    public wo4 P(wo4 wo4Var) {
        return wo4Var;
    }

    public wo4 Q(wo4 wo4Var) {
        return wo4Var;
    }
}
