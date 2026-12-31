// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class ix2 extends ih0 {
    private final ux2 _context;
    private transient hx2 intercepted;

    public ix2(hx2 hx2Var) {
        this(hx2Var, hx2Var != null ? hx2Var.getContext() : null);
    }

    @Override // hx2
    public ux2 getContext() {
        ux2 ux2Var = this._context;
        ux2Var.getClass();
        return ux2Var;
    }

    public final hx2 intercepted() {
        hx2 hx2Var = this.intercepted;
        if (hx2Var != null) {
            return hx2Var;
        }
        xx2 xx2Var = (xx2) getContext().get(bj5.b);
        hx2 yq3Var = xx2Var != null ? new yq3(xx2Var, this) : this;
        this.intercepted = yq3Var;
        return yq3Var;
    }

    @Override // ih0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        hx2 hx2Var = this.intercepted;
        if (hx2Var != null && hx2Var != this) {
            sx2 sx2Var = getContext().get(bj5.b);
            sx2Var.getClass();
            yq3 yq3Var = (yq3) hx2Var;
            do {
                unsafe = jy.a;
                j = yq3.n;
            } while (unsafe.getObjectVolatile(yq3Var, j) == pef.b);
            Object objectVolatile = unsafe.getObjectVolatile(yq3Var, j);
            xb1 xb1Var = objectVolatile instanceof xb1 ? (xb1) objectVolatile : null;
            if (xb1Var != null) {
                xb1Var.n();
            }
        }
        this.intercepted = eq2.b;
    }

    public ix2(hx2 hx2Var, ux2 ux2Var) {
        super(hx2Var);
        this._context = ux2Var;
    }
}
