// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class hg9 extends os5 {
    public static final hg9 r = new hg9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient hg9 n;

    public hg9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? kt5.o(i) : 0;
        Object h = ng9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((bt5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = ng9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((bt5) ((Object[]) h2)[2]).a();
        }
        this.n = new hg9(h2, objArr, i, this);
    }

    @Override // ct5
    public final kg9 c() {
        boolean z = this.f;
        return new kg9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // ct5
    public final lg9 d() {
        boolean z = this.f;
        return new lg9(this, new mg9(z ? 1 : 0, this.h, this.e));
    }

    @Override // ct5, java.util.Map
    public final Object get(Object obj) {
        Object i = ng9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public hg9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public hg9(Object obj, Object[] objArr, int i, hg9 hg9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = hg9Var;
    }
}
