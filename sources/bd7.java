// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class bd7 extends wcc {
    public final wcc e;
    public final s06 f;
    public final s06 g;

    public bd7(wcc wccVar, s06 s06Var, s06 s06Var2) {
        this.e = wccVar;
        this.f = s06Var;
        this.g = s06Var2;
    }

    @Override // wcc
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // wcc
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        wcc wccVar = this.e;
        return (!z || (obj2 = ((yq9) this.g).n.get(obj)) == null) ? wccVar.b(obj) : wccVar.b(obj2);
    }

    @Override // wcc
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // wcc
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // wcc
    public final tcc f(int i, tcc tccVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, tccVar, z);
        if (z) {
            Object obj = tccVar.a;
            s06 s06Var = this.g;
            if (obj != null && (str2 = (String) s06Var.get(obj)) != null) {
                tccVar.a = str2;
            }
            Object obj2 = tccVar.b;
            if (obj2 != null && (str = (String) s06Var.get(obj2)) != null) {
                tccVar.b = str;
            }
        }
        return tccVar;
    }

    @Override // wcc
    public final int h() {
        return this.e.h();
    }

    @Override // wcc
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // wcc
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // wcc
    public final vcc m(int i, vcc vccVar, long j) {
        String str;
        this.e.m(i, vccVar, j);
        Object obj = vccVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            vccVar.a = str;
        }
        return vccVar;
    }

    @Override // wcc
    public final int o() {
        return this.e.o();
    }
}
