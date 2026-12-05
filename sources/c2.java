// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class c2 extends a06 implements wy2, rz2 {
    public final jz2 d;

    public c2(jz2 jz2Var, boolean z) {
        super(z);
        y((mz5) jz2Var.get(tj5.c));
        this.d = jz2Var.plus(this);
    }

    @Override // a06
    public String D() {
        return super.D();
    }

    @Override // a06
    public final void G(Object obj) {
        if (!(obj instanceof pr2)) {
            Q(obj);
        } else {
            pr2 pr2Var = (pr2) obj;
            P(pr2Var.a, rx.a.getIntVolatile(pr2Var, pr2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(uz2 uz2Var, c2 c2Var, jv4 jv4Var) {
        int ordinal = uz2Var.ordinal();
        vgc vgcVar = vgc.a;
        if (ordinal == 0) {
            try {
                gfc.c(hye.a(((og0) jv4Var).create(c2Var, this)), vgcVar);
                return;
            } finally {
                resumeWith(new xk9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                hye.a(((og0) jv4Var).create(c2Var, this)).resumeWith(vgcVar);
                return;
            }
            if (ordinal != 3) {
                throw new qr2();
            }
            try {
                jz2 jz2Var = this.d;
                Object c = mqd.c(jz2Var, null);
                try {
                    gfc.a(2, jv4Var);
                    Object invoke = jv4Var.invoke(c2Var, this);
                    if (invoke != sz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    mqd.a(jz2Var, c);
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

    @Override // a06
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // wy2
    public final void resumeWith(Object obj) {
        Throwable a = yk9.a(obj);
        if (a != null) {
            obj = new pr2(a, false);
        }
        Object C = C(obj);
        if (C == lnd.b) {
            return;
        }
        g(C);
    }

    @Override // a06
    public final void x(qr2 qr2Var) {
        ome.a(this.d, qr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
