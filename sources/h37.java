// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class h37 extends zye {
    public final zye e;
    public final nr5 f;
    public final nr5 g;

    public h37(zye zyeVar, nr5 nr5Var, nr5 nr5Var2) {
        this.e = zyeVar;
        this.f = nr5Var;
        this.g = nr5Var2;
    }

    @Override // zye
    public final int a(boolean z) {
        return this.e.a(z);
    }

    @Override // zye
    public final int b(Object obj) {
        Object obj2;
        boolean z = obj instanceof String;
        zye zyeVar = this.e;
        return (!z || (obj2 = ((vd9) this.g).n.get(obj)) == null) ? zyeVar.b(obj) : zyeVar.b(obj2);
    }

    @Override // zye
    public final int c(boolean z) {
        return this.e.c(z);
    }

    @Override // zye
    public final int e(int i, int i2, boolean z) {
        return this.e.e(i, i2, z);
    }

    @Override // zye
    public final wye f(int i, wye wyeVar, boolean z) {
        String str;
        String str2;
        this.e.f(i, wyeVar, z);
        if (z) {
            Object obj = wyeVar.a;
            nr5 nr5Var = this.g;
            if (obj != null && (str2 = (String) nr5Var.get(obj)) != null) {
                wyeVar.a = str2;
            }
            Object obj2 = wyeVar.b;
            if (obj2 != null && (str = (String) nr5Var.get(obj2)) != null) {
                wyeVar.b = str;
            }
        }
        return wyeVar;
    }

    @Override // zye
    public final int h() {
        return this.e.h();
    }

    @Override // zye
    public final int k(int i, int i2, boolean z) {
        return this.e.k(i, i2, z);
    }

    @Override // zye
    public final Object l(int i) {
        Object l = this.e.l(i);
        String str = (String) this.g.get(l);
        return str == null ? l : str;
    }

    @Override // zye
    public final yye m(int i, yye yyeVar, long j) {
        String str;
        this.e.m(i, yyeVar, j);
        Object obj = yyeVar.a;
        if (obj != null && (str = (String) this.f.get(obj)) != null) {
            yyeVar.a = str;
        }
        return yyeVar;
    }

    @Override // zye
    public final int o() {
        return this.e.o();
    }
}
