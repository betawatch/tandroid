// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class b2 extends v86 implements x13, s23 {
    public final k23 d;

    public b2(k23 k23Var, boolean z) {
        super(z);
        y((h86) k23Var.get(nu7.b));
        this.d = k23Var.plus(this);
    }

    @Override // v86
    public String D() {
        return super.D();
    }

    @Override // v86
    public final void G(Object obj) {
        if (!(obj instanceof ru2)) {
            Q(obj);
        } else {
            ru2 ru2Var = (ru2) obj;
            P(ru2Var.a, ez.a.getIntVolatile(ru2Var, ru2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(v23 v23Var, b2 b2Var, q15 q15Var) {
        int ordinal = v23Var.ordinal();
        nuc nucVar = nuc.a;
        if (ordinal == 0) {
            try {
                we8.b(jef.a(((ki0) q15Var).create(b2Var, this)), nucVar);
                return;
            } finally {
                resumeWith(new tv9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                jef.a(((ki0) q15Var).create(b2Var, this)).resumeWith(nucVar);
                return;
            }
            if (ordinal != 3) {
                throw new su2();
            }
            try {
                k23 k23Var = this.d;
                Object c = g6e.c(k23Var, null);
                try {
                    wsc.a(2, q15Var);
                    Object invoke = q15Var.invoke(b2Var, this);
                    if (invoke != t23.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    g6e.a(k23Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // s23
    public final k23 c() {
        return this.d;
    }

    @Override // x13
    public final k23 getContext() {
        return this.d;
    }

    @Override // v86
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // x13
    public final void resumeWith(Object obj) {
        Throwable a = uv9.a(obj);
        if (a != null) {
            obj = new ru2(a, false);
        }
        Object C = C(obj);
        if (C == e3e.b) {
            return;
        }
        g(C);
    }

    @Override // v86
    public final void x(su2 su2Var) {
        q3f.a(this.d, su2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
