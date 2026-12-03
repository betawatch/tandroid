// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class c2 extends oz5 implements wy2, rz2 {
    public final jz2 d;

    public c2(jz2 jz2Var, boolean z) {
        super(z);
        y((az5) jz2Var.get(jj5.c));
        this.d = jz2Var.plus(this);
    }

    @Override // oz5
    public String D() {
        return super.D();
    }

    @Override // oz5
    public final void G(Object obj) {
        if (!(obj instanceof or2)) {
            Q(obj);
        } else {
            or2 or2Var = (or2) obj;
            P(or2Var.a, qx.a.getIntVolatile(or2Var, or2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(uz2 uz2Var, c2 c2Var, zu4 zu4Var) {
        int ordinal = uz2Var.ordinal();
        ffc ffcVar = ffc.a;
        if (ordinal == 0) {
            try {
                qdc.c(qwe.a(((ng0) zu4Var).create(c2Var, this)), ffcVar);
                return;
            } finally {
                resumeWith(new qj9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                qwe.a(((ng0) zu4Var).create(c2Var, this)).resumeWith(ffcVar);
                return;
            }
            if (ordinal != 3) {
                throw new pr2();
            }
            try {
                jz2 jz2Var = this.d;
                Object c = wod.c(jz2Var, null);
                try {
                    qdc.a(2, zu4Var);
                    Object invoke = zu4Var.invoke(c2Var, this);
                    if (invoke != sz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    wod.a(jz2Var, c);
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

    @Override // oz5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = rj9.a(obj);
        if (a != null) {
            obj = new or2(a, false);
        }
        Object C = C(obj);
        if (C == vld.b) {
            return;
        }
        g(C);
    }

    @Override // oz5
    public final void x(pr2 pr2Var) {
        zke.a(this.d, pr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
