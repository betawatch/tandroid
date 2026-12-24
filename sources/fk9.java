// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class fk9 extends bv5 {
    public static final fk9 r = new fk9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient fk9 n;

    public fk9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? xv5.o(i) : 0;
        Object h = lk9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((ov5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = lk9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((ov5) ((Object[]) h2)[2]).a();
        }
        this.n = new fk9(h2, objArr, i, this);
    }

    @Override // pv5
    public final ik9 c() {
        boolean z = this.f;
        return new ik9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // pv5
    public final jk9 d() {
        boolean z = this.f;
        return new jk9(this, new kk9(z ? 1 : 0, this.h, this.e));
    }

    @Override // pv5, java.util.Map
    public final Object get(Object obj) {
        Object i = lk9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public fk9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public fk9(Object obj, Object[] objArr, int i, fk9 fk9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = fk9Var;
    }
}
