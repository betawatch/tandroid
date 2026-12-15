// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class s57 extends a2c {
    public final a2c e;
    public final mu5 f;
    public final mu5 g;

    public s57(a2c a2cVar, mu5 mu5Var, mu5 mu5Var2) {
        this.e = a2cVar;
        this.f = mu5Var;
        this.g = mu5Var2;
    }

    @Override // a2c
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // a2c
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        a2c a2cVar = this.e;
        return (!z || (obj2 = ((ei9) this.g).n.get(obj)) == null) ? a2cVar.b(obj) : a2cVar.b(obj2);
    }

    @Override // a2c
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // a2c
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // a2c
    public final x1c f(int i, x1c x1cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, x1cVar, z);
        if (z) {
            Object obj = x1cVar.a;
            mu5 mu5Var = this.g;
            if (obj != null && (str2 = (String) mu5Var.get(obj)) != null) {
                x1cVar.a = str2;
            }
            Object obj2 = x1cVar.b;
            if (obj2 != null && (str = (String) mu5Var.get(obj2)) != null) {
                x1cVar.b = str;
            }
        }
        return x1cVar;
    }

    @Override // a2c
    public final int h() {
        return this.e.h();
    }

    @Override // a2c
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // a2c
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // a2c
    public final z1c m(int i, z1c z1cVar, long j) {
        String str;
        this.e.m(i, z1cVar, j);
        Object obj = z1cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            z1cVar.a = str;
        }
        return z1cVar;
    }

    @Override // a2c
    public final int o() {
        return this.e.o();
    }
}
