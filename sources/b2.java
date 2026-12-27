// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class b2 extends l86 implements o13, j23 {
    public final b23 d;

    public b2(b23 b23Var, boolean z) {
        super(z);
        y((x76) b23Var.get(vt7.b));
        this.d = b23Var.plus(this);
    }

    @Override // l86
    public String D() {
        return super.D();
    }

    @Override // l86
    public final void G(Object obj) {
        if (!(obj instanceof iu2)) {
            Q(obj);
        } else {
            iu2 iu2Var = (iu2) obj;
            P(iu2Var.a, cz.a.getIntVolatile(iu2Var, iu2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(m23 m23Var, b2 b2Var, j15 j15Var) {
        int ordinal = m23Var.ordinal();
        fce fceVar = fce.a;
        if (ordinal == 0) {
            try {
                m9f.a(hwg.a(((hi0) j15Var).create(b2Var, this)), fceVar);
                return;
            } finally {
                resumeWith(new pu9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                hwg.a(((hi0) j15Var).create(b2Var, this)).resumeWith(fceVar);
                return;
            }
            if (ordinal != 3) {
                throw new ju2();
            }
            try {
                b23 b23Var = this.d;
                Object c = bof.c(b23Var, null);
                try {
                    oae.a(2, j15Var);
                    Object invoke = j15Var.invoke(b2Var, this);
                    if (invoke != k23.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    bof.a(b23Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // j23
    public final b23 c() {
        return this.d;
    }

    @Override // o13
    public final b23 getContext() {
        return this.d;
    }

    @Override // l86
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // o13
    public final void resumeWith(Object obj) {
        Throwable a = qu9.a(obj);
        if (a != null) {
            obj = new iu2(a, false);
        }
        Object C = C(obj);
        if (C == blf.b) {
            return;
        }
        g(C);
    }

    @Override // l86
    public final void x(ju2 ju2Var) {
        qlg.a(this.d, ju2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
