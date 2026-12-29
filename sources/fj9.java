// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class fj9 extends wu5 {
    public static final fj9 r = new fj9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient fj9 n;

    public fj9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? rv5.o(i) : 0;
        Object k = lj9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((iv5) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = lj9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((iv5) ((Object[]) k2)[2]).a();
        }
        this.n = new fj9(k2, objArr, i, this);
    }

    @Override // jv5
    public final rv5 c() {
        boolean z = this.f;
        return new ij9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // jv5
    public final rv5 d() {
        boolean z = this.f;
        return new jj9(this, new kj9(z ? 1 : 0, this.h, this.e));
    }

    @Override // jv5, java.util.Map
    public final Object get(Object obj) {
        Object l = lj9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public fj9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public fj9(Object obj, Object[] objArr, int i, fj9 fj9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = fj9Var;
    }
}
