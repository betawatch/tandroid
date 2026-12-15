// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class hi9 extends ou5 {
    public static final hi9 r = new hi9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient hi9 n;

    public hi9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? kv5.o(i) : 0;
        Object h = ni9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((bv5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = ni9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((bv5) ((Object[]) h2)[2]).a();
        }
        this.n = new hi9(h2, objArr, i, this);
    }

    @Override // cv5
    public final ki9 c() {
        boolean z = this.f;
        return new ki9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // cv5
    public final li9 d() {
        boolean z = this.f;
        return new li9(this, new mi9(z ? 1 : 0, this.h, this.e));
    }

    @Override // cv5, java.util.Map
    public final Object get(Object obj) {
        Object i = ni9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public hi9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public hi9(Object obj, Object[] objArr, int i, hi9 hi9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = hi9Var;
    }
}
