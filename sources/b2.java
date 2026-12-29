// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class b2 extends w26 implements wy2, rz2 {
    public final jz2 d;

    public b2(jz2 jz2Var, boolean z) {
        super(z);
        y((i26) jz2Var.get(lo7.b));
        this.d = jz2Var.plus(this);
    }

    @Override // w26
    public String D() {
        return super.D();
    }

    @Override // w26
    public final void G(Object obj) {
        if (!(obj instanceof vr2)) {
            Q(obj);
        } else {
            vr2 vr2Var = (vr2) obj;
            P(vr2Var.a, ny.a.getIntVolatile(vr2Var, vr2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(uz2 uz2Var, b2 b2Var, lx4 lx4Var) {
        int ordinal = uz2Var.ordinal();
        a8f a8fVar = a8f.a;
        if (ordinal == 0) {
            try {
                k6f.c(ish.a(((oh0) lx4Var).create(b2Var, this)), a8fVar);
                return;
            } finally {
                resumeWith(new bo9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                ish.a(((oh0) lx4Var).create(b2Var, this)).resumeWith(a8fVar);
                return;
            }
            if (ordinal != 3) {
                throw new wr2();
            }
            try {
                jz2 jz2Var = this.d;
                Object c = ojg.c(jz2Var, null);
                try {
                    k6f.a(2, lx4Var);
                    Object invoke = lx4Var.invoke(b2Var, this);
                    if (invoke != sz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    ojg.a(jz2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // rz2
    public final jz2 c() {
        return this.d;
    }

    @Override // wy2
    public final jz2 getContext() {
        return this.d;
    }

    @Override // w26
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = co9.a(obj);
        if (a != null) {
            obj = new vr2(a, false);
        }
        Object C = C(obj);
        if (C == ogg.b) {
            return;
        }
        g(C);
    }

    @Override // w26
    public final void x(wr2 wr2Var) {
        iih.a(this.d, wr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
