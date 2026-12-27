// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class p13 extends hi0 {
    private final b23 _context;
    private transient o13 intercepted;

    public p13(o13 o13Var) {
        this(o13Var, o13Var != null ? o13Var.getContext() : null);
    }

    @Override // o13
    public b23 getContext() {
        b23 b23Var = this._context;
        b23Var.getClass();
        return b23Var;
    }

    public final o13 intercepted() {
        o13 o13Var = this.intercepted;
        if (o13Var != null) {
            return o13Var;
        }
        e23 e23Var = (e23) getContext().get(qr5.a);
        o13 nv3Var = e23Var != null ? new nv3(e23Var, this) : this;
        this.intercepted = nv3Var;
        return nv3Var;
    }

    @Override // hi0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        o13 o13Var = this.intercepted;
        if (o13Var != null && o13Var != this) {
            z13 z13Var = getContext().get(qr5.a);
            z13Var.getClass();
            nv3 nv3Var = (nv3) o13Var;
            do {
                unsafe = cz.a;
                j = nv3.n;
            } while (unsafe.getObjectVolatile(nv3Var, j) == m9f.b);
            Object objectVolatile = unsafe.getObjectVolatile(nv3Var, j);
            sd1 sd1Var = objectVolatile instanceof sd1 ? (sd1) objectVolatile : null;
            if (sd1Var != null) {
                sd1Var.n();
            }
        }
        this.intercepted = hu2.b;
    }

    public p13(o13 o13Var, b23 b23Var) {
        super(o13Var);
        this._context = b23Var;
    }
}
