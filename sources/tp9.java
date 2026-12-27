// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class tp9 extends i06 {
    public static final tp9 r = new tp9();
    public final transient Object d;
    public final transient Object[] e;
    public final transient boolean f;
    public final transient int h;
    public final transient tp9 n;

    public tp9(int i, Object[] objArr) {
        this.e = objArr;
        this.h = i;
        this.f = false;
        int o = i >= 2 ? d16.o(i) : 0;
        Object k = zp9.k(objArr, i, o, 0);
        if (k instanceof Object[]) {
            throw ((u06) ((Object[]) k)[2]).a();
        }
        this.d = k;
        Object k2 = zp9.k(objArr, i, o, 1);
        if (k2 instanceof Object[]) {
            throw ((u06) ((Object[]) k2)[2]).a();
        }
        this.n = new tp9(k2, objArr, i, this);
    }

    @Override // v06
    public final d16 c() {
        boolean z = this.f;
        return new wp9(this, this.e, z ? 1 : 0, this.h);
    }

    @Override // v06
    public final d16 d() {
        boolean z = this.f;
        return new xp9(this, new yp9(z ? 1 : 0, this.h, this.e));
    }

    @Override // v06, java.util.Map
    public final Object get(Object obj) {
        Object l = zp9.l(this.d, this.e, this.h, this.f ? 1 : 0, obj);
        if (l == null) {
            return null;
        }
        return l;
    }

    @Override // java.util.Map
    public final int size() {
        return this.h;
    }

    public tp9() {
        this.d = null;
        this.e = new Object[0];
        this.f = false;
        this.h = 0;
        this.n = this;
    }

    public tp9(Object obj, Object[] objArr, int i, tp9 tp9Var) {
        this.d = obj;
        this.e = objArr;
        this.f = true;
        this.h = i;
        this.n = tp9Var;
    }
}
