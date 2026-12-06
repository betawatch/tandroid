// default package

import sun.misc.Unsafe;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class cz2 extends tg0 {
    private final oz2 _context;
    private transient bz2 intercepted;

    public cz2(bz2 bz2Var) {
        this(bz2Var, bz2Var != null ? bz2Var.getContext() : null);
    }

    @Override // bz2
    public oz2 getContext() {
        oz2 oz2Var = this._context;
        oz2Var.getClass();
        return oz2Var;
    }

    public final bz2 intercepted() {
        bz2 bz2Var = this.intercepted;
        if (bz2Var != null) {
            return bz2Var;
        }
        rz2 rz2Var = (rz2) getContext().get(ll2.b);
        bz2 fr3Var = rz2Var != null ? new fr3(rz2Var, this) : this;
        this.intercepted = fr3Var;
        return fr3Var;
    }

    @Override // tg0
    public void releaseIntercepted() {
        Unsafe unsafe;
        long j;
        bz2 bz2Var = this.intercepted;
        if (bz2Var != null && bz2Var != this) {
            mz2 mz2Var = getContext().get(ll2.b);
            mz2Var.getClass();
            fr3 fr3Var = (fr3) bz2Var;
            do {
                unsafe = wx.a;
                j = fr3.n;
            } while (unsafe.getObjectVolatile(fr3Var, j) == nfc.b);
            Object objectVolatile = unsafe.getObjectVolatile(fr3Var, j);
            bc1 bc1Var = objectVolatile instanceof bc1 ? (bc1) objectVolatile : null;
            if (bc1Var != null) {
                bc1Var.n();
            }
        }
        this.intercepted = sr2.b;
    }

    public cz2(bz2 bz2Var, oz2 oz2Var) {
        super(bz2Var);
        this._context = oz2Var;
    }
}
