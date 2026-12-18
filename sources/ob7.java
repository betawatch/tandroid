// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ob7 extends uac {
    public final uac e;
    public final lz5 f;
    public final lz5 g;

    public ob7(uac uacVar, lz5 lz5Var, lz5 lz5Var2) {
        this.e = uacVar;
        this.f = lz5Var;
        this.g = lz5Var2;
    }

    @Override // uac
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // uac
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        uac uacVar = this.e;
        return (!z || (obj2 = ((gp9) this.g).n.get(obj)) == null) ? uacVar.b(obj) : uacVar.b(obj2);
    }

    @Override // uac
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // uac
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // uac
    public final rac f(int i, rac racVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, racVar, z);
        if (z) {
            Object obj = racVar.a;
            lz5 lz5Var = this.g;
            if (obj != null && (str2 = (String) lz5Var.get(obj)) != null) {
                racVar.a = str2;
            }
            Object obj2 = racVar.b;
            if (obj2 != null && (str = (String) lz5Var.get(obj2)) != null) {
                racVar.b = str;
            }
        }
        return racVar;
    }

    @Override // uac
    public final int h() {
        return this.e.h();
    }

    @Override // uac
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // uac
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // uac
    public final tac m(int i, tac tacVar, long j) {
        String str;
        this.e.m(i, tacVar, j);
        Object obj = tacVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            tacVar.a = str;
        }
        return tacVar;
    }

    @Override // uac
    public final int o() {
        return this.e.o();
    }
}
