// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class c2 extends j16 implements gz2, b03 {
    public final tz2 d;

    public c2(tz2 tz2Var, boolean z) {
        super(z);
        y((v06) tz2Var.get(dl5.c));
        this.d = tz2Var.plus(this);
    }

    @Override // j16
    public String D() {
        return super.D();
    }

    @Override // j16
    public final void G(Object obj) {
        if (!(obj instanceof yr2)) {
            Q(obj);
        } else {
            yr2 yr2Var = (yr2) obj;
            P(yr2Var.a, cy.a.getIntVolatile(yr2Var, yr2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(e03 e03Var, c2 c2Var, tv4 tv4Var) {
        int ordinal = e03Var.ordinal();
        whc whcVar = whc.a;
        if (ordinal == 0) {
            try {
                hgc.c(ize.a(((yg0) tv4Var).create(c2Var, this)), whcVar);
                return;
            } finally {
                resumeWith(new cm9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                ize.a(((yg0) tv4Var).create(c2Var, this)).resumeWith(whcVar);
                return;
            }
            if (ordinal != 3) {
                throw new zr2();
            }
            try {
                tz2 tz2Var = this.d;
                Object c = jrd.c(tz2Var, null);
                try {
                    hgc.a(2, tv4Var);
                    Object invoke = tv4Var.invoke(c2Var, this);
                    if (invoke != c03.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    jrd.a(tz2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // b03
    public final tz2 c() {
        return this.d;
    }

    @Override // gz2
    public final tz2 getContext() {
        return this.d;
    }

    @Override // j16
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // gz2
    public final void resumeWith(Object obj) {
        Throwable a = dm9.a(obj);
        if (a != null) {
            obj = new yr2(a, false);
        }
        Object C = C(obj);
        if (C == jod.b) {
            return;
        }
        g(C);
    }

    @Override // j16
    public final void x(zr2 zr2Var) {
        nne.a(this.d, zr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
