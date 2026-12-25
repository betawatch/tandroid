// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class b2 extends s86 implements v13, q23 {
    public final i23 d;

    public b2(i23 i23Var, boolean z) {
        super(z);
        y((e86) i23Var.get(zt7.b));
        this.d = i23Var.plus(this);
    }

    @Override // s86
    public String D() {
        return super.D();
    }

    @Override // s86
    public final void G(Object obj) {
        if (!(obj instanceof pu2)) {
            Q(obj);
        } else {
            pu2 pu2Var = (pu2) obj;
            P(pu2Var.a, ez.a.getIntVolatile(pu2Var, pu2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(t23 t23Var, b2 b2Var, o15 o15Var) {
        int ordinal = t23Var.ordinal();
        etc etcVar = etc.a;
        if (ordinal == 0) {
            try {
                nrc.c(fdf.a(((ki0) o15Var).create(b2Var, this)), etcVar);
                return;
            } finally {
                resumeWith(new tu9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                fdf.a(((ki0) o15Var).create(b2Var, this)).resumeWith(etcVar);
                return;
            }
            if (ordinal != 3) {
                throw new qu2();
            }
            try {
                i23 i23Var = this.d;
                Object c = y4e.c(i23Var, null);
                try {
                    nrc.a(2, o15Var);
                    Object invoke = o15Var.invoke(b2Var, this);
                    if (invoke != r23.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    y4e.a(i23Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // q23
    public final i23 c() {
        return this.d;
    }

    @Override // v13
    public final i23 getContext() {
        return this.d;
    }

    @Override // s86
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // v13
    public final void resumeWith(Object obj) {
        Throwable a = uu9.a(obj);
        if (a != null) {
            obj = new pu2(a, false);
        }
        Object C = C(obj);
        if (C == w1e.b) {
            return;
        }
        g(C);
    }

    @Override // s86
    public final void x(qu2 qu2Var) {
        m2f.a(this.d, qu2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
