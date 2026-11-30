// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class lx2 extends qf0 {
    private final xx2 _context;
    private transient kx2 intercepted;

    public lx2(kx2 kx2Var) {
        this(kx2Var, kx2Var != null ? kx2Var.getContext() : null);
    }

    @Override // kx2
    public xx2 getContext() {
        xx2 xx2Var = this._context;
        xx2Var.getClass();
        return xx2Var;
    }

    public final kx2 intercepted() {
        kx2 kx2Var = this.intercepted;
        if (kx2Var != null) {
            return kx2Var;
        }
        ay2 ay2Var = (ay2) getContext().get(ak2.b);
        kx2 lp3Var = ay2Var != null ? new lp3(ay2Var, this) : this;
        this.intercepted = lp3Var;
        return lp3Var;
    }

    @Override // qf0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        kx2 kx2Var = this.intercepted;
        if (kx2Var != null && kx2Var != this) {
            vx2 vx2Var = getContext().get(ak2.b);
            vx2Var.getClass();
            lp3 lp3Var = (lp3) kx2Var;
            do {
                unsafe = ex.a;
                j = lp3.n;
            } while (unsafe.getObjectVolatile(lp3Var, j) == pbc.b);
            Object objectVolatile = unsafe.getObjectVolatile(lp3Var, j);
            xa1 xa1Var = objectVolatile instanceof xa1 ? (xa1) objectVolatile : null;
            if (xa1Var != null) {
                xa1Var.n();
            }
        }
        this.intercepted = hq2.b;
    }

    public lx2(kx2 kx2Var, xx2 xx2Var) {
        super(kx2Var);
        this._context = xx2Var;
    }
}
