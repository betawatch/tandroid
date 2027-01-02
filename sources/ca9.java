// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ca9 extends pp5 {
    public static final ca9 r = new ca9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient ca9 n;

    public ca9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? jq5.o(i) : 0;
        Object k = ia9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((aq5) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = ia9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((aq5) ((Object[]) k2)[2]).a();
        }
        this.n = new ca9(k2, objArr, i, this);
    }

    @Override // bq5
    public final jq5 c() {
        boolean z = this.f;
        return new fa9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // bq5
    public final jq5 d() {
        boolean z = this.f;
        return new ga9(this, new ha9(z ? 1 : 0, this.h, this.e));
    }

    @Override // bq5, java.util.Map
    public final Object get(Object obj) {
        Object l = ia9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public ca9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public ca9(Object obj, Object[] objArr, int i, ca9 ca9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = ca9Var;
    }
}
