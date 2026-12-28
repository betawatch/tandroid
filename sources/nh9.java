// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class nh9 extends uu5 {
    public static final nh9 r = new nh9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient nh9 n;

    public nh9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? pv5.o(i) : 0;
        Object k = th9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((gv5) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = th9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((gv5) ((Object[]) k2)[2]).a();
        }
        this.n = new nh9(k2, objArr, i, this);
    }

    @Override // hv5
    public final pv5 c() {
        boolean z = this.f;
        return new qh9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // hv5
    public final pv5 d() {
        boolean z = this.f;
        return new rh9(this, new sh9(z ? 1 : 0, this.h, this.e));
    }

    @Override // hv5, java.util.Map
    public final Object get(Object obj) {
        Object l = th9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public nh9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public nh9(Object obj, Object[] objArr, int i, nh9 nh9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = nh9Var;
    }
}
