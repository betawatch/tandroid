// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class uh9 extends nv5 {
    public static final uh9 n;
    public final transient jz7 e;
    public final transient int f;
    public transient mv5 h;

    static {
        jz7 jz7Var = new jz7();
        jz7Var.d(3);
        n = new uh9(jz7Var);
    }

    public uh9(jz7 jz7Var) {
        this.e = jz7Var;
        long j = 0;
        int i = 0;
        while (true) {
            int i2 = jz7Var.c;
            if (i >= i2) {
                this.f = eph.e(j);
                return;
            } else {
                evh.j(i, i2);
                j += jz7Var.b[i];
                i++;
            }
        }
    }

    @Override // yu5
    public final boolean m() {
        throw null;
    }

    @Override // nv5
    public final pv5 o() {
        mv5 mv5Var = this.h;
        if (mv5Var != null) {
            return mv5Var;
        }
        mv5 mv5Var2 = new mv5(this, (byte) 1);
        this.h = mv5Var2;
        return mv5Var2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        return this.f;
    }
}
