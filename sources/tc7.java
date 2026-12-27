// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tc7 extends awd {
    public final awd e;
    public final k06 f;
    public final k06 g;

    public tc7(awd awdVar, k06 k06Var, k06 k06Var2) {
        this.e = awdVar;
        this.f = k06Var;
        this.g = k06Var2;
    }

    @Override // awd
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // awd
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        awd awdVar = this.e;
        return (!z || (obj2 = ((sq9) this.g).n.get(obj)) == null) ? awdVar.b(obj) : awdVar.b(obj2);
    }

    @Override // awd
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // awd
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // awd
    public final xvd f(int i, xvd xvdVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, xvdVar, z);
        if (z) {
            Object obj = xvdVar.a;
            k06 k06Var = this.g;
            if (obj != null && (str2 = (String) k06Var.get(obj)) != null) {
                xvdVar.a = str2;
            }
            Object obj2 = xvdVar.b;
            if (obj2 != null && (str = (String) k06Var.get(obj2)) != null) {
                xvdVar.b = str;
            }
        }
        return xvdVar;
    }

    @Override // awd
    public final int h() {
        return this.e.h();
    }

    @Override // awd
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // awd
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // awd
    public final zvd m(int i, zvd zvdVar, long j) {
        String str;
        this.e.m(i, zvdVar, j);
        Object obj = zvdVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            zvdVar.a = str;
        }
        return zvdVar;
    }

    @Override // awd
    public final int o() {
        return this.e.o();
    }
}
