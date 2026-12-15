// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ii9 extends pu5 {
    public static final ii9 r = new ii9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ii9 n;

    public ii9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? lv5.o(i) : 0;
        Object h = oi9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((cv5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = oi9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((cv5) ((Object[]) h2)[2]).a();
        }
        this.n = new ii9(h2, objArr, i, this);
    }

    @Override // dv5
    public final li9 c() {
        boolean z = this.f;
        return new li9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // dv5
    public final mi9 d() {
        boolean z = this.f;
        return new mi9(this, new ni9(z ? 1 : 0, this.h, this.e));
    }

    @Override // dv5, java.util.Map
    public final Object get(Object obj) {
        Object i = oi9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public ii9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ii9(Object obj, Object[] objArr, int i, ii9 ii9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ii9Var;
    }
}
