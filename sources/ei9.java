// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ei9 extends mu5 {
    public static final ei9 r = new ei9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ei9 n;

    public ei9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? iv5.o(i) : 0;
        Object h = ki9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((zu5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = ki9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((zu5) ((Object[]) h2)[2]).a();
        }
        this.n = new ei9(h2, objArr, i, this);
    }

    @Override // av5
    public final hi9 c() {
        boolean z = this.f;
        return new hi9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // av5
    public final ii9 d() {
        boolean z = this.f;
        return new ii9(this, new ji9(z ? 1 : 0, this.h, this.e));
    }

    @Override // av5, java.util.Map
    public final Object get(Object obj) {
        Object i = ki9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public ei9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ei9(Object obj, Object[] objArr, int i, ei9 ei9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ei9Var;
    }
}
