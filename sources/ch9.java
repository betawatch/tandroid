// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ch9 extends rt5 {
    public static final ch9 r = new ch9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ch9 n;

    public ch9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? nu5.o(i) : 0;
        Object h = ih9.h(objArr, i, o, 0);
        if (h instanceof Object[]) {
            throw ((eu5) ((Object[]) h)[2]).a();
        }
        this.d = h;
        Object h2 = ih9.h(objArr, i, o, 1);
        if (h2 instanceof Object[]) {
            throw ((eu5) ((Object[]) h2)[2]).a();
        }
        this.n = new ch9(h2, objArr, i, this);
    }

    @Override // fu5
    public final fh9 c() {
        boolean z = this.f;
        return new fh9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // fu5
    public final gh9 d() {
        boolean z = this.f;
        return new gh9(this, new hh9(z ? 1 : 0, this.h, this.e));
    }

    @Override // fu5, java.util.Map
    public final Object get(Object obj) {
        Object i = ih9.i(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (i == null) {
            return null;
        }
        return i;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public ch9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ch9(Object obj, Object[] objArr, int i, ch9 ch9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ch9Var;
    }
}
