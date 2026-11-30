// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class c2 extends tw5 implements ix2, dy2 {
    public final vx2 d;

    public c2(vx2 vx2Var, boolean z) {
        super(z);
        y((fw5) vx2Var.get(og5.c));
        this.d = vx2Var.plus(this);
    }

    @Override // tw5
    public String D() {
        return super.D();
    }

    @Override // tw5
    public final void G(Object obj) {
        if (!(obj instanceof hq2)) {
            Q(obj);
        } else {
            hq2 hq2Var = (hq2) obj;
            P(hq2Var.a, ex.a.getIntVolatile(hq2Var, hq2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(gy2 gy2Var, c2 c2Var, ft4 ft4Var) {
        int ordinal = gy2Var.ordinal();
        xbc xbcVar = xbc.a;
        if (ordinal == 0) {
            try {
                iac.c(use.a(((qf0) ft4Var).create(c2Var, this)), xbcVar);
                return;
            } finally {
                resumeWith(new qg9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                use.a(((qf0) ft4Var).create(c2Var, this)).resumeWith(xbcVar);
                return;
            }
            if (ordinal != 3) {
                throw new iq2();
            }
            try {
                vx2 vx2Var = this.d;
                Object c = ukd.c(vx2Var, null);
                try {
                    iac.a(2, ft4Var);
                    Object invoke = ft4Var.invoke(c2Var, this);
                    if (invoke != ey2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    ukd.a(vx2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // dy2
    public final vx2 c() {
        return this.d;
    }

    @Override // ix2
    public final vx2 getContext() {
        return this.d;
    }

    @Override // tw5
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // ix2
    public final void resumeWith(Object obj) {
        Throwable a = rg9.a(obj);
        if (a != null) {
            obj = new hq2(a, false);
        }
        Object C = C(obj);
        if (C == vhd.b) {
            return;
        }
        g(C);
    }

    @Override // tw5
    public final void x(iq2 iq2Var) {
        pge.a(this.d, iq2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
