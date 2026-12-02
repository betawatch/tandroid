// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public abstract class ey2 extends ag0 {
    private final qy2 _context;
    private transient dy2 intercepted;

    public ey2(dy2 dy2Var) {
        this(dy2Var, dy2Var != null ? dy2Var.getContext() : null);
    }

    @Override // dy2
    public qy2 getContext() {
        qy2 qy2Var = this._context;
        qy2Var.getClass();
        return qy2Var;
    }

    public final dy2 intercepted() {
        dy2 dy2Var = this.intercepted;
        if (dy2Var != null) {
            return dy2Var;
        }
        ty2 ty2Var = (ty2) getContext().get(tk2.b);
        dy2 eq3Var = ty2Var != null ? new eq3(ty2Var, this) : this;
        this.intercepted = eq3Var;
        return eq3Var;
    }

    @Override // ag0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        dy2 dy2Var = this.intercepted;
        if (dy2Var != null && dy2Var != this) {
            oy2 oy2Var = getContext().get(tk2.b);
            oy2Var.getClass();
            eq3 eq3Var = (eq3) dy2Var;
            do {
                unsafe = dx.a;
                j = eq3.n;
            } while (unsafe.getObjectVolatile(eq3Var, j) == wcc.b);
            Object objectVolatile = unsafe.getObjectVolatile(eq3Var, j);
            jb1 jb1Var = objectVolatile instanceof jb1 ? (jb1) objectVolatile : null;
            if (jb1Var != null) {
                jb1Var.n();
            }
        }
        this.intercepted = ar2.b;
    }

    public ey2(dy2 dy2Var, qy2 qy2Var) {
        super(dy2Var);
        this._context = qy2Var;
    }
}
