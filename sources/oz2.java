// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class oz2 extends yg0 {
    private final a03 _context;
    private transient nz2 intercepted;

    public oz2(nz2 nz2Var) {
        this(nz2Var, nz2Var != null ? nz2Var.getContext() : null);
    }

    @Override // nz2
    public a03 getContext() {
        a03 a03Var = this._context;
        a03Var.getClass();
        return a03Var;
    }

    public final nz2 intercepted() {
        nz2 nz2Var = this.intercepted;
        if (nz2Var != null) {
            return nz2Var;
        }
        d03 d03Var = (d03) getContext().get(bm2.b);
        nz2 bs3Var = d03Var != null ? new bs3(d03Var, this) : this;
        this.intercepted = bs3Var;
        return bs3Var;
    }

    @Override // yg0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        nz2 nz2Var = this.intercepted;
        if (nz2Var != null && nz2Var != this) {
            yz2 yz2Var = getContext().get(bm2.b);
            yz2Var.getClass();
            bs3 bs3Var = (bs3) nz2Var;
            do {
                unsafe = cy.a;
                j = bs3.n;
            } while (unsafe.getObjectVolatile(bs3Var, j) == k88.b);
            Object objectVolatile = unsafe.getObjectVolatile(bs3Var, j);
            gc1 gc1Var = objectVolatile instanceof gc1 ? (gc1) objectVolatile : null;
            if (gc1Var != null) {
                gc1Var.n();
            }
        }
        this.intercepted = gs2.b;
    }

    public oz2(nz2 nz2Var, a03 a03Var) {
        super(nz2Var);
        this._context = a03Var;
    }
}
