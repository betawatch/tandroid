// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class c2 extends f26 implements qz2, l03 {
    public final d03 d;

    public c2(d03 d03Var, boolean z) {
        super(z);
        y((r16) d03Var.get(zl5.c));
        this.d = d03Var.plus(this);
    }

    @Override // f26
    public String D() {
        return super.D();
    }

    @Override // f26
    public final void G(Object obj) {
        if (!(obj instanceof js2)) {
            Q(obj);
        } else {
            js2 js2Var = (js2) obj;
            P(js2Var.a, cy.a.getIntVolatile(js2Var, js2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(o03 o03Var, c2 c2Var, gw4 gw4Var) {
        int ordinal = o03Var.ordinal();
        mjc mjcVar = mjc.a;
        if (ordinal == 0) {
            try {
                vhc.c(d1f.a(((yg0) gw4Var).create(c2Var, this)), mjcVar);
                return;
            } finally {
                resumeWith(new an9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                d1f.a(((yg0) gw4Var).create(c2Var, this)).resumeWith(mjcVar);
                return;
            }
            if (ordinal != 3) {
                throw new ks2();
            }
            try {
                d03 d03Var = this.d;
                Object c = etd.c(d03Var, null);
                try {
                    vhc.a(2, gw4Var);
                    Object invoke = gw4Var.invoke(c2Var, this);
                    if (invoke != m03.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    etd.a(d03Var, c);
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

    @Override // f26
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = cn9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        Object C = C(obj);
        if (C == eqd.b) {
            return;
        }
        g(C);
    }

    @Override // f26
    public final void x(ks2 ks2Var) {
        qpe.a(this.d, ks2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
