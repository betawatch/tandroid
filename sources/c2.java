// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class c2 extends ox5 implements fy2, az2 {
    public final sy2 d;

    public c2(sy2 sy2Var, boolean z) {
        super(z);
        y((ax5) sy2Var.get(jh5.c));
        this.d = sy2Var.plus(this);
    }

    @Override // ox5
    public String D() {
        return super.D();
    }

    @Override // ox5
    public final void G(Object obj) {
        if (!(obj instanceof er2)) {
            Q(obj);
        } else {
            er2 er2Var = (er2) obj;
            P(er2Var.a, fy.a.getIntVolatile(er2Var, er2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(dz2 dz2Var, c2 c2Var, kt4 kt4Var) {
        int ordinal = dz2Var.ordinal();
        icc iccVar = icc.a;
        if (ordinal == 0) {
            try {
                tac.c(hte.a(((qg0) kt4Var).create(c2Var, this)), iccVar);
                return;
            } finally {
                resumeWith(new ah9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                hte.a(((qg0) kt4Var).create(c2Var, this)).resumeWith(iccVar);
                return;
            }
            if (ordinal != 3) {
                throw new fr2();
            }
            try {
                sy2 sy2Var = this.d;
                Object c = lld.c(sy2Var, null);
                try {
                    tac.a(2, kt4Var);
                    Object invoke = kt4Var.invoke(c2Var, this);
                    if (invoke != bz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    lld.a(sy2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // az2
    public final sy2 c() {
        return this.d;
    }

    @Override // fy2
    public final sy2 getContext() {
        return this.d;
    }

    @Override // ox5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // fy2
    public final void resumeWith(Object obj) {
        Throwable a = bh9.a(obj);
        if (a != null) {
            obj = new er2(a, false);
        }
        Object C = C(obj);
        if (C == mid.b) {
            return;
        }
        g(C);
    }

    @Override // ox5
    public final void x(fr2 fr2Var) {
        hhe.a(this.d, fr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
