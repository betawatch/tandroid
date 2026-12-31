// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class b2 extends lz5 implements hx2, cy2 {
    public final ux2 d;

    public b2(ux2 ux2Var, boolean z) {
        super(z);
        y((xy5) ux2Var.get(fk7.c));
        this.d = ux2Var.plus(this);
    }

    @Override // lz5
    public String D() {
        return super.D();
    }

    @Override // lz5
    public final void G(Object obj) {
        if (!(obj instanceof fq2)) {
            Q(obj);
        } else {
            fq2 fq2Var = (fq2) obj;
            P(fq2Var.a, jy.a.getIntVolatile(fq2Var, fq2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(fy2 fy2Var, b2 b2Var, vu4 vu4Var) {
        int ordinal = fy2Var.ordinal();
        fgf fgfVar = fgf.a;
        if (ordinal == 0) {
            try {
                pef.c(c1i.a(((ih0) vu4Var).create(b2Var, this)), fgfVar);
                return;
            } finally {
                resumeWith(new oi9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                c1i.a(((ih0) vu4Var).create(b2Var, this)).resumeWith(fgfVar);
                return;
            }
            if (ordinal != 3) {
                throw new gq2();
            }
            try {
                ux2 ux2Var = this.d;
                Object c = hrg.c(ux2Var, null);
                try {
                    pef.a(2, vu4Var);
                    Object invoke = vu4Var.invoke(b2Var, this);
                    if (invoke != dy2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    hrg.a(ux2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // cy2
    public final ux2 c() {
        return this.d;
    }

    @Override // hx2
    public final ux2 getContext() {
        return this.d;
    }

    @Override // lz5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // hx2
    public final void resumeWith(Object obj) {
        Throwable a = pi9.a(obj);
        if (a != null) {
            obj = new fq2(a, false);
        }
        Object C = C(obj);
        if (C == hog.b) {
            return;
        }
        g(C);
    }

    @Override // lz5
    public final void x(gq2 gq2Var) {
        wqh.a(this.d, gq2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
