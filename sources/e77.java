// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class e77 extends dqe {
    public final dqe e;
    public final wu5 f;
    public final wu5 g;

    public e77(dqe dqeVar, wu5 wu5Var, wu5 wu5Var2) {
        this.e = dqeVar;
        this.f = wu5Var;
        this.g = wu5Var2;
    }

    @Override // dqe
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // dqe
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        dqe dqeVar = this.e;
        return (!z || (obj2 = ((fj9) this.g).n.get(obj)) == null) ? dqeVar.b(obj) : dqeVar.b(obj2);
    }

    @Override // dqe
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // dqe
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // dqe
    public final aqe f(int i, aqe aqeVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, aqeVar, z);
        if (z) {
            Object obj = aqeVar.a;
            wu5 wu5Var = this.g;
            if (obj != null && (str2 = (String) wu5Var.get(obj)) != null) {
                aqeVar.a = str2;
            }
            Object obj2 = aqeVar.b;
            if (obj2 != null && (str = (String) wu5Var.get(obj2)) != null) {
                aqeVar.b = str;
            }
        }
        return aqeVar;
    }

    @Override // dqe
    public final int h() {
        return this.e.h();
    }

    @Override // dqe
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // dqe
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // dqe
    public final cqe m(int i, cqe cqeVar, long j) {
        String str;
        this.e.m(i, cqeVar, j);
        Object obj = cqeVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            cqeVar.a = str;
        }
        return cqeVar;
    }

    @Override // dqe
    public final int o() {
        return this.e.o();
    }
}
