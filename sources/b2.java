// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class b2 extends jx5 implements iw2, cx2 {
    public final uw2 d;

    public b2(uw2 uw2Var, boolean z) {
        super(z);
        y((vw5) uw2Var.get(qh7.c));
        this.d = uw2Var.plus(this);
    }

    @Override // jx5
    public String D() {
        return super.D();
    }

    @Override // jx5
    public final void G(Object obj) {
        if (!(obj instanceof jp2)) {
            Q(obj);
        } else {
            jp2 jp2Var = (jp2) obj;
            P(jp2Var.a, iy.a.getIntVolatile(jp2Var, jp2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(fx2 fx2Var, b2 b2Var, bt4 bt4Var) {
        int ordinal = fx2Var.ordinal();
        egf egfVar = egf.a;
        if (ordinal == 0) {
            try {
                p18.b(f1i.a(((hh0) bt4Var).create(b2Var, this)), egfVar);
                return;
            } finally {
                resumeWith(new te9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                f1i.a(((hh0) bt4Var).create(b2Var, this)).resumeWith(egfVar);
                return;
            }
            if (ordinal != 3) {
                throw new kp2();
            }
            try {
                uw2 uw2Var = this.d;
                Object c = arg.c(uw2Var, null);
                try {
                    oef.a(2, bt4Var);
                    Object invoke = bt4Var.invoke(b2Var, this);
                    if (invoke != dx2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    arg.a(uw2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // cx2
    public final uw2 c() {
        return this.d;
    }

    @Override // iw2
    public final uw2 getContext() {
        return this.d;
    }

    @Override // jx5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // iw2
    public final void resumeWith(Object obj) {
        Throwable a = ue9.a(obj);
        if (a != null) {
            obj = new jp2(a, false);
        }
        Object C = C(obj);
        if (C == yng.b) {
            return;
        }
        g(C);
    }

    @Override // jx5
    public final void x(kp2 kp2Var) {
        tqh.a(this.d, kp2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
