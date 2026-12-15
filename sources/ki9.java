// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ki9 extends ru5 {
    public static final ki9 r = new ki9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ki9 n;

    public ki9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? nv5.o(i) : 0;
        Object h = qi9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((ev5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = qi9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((ev5) ((Object[]) h2)[2]).a();
        }
        this.n = new ki9(h2, objArr, i, this);
    }

    @Override // fv5
    public final ni9 c() {
        boolean z = this.f;
        return new ni9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // fv5
    public final oi9 d() {
        boolean z = this.f;
        return new oi9(this, new pi9(z ? 1 : 0, this.h, this.e));
    }

    @Override // fv5, java.util.Map
    public final Object get(Object obj) {
        Object i = qi9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public ki9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ki9(Object obj, Object[] objArr, int i, ki9 ki9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ki9Var;
    }
}
