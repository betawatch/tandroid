// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class c2 extends t26 implements nz2, i03 {
    public final a03 d;

    public c2(a03 a03Var, boolean z) {
        super(z);
        y((f26) a03Var.get(nm5.c));
        this.d = a03Var.plus(this);
    }

    @Override // t26
    public String D() {
        return super.D();
    }

    @Override // t26
    public final void G(Object obj) {
        if (!(obj instanceof hs2)) {
            Q(obj);
        } else {
            hs2 hs2Var = (hs2) obj;
            P(hs2Var.a, cy.a.getIntVolatile(hs2Var, hs2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(l03 l03Var, c2 c2Var, ow4 ow4Var) {
        int ordinal = l03Var.ordinal();
        emc emcVar = emc.a;
        if (ordinal == 0) {
            try {
                k88.b(m4f.a(((yg0) ow4Var).create(c2Var, this)), emcVar);
                return;
            } finally {
                resumeWith(new ap9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                m4f.a(((yg0) ow4Var).create(c2Var, this)).resumeWith(emcVar);
                return;
            }
            if (ordinal != 3) {
                throw new is2();
            }
            try {
                a03 a03Var = this.d;
                Object c = qwd.c(a03Var, null);
                try {
                    nkc.a(2, ow4Var);
                    Object invoke = ow4Var.invoke(c2Var, this);
                    if (invoke != j03.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    qwd.a(a03Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // i03
    public final a03 c() {
        return this.d;
    }

    @Override // nz2
    public final a03 getContext() {
        return this.d;
    }

    @Override // t26
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // nz2
    public final void resumeWith(Object obj) {
        Throwable a = bp9.a(obj);
        if (a != null) {
            obj = new hs2(a, false);
        }
        Object C = C(obj);
        if (C == ltd.b) {
            return;
        }
        g(C);
    }

    @Override // t26
    public final void x(is2 is2Var) {
        pse.a(this.d, is2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
