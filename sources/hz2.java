// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class hz2 extends yg0 {
    private final tz2 _context;
    private transient gz2 intercepted;

    public hz2(gz2 gz2Var) {
        this(gz2Var, gz2Var != null ? gz2Var.getContext() : null);
    }

    @Override // gz2
    public tz2 getContext() {
        tz2 tz2Var = this._context;
        tz2Var.getClass();
        return tz2Var;
    }

    public final gz2 intercepted() {
        gz2 gz2Var = this.intercepted;
        if (gz2Var != null) {
            return gz2Var;
        }
        wz2 wz2Var = (wz2) getContext().get(pl2.b);
        gz2 ir3Var = wz2Var != null ? new ir3(wz2Var, this) : this;
        this.intercepted = ir3Var;
        return ir3Var;
    }

    @Override // yg0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        gz2 gz2Var = this.intercepted;
        if (gz2Var != null && gz2Var != this) {
            rz2 rz2Var = getContext().get(pl2.b);
            rz2Var.getClass();
            ir3 ir3Var = (ir3) gz2Var;
            do {
                unsafe = cy.a;
                j = ir3.n;
            } while (unsafe.getObjectVolatile(ir3Var, j) == hgc.b);
            Object objectVolatile = unsafe.getObjectVolatile(ir3Var, j);
            gc1 gc1Var = objectVolatile instanceof gc1 ? (gc1) objectVolatile : null;
            if (gc1Var != null) {
                gc1Var.n();
            }
        }
        this.intercepted = xr2.b;
    }

    public hz2(gz2 gz2Var, tz2 tz2Var) {
        super(gz2Var);
        this._context = tz2Var;
    }
}
