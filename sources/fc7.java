// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class fc7 extends nud {
    public final nud e;
    public final i06 f;
    public final i06 g;

    public fc7(nud nudVar, i06 i06Var, i06 i06Var2) {
        this.e = nudVar;
        this.f = i06Var;
        this.g = i06Var2;
    }

    @Override // nud
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // nud
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        nud nudVar = this.e;
        return (!z || (obj2 = ((tp9) this.g).n.get(obj)) == null) ? nudVar.b(obj) : nudVar.b(obj2);
    }

    @Override // nud
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // nud
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // nud
    public final kud f(int i, kud kudVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, kudVar, z);
        if (z) {
            Object obj = kudVar.a;
            i06 i06Var = this.g;
            if (obj != null && (str2 = (String) i06Var.get(obj)) != null) {
                kudVar.a = str2;
            }
            Object obj2 = kudVar.b;
            if (obj2 != null && (str = (String) i06Var.get(obj2)) != null) {
                kudVar.b = str;
            }
        }
        return kudVar;
    }

    @Override // nud
    public final int h() {
        return this.e.h();
    }

    @Override // nud
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // nud
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // nud
    public final mud m(int i, mud mudVar, long j) {
        String str;
        this.e.m(i, mudVar, j);
        Object obj = mudVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            mudVar.a = str;
        }
        return mudVar;
    }

    @Override // nud
    public final int o() {
        return this.e.o();
    }
}
