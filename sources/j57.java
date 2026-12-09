// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class j57 extends o0c {
    public final o0c e;
    public final st5 f;
    public final st5 g;

    public j57(o0c o0cVar, st5 st5Var, st5 st5Var2) {
        this.e = o0cVar;
        this.f = st5Var;
        this.g = st5Var2;
    }

    @Override // o0c
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // o0c
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        o0c o0cVar = this.e;
        return (!z || (obj2 = ((lh9) this.g).n.get(obj)) == null) ? o0cVar.b(obj) : o0cVar.b(obj2);
    }

    @Override // o0c
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // o0c
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // o0c
    public final l0c f(int i, l0c l0cVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, l0cVar, z);
        if (z) {
            Object obj = l0cVar.a;
            st5 st5Var = this.g;
            if (obj != null && (str2 = (String) st5Var.get(obj)) != null) {
                l0cVar.a = str2;
            }
            Object obj2 = l0cVar.b;
            if (obj2 != null && (str = (String) st5Var.get(obj2)) != null) {
                l0cVar.b = str;
            }
        }
        return l0cVar;
    }

    @Override // o0c
    public final int h() {
        return this.e.h();
    }

    @Override // o0c
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // o0c
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // o0c
    public final n0c m(int i, n0c n0cVar, long j) {
        String str;
        this.e.m(i, n0cVar, j);
        Object obj = n0cVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            n0cVar.a = str;
        }
        return n0cVar;
    }

    @Override // o0c
    public final int o() {
        return this.e.o();
    }
}
