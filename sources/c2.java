// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class c2 extends h16 implements dz2, yz2 {
    public final qz2 d;

    public c2(qz2 qz2Var, boolean z) {
        super(z);
        y((t06) qz2Var.get(cl5.c));
        this.d = qz2Var.plus(this);
    }

    @Override // h16
    public String D() {
        return super.D();
    }

    @Override // h16
    public final void G(Object obj) {
        if (!(obj instanceof xr2)) {
            Q(obj);
        } else {
            xr2 xr2Var = (xr2) obj;
            P(xr2Var.a, ay.a.getIntVolatile(xr2Var, xr2.b) != 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void R(b03 b03Var, c2 c2Var, rv4 rv4Var) {
        int ordinal = b03Var.ordinal();
        mhc mhcVar = mhc.a;
        if (ordinal == 0) {
            try {
                vfc.c(zye.a(((yg0) rv4Var).create(c2Var, this)), mhcVar);
                return;
            } finally {
                resumeWith(new ul9(th));
            }
        }
        if (ordinal != 1) {
            if (ordinal == 2) {
                zye.a(((yg0) rv4Var).create(c2Var, this)).resumeWith(mhcVar);
                return;
            }
            if (ordinal != 3) {
                throw new yr2();
            }
            try {
                qz2 qz2Var = this.d;
                Object c = crd.c(qz2Var, null);
                try {
                    vfc.a(2, rv4Var);
                    Object invoke = rv4Var.invoke(c2Var, this);
                    if (invoke != zz2.a) {
                        resumeWith(invoke);
                    }
                } finally {
                    crd.a(qz2Var, c);
                }
            } catch (Throwable th) {
            }
        }
    }

    @Override // yz2
    public final qz2 c() {
        return this.d;
    }

    @Override // dz2
    public final qz2 getContext() {
        return this.d;
    }

    @Override // h16
    public final String l() {
        return getClass().getSimpleName().concat(" was cancelled");
    }

    @Override // dz2
    public final void resumeWith(Object obj) {
        Throwable a = vl9.a(obj);
        if (a != null) {
            obj = new xr2(a, false);
        }
        Object C = C(obj);
        if (C == cod.b) {
            return;
        }
        g(C);
    }

    @Override // h16
    public final void x(yr2 yr2Var) {
        fne.a(this.d, yr2Var);
    }

    public void Q(Object obj) {
    }

    public void P(Throwable th, boolean z) {
    }
}
