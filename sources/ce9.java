// default package

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class ce9 extends er5 {
    public static final ce9 r = new ce9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ce9 n;

    public ce9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? as5.o(i) : 0;
        Object h = ie9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((rr5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = ie9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((rr5) ((Object[]) h2)[2]).a();
        }
        this.n = new ce9(h2, objArr, i, this);
    }

    @Override // sr5
    public final fe9 c() {
        boolean z = this.f;
        return new fe9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // sr5
    public final ge9 d() {
        boolean z = this.f;
        return new ge9(this, new he9(z ? 1 : 0, this.h, this.e));
    }

    @Override // sr5, java.util.Map
    public final Object get(Object obj) {
        Object i = ie9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public ce9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ce9(Object obj, Object[] objArr, int i, ce9 ce9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ce9Var;
    }
}
