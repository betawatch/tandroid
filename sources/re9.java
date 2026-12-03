// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class re9 extends yr5 {
    public static final re9 r = new re9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient re9 n;

    public re9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? us5.o(i) : 0;
        Object h = xe9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((ls5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = xe9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((ls5) ((Object[]) h2)[2]).a();
        }
        this.n = new re9(h2, objArr, i, this);
    }

    @Override // ms5
    public final ue9 c() {
        boolean z = this.f;
        return new ue9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // ms5
    public final ve9 d() {
        boolean z = this.f;
        return new ve9(this, new we9(z ? 1 : 0, this.h, this.e));
    }

    @Override // ms5, java.util.Map
    public final Object get(Object obj) {
        Object i = xe9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public re9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public re9(Object obj, Object[] objArr, int i, re9 re9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = re9Var;
    }
}
