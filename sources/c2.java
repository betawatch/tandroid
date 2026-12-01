// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class c2 extends uy5 implements dy2, yy2 {
    public final qy2 d;

    public c2(qy2 qy2Var, boolean z) {
        super(z);
        y((gy5) qy2Var.get(pi5.c));
        this.d = qy2Var.plus(this);
    }

    @Override // uy5
    public String D() {
        return super.D();
    }

    @Override // uy5
    public final void G(Object obj) {
        if (!(obj instanceof br2)) {
            Q(obj);
        } else {
            br2 br2Var = (br2) obj;
            P(br2Var.a, dx.a.getIntVolatile(br2Var, br2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(bz2 bz2Var, c2 c2Var, gu4 gu4Var) {
        int ordinal = bz2Var.ordinal();
        lec lecVar = lec.a;
        if (ordinal == 0) {
            try {
                wcc.c(tve.a(((ag0) gu4Var).create(c2Var, this)), lecVar);
                return;
            } finally {
                resumeWith(new bj9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                tve.a(((ag0) gu4Var).create(c2Var, this)).resumeWith(lecVar);
                return;
            }
            if (ordinal != 3) {
                throw new cr2();
            }
            try {
                qy2 qy2Var = this.d;
                Object c = xnd.c(qy2Var, null);
                try {
                    wcc.a(2, gu4Var);
                    Object invoke = gu4Var.invoke(c2Var, this);
                    if (invoke != zy2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    xnd.a(qy2Var, c);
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

    @Override // uy5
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
        if (C == wkd.b) {
            return;
        }
        g(C);
    }

    @Override // uy5
    public final void x(cr2 cr2Var) {
        bke.a(this.d, cr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
