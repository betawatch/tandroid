// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class b2 extends n86 implements p13, k23 {
    public final c23 d;

    public b2(c23 c23Var, boolean z) {
        super(z);
        y((z76) c23Var.get(ju7.b));
        this.d = c23Var.plus(this);
    }

    @Override // n86
    public String D() {
        return super.D();
    }

    @Override // n86
    public final void G(Object obj) {
        if (!(obj instanceof ju2)) {
            Q(obj);
        } else {
            ju2 ju2Var = (ju2) obj;
            P(ju2Var.a, cz.a.getIntVolatile(ju2Var, ju2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(n23 n23Var, b2 b2Var, k15 k15Var) {
        int ordinal = n23Var.ordinal();
        rde rdeVar = rde.a;
        if (ordinal == 0) {
            try {
                ace.c(uxg.a(((hi0) k15Var).create(b2Var, this)), rdeVar);
                return;
            } finally {
                resumeWith(new ov9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                uxg.a(((hi0) k15Var).create(b2Var, this)).resumeWith(rdeVar);
                return;
            }
            if (ordinal != 3) {
                throw new ku2();
            }
            try {
                c23 c23Var = this.d;
                Object c = opf.c(c23Var, null);
                try {
                    ace.a(2, k15Var);
                    Object invoke = k15Var.invoke(b2Var, this);
                    if (invoke != l23.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    opf.a(c23Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // k23
    public final c23 c() {
        return this.d;
    }

    @Override // p13
    public final c23 getContext() {
        return this.d;
    }

    @Override // n86
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // p13
    public final void resumeWith(Object obj) {
        Throwable a = pv9.a(obj);
        if (a != null) {
            obj = new ju2(a, false);
        }
        Object C = C(obj);
        if (C == mmf.b) {
            return;
        }
        g(C);
    }

    @Override // n86
    public final void x(ku2 ku2Var) {
        bng.a(this.d, ku2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
