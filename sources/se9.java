// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class se9 extends as5 {
    public static final se9 r = new se9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient se9 n;

    public se9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? ws5.o(i) : 0;
        Object h = ye9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((ns5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = ye9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((ns5) ((Object[]) h2)[2]).a();
        }
        this.n = new se9(h2, objArr, i, this);
    }

    @Override // os5
    public final ve9 c() {
        boolean z = this.f;
        return new ve9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // os5
    public final we9 d() {
        boolean z = this.f;
        return new we9(this, new xe9(z ? 1 : 0, this.h, this.e));
    }

    @Override // os5, java.util.Map
    public final Object get(Object obj) {
        Object i = ye9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public se9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public se9(Object obj, Object[] objArr, int i, se9 se9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = se9Var;
    }
}
