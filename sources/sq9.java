// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class sq9 extends k06 {
    public static final sq9 r = new sq9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient sq9 n;

    public sq9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? f16.o(i) : 0;
        Object k = yq9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((w06) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = yq9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((w06) ((Object[]) k2)[2]).a();
        }
        this.n = new sq9(k2, objArr, i, this);
    }

    @Override // x06
    public final f16 c() {
        boolean z = this.f;
        return new vq9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // x06
    public final f16 d() {
        boolean z = this.f;
        return new wq9(this, new xq9(z ? 1 : 0, this.h, this.e));
    }

    @Override // x06, java.util.Map
    public final Object get(Object obj) {
        Object l = yq9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public sq9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public sq9(Object obj, Object[] objArr, int i, sq9 sq9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = sq9Var;
    }
}
