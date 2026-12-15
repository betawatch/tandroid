// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class c2 extends g26 implements qz2, l03 {
    public final d03 d;

    public c2(d03 d03Var, boolean z) {
        super(z);
        y((s16) d03Var.get(am5.c));
        this.d = d03Var.plus(this);
    }

    @Override // g26
    public String D() {
        return super.D();
    }

    @Override // g26
    public final void G(Object obj) {
        if (!(obj instanceof js2)) {
            Q(obj);
        } else {
            js2 js2Var = (js2) obj;
            P(js2Var.a, cy.a.getIntVolatile(js2Var, js2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(o03 o03Var, c2 c2Var, hw4 hw4Var) {
        int ordinal = o03Var.ordinal();
        ojc ojcVar = ojc.a;
        if (ordinal == 0) {
            try {
                xhc.c(f1f.a(((yg0) hw4Var).create(c2Var, this)), ojcVar);
                return;
            } finally {
                resumeWith(new bn9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                f1f.a(((yg0) hw4Var).create(c2Var, this)).resumeWith(ojcVar);
                return;
            }
            if (ordinal != 3) {
                throw new ks2();
            }
            try {
                d03 d03Var = this.d;
                Object c = gtd.c(d03Var, null);
                try {
                    xhc.a(2, hw4Var);
                    Object invoke = hw4Var.invoke(c2Var, this);
                    if (invoke != m03.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    gtd.a(d03Var, c);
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

    @Override // g26
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // qz2
    public final void resumeWith(Object obj) {
        Throwable a = dn9.a(obj);
        if (a != null) {
            obj = new js2(a, false);
        }
        Object C = C(obj);
        if (C == gqd.b) {
            return;
        }
        g(C);
    }

    @Override // g26
    public final void x(ks2 ks2Var) {
        spe.a(this.d, ks2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
