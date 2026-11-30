// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class jx2 extends qf0 {
    private final vx2 _context;
    private transient ix2 intercepted;

    public jx2(ix2 ix2Var) {
        this(ix2Var, ix2Var != null ? ix2Var.getContext() : null);
    }

    @Override // ix2
    public vx2 getContext() {
        vx2 vx2Var = this._context;
        vx2Var.getClass();
        return vx2Var;
    }

    public final ix2 intercepted() {
        ix2 ix2Var = this.intercepted;
        if (ix2Var != null) {
            return ix2Var;
        }
        yx2 yx2Var = (yx2) getContext().get(zj2.b);
        ix2 ip3Var = yx2Var != null ? new ip3(yx2Var, this) : this;
        this.intercepted = ip3Var;
        return ip3Var;
    }

    @Override // qf0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        ix2 ix2Var = this.intercepted;
        if (ix2Var != null && ix2Var != this) {
            tx2 tx2Var = getContext().get(zj2.b);
            tx2Var.getClass();
            ip3 ip3Var = (ip3) ix2Var;
            do {
                unsafe = ex.a;
                j = ip3.n;
            } while (unsafe.getObjectVolatile(ip3Var, j) == iac.b);
            Object objectVolatile = unsafe.getObjectVolatile(ip3Var, j);
            xa1 xa1Var = objectVolatile instanceof xa1 ? (xa1) objectVolatile : null;
            if (xa1Var != null) {
                xa1Var.n();
            }
        }
        this.intercepted = gq2.b;
    }

    public jx2(ix2 ix2Var, vx2 vx2Var) {
        super(ix2Var);
        this._context = vx2Var;
    }
}
