// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class c2 extends d26 implements qz2, l03 {
    public final d03 d;

    public c2(d03 d03Var, boolean z) {
        super(z);
        y((p16) d03Var.get(xl5.c));
        this.d = d03Var.plus(this);
    }

    @Override // d26
    public String D() {
        return super.D();
    }

    @Override // d26
    public final void G(Object obj) {
        if (!(obj instanceof js2)) {
            Q(obj);
        } else {
            js2 js2Var = (js2) obj;
            P(js2Var.a, cy.a.getIntVolatile(js2Var, js2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(o03 o03Var, c2 c2Var, ew4 ew4Var) {
        int ordinal = o03Var.ordinal();
        fjc fjcVar = fjc.a;
        if (ordinal == 0) {
            try {
                ohc.c(t0f.a(((yg0) ew4Var).create(c2Var, this)), fjcVar);
                return;
            } finally {
                resumeWith(new xm9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                t0f.a(((yg0) ew4Var).create(c2Var, this)).resumeWith(fjcVar);
                return;
            }
            if (ordinal != 3) {
                throw new ks2();
            }
            try {
                d03 d03Var = this.d;
                Object c = usd.c(d03Var, null);
                try {
                    ohc.a(2, ew4Var);
                    Object invoke = ew4Var.invoke(c2Var, this);
                    if (invoke != m03.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    usd.a(d03Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // l03
    public final d03 c() {
        return this.d;
    }

    @Override // qz2
    public final d03 getContext() {
        return this.d;
    }

    @Override // d26
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = zm9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        Object C = C(obj);
        if (C == upd.b) {
            return;
        }
        g(C);
    }

    @Override // d26
    public final void x(ks2 ks2Var) {
        gpe.a(this.d, ks2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
