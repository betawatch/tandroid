// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public abstract class ez2 extends yg0 {
    private final qz2 _context;
    private transient dz2 intercepted;

    public ez2(dz2 dz2Var) {
        this(dz2Var, dz2Var != null ? dz2Var.getContext() : null);
    }

    @Override // dz2
    public qz2 getContext() {
        qz2 qz2Var = this._context;
        qz2Var.getClass();
        return qz2Var;
    }

    public final dz2 intercepted() {
        dz2 dz2Var = this.intercepted;
        if (dz2Var != null) {
            return dz2Var;
        }
        tz2 tz2Var = (tz2) getContext().get(pl2.b);
        dz2 hr3Var = tz2Var != null ? new hr3(tz2Var, this) : this;
        this.intercepted = hr3Var;
        return hr3Var;
    }

    @Override // yg0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        dz2 dz2Var = this.intercepted;
        if (dz2Var != null && dz2Var != this) {
            oz2 oz2Var = getContext().get(pl2.b);
            oz2Var.getClass();
            hr3 hr3Var = (hr3) dz2Var;
            do {
                unsafe = ay.a;
                j = hr3.n;
            } while (unsafe.getObjectVolatile(hr3Var, j) == vfc.b);
            Object objectVolatile = unsafe.getObjectVolatile(hr3Var, j);
            gc1 gc1Var = objectVolatile instanceof gc1 ? (gc1) objectVolatile : null;
            if (gc1Var != null) {
                gc1Var.n();
            }
        }
        this.intercepted = wr2.b;
    }

    public ez2(dz2 dz2Var, qz2 qz2Var) {
        super(dz2Var);
        this._context = qz2Var;
    }
}
