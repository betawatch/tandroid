// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class c2 extends vy5 implements dy2, yy2 {
    public final qy2 d;

    public c2(qy2 qy2Var, boolean z) {
        super(z);
        y((hy5) qy2Var.get(qi5.c));
        this.d = qy2Var.plus(this);
    }

    @Override // vy5
    public String D() {
        return super.D();
    }

    @Override // vy5
    public final void G(Object obj) {
        if (!(obj instanceof br2)) {
            Q(obj);
        } else {
            br2 br2Var = (br2) obj;
            P(br2Var.a, dx.a.getIntVolatile(br2Var, br2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(bz2 bz2Var, c2 c2Var, hu4 hu4Var) {
        int ordinal = bz2Var.ordinal();
        jec jecVar = jec.a;
        if (ordinal == 0) {
            try {
                ucc.c(sve.a(((ag0) hu4Var).create(c2Var, this)), jecVar);
                return;
            } finally {
                resumeWith(new bj9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                sve.a(((ag0) hu4Var).create(c2Var, this)).resumeWith(jecVar);
                return;
            }
            if (ordinal != 3) {
                throw new cr2();
            }
            try {
                qy2 qy2Var = this.d;
                Object c = wnd.c(qy2Var, null);
                try {
                    ucc.a(2, hu4Var);
                    Object invoke = hu4Var.invoke(c2Var, this);
                    if (invoke != zy2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    wnd.a(qy2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // yy2
    public final qy2 c() {
        return this.d;
    }

    @Override // dy2
    public final qy2 getContext() {
        return this.d;
    }

    @Override // vy5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // dy2
    public final void resumeWith(Object obj) {
        Throwable a = cj9.a(obj);
        if (a != null) {
            obj = new br2(a, false);
        }
        Object C = C(obj);
        if (C == vkd.b) {
            return;
        }
        g(C);
    }

    @Override // vy5
    public final void x(cr2 cr2Var) {
        ake.a(this.d, cr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
