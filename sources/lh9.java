// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class lh9 extends st5 {
    public static final lh9 r = new lh9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient lh9 n;

    public lh9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? ou5.o(i) : 0;
        Object h = rh9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((fu5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = rh9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((fu5) ((Object[]) h2)[2]).a();
        }
        this.n = new lh9(h2, objArr, i, this);
    }

    @Override // gu5
    public final oh9 c() {
        boolean z = this.f;
        return new oh9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // gu5
    public final ph9 d() {
        boolean z = this.f;
        return new ph9(this, new qh9(z ? 1 : 0, this.h, this.e));
    }

    @Override // gu5, java.util.Map
    public final Object get(Object obj) {
        Object i = rh9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public lh9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public lh9(Object obj, Object[] objArr, int i, lh9 lh9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = lh9Var;
    }
}
