// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class qb9 extends ep5 {
    public static final qb9 r = new qb9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient qb9 n;

    public qb9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? aq5.o(i) : 0;
        Object h = wb9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((rp5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = wb9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((rp5) ((Object[]) h2)[2]).a();
        }
        this.n = new qb9(h2, objArr, i, this);
    }

    @Override // sp5
    public final tb9 c() {
        boolean z = this.f;
        return new tb9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // sp5
    public final ub9 d() {
        boolean z = this.f;
        return new ub9(this, new vb9(z ? 1 : 0, this.h, this.e));
    }

    @Override // sp5, java.util.Map
    public final Object get(Object obj) {
        Object i = wb9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public qb9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public qb9(Object obj, Object[] objArr, int i, qb9 qb9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = qb9Var;
    }
}
