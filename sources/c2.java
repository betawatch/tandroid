// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class c2 extends wx5 implements kx2, fy2 {
    public final xx2 d;

    public c2(xx2 xx2Var, boolean z) {
        super(z);
        y((ix5) xx2Var.get(sh5.c));
        this.d = xx2Var.plus(this);
    }

    @Override // wx5
    public String D() {
        return super.D();
    }

    @Override // wx5
    public final void G(Object obj) {
        if (!(obj instanceof iq2)) {
            Q(obj);
        } else {
            iq2 iq2Var = (iq2) obj;
            P(iq2Var.a, ex.a.getIntVolatile(iq2Var, iq2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(iy2 iy2Var, c2 c2Var, kt4 kt4Var) {
        int ordinal = iy2Var.ordinal();
        edc edcVar = edc.a;
        if (ordinal == 0) {
            try {
                pbc.c(pue.a(((qf0) kt4Var).create(c2Var, this)), edcVar);
                return;
            } finally {
                resumeWith(new xh9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                pue.a(((qf0) kt4Var).create(c2Var, this)).resumeWith(edcVar);
                return;
            }
            if (ordinal != 3) {
                throw new jq2();
            }
            try {
                xx2 xx2Var = this.d;
                Object c = smd.c(xx2Var, null);
                try {
                    pbc.a(2, kt4Var);
                    Object invoke = kt4Var.invoke(c2Var, this);
                    if (invoke != gy2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    smd.a(xx2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // fy2
    public final xx2 c() {
        return this.d;
    }

    @Override // kx2
    public final xx2 getContext() {
        return this.d;
    }

    @Override // wx5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // kx2
    public final void resumeWith(Object obj) {
        Throwable a = yh9.a(obj);
        if (a != null) {
            obj = new iq2(a, false);
        }
        Object C = C(obj);
        if (C == sjd.b) {
            return;
        }
        g(C);
    }

    @Override // wx5
    public final void x(jq2 jq2Var) {
        tie.a(this.d, jq2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
