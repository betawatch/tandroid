// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class qc7 implements c2a {
    public final ly4 a;
    public final jic b;
    public final fa4 c;

    public qc7(jic jicVar, fa4 fa4Var, ly4 ly4Var) {
        this.b = jicVar;
        fa4Var.getClass();
        this.c = fa4Var;
        this.a = ly4Var;
    }

    @Override // c2a
    public final ly4 a() {
        ly4 ly4Var = this.a;
        return js8.A(ly4Var) ? ly4Var.i() : ((jy4) ly4Var.c(5)).b();
    }

    @Override // c2a
    public final void b(Object obj, Object obj2) {
        f2a.k(this.b, obj, obj2);
    }

    @Override // c2a
    public final void c(Object obj) {
        this.b.getClass();
        iic iicVar = ((ly4) obj).unknownFields;
        if (iicVar.e) {
            iicVar.e = false;
        }
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override // c2a
    public final boolean d(Object obj) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override // c2a
    public final boolean e(ly4 ly4Var, ly4 ly4Var2) {
        this.b.getClass();
        return ly4Var.unknownFields.equals(ly4Var2.unknownFields);
    }

    @Override // c2a
    public final int f(ly4 ly4Var) {
        this.b.getClass();
        return ly4Var.unknownFields.hashCode();
    }

    @Override // c2a
    public final void g(Object obj, xu9 xu9Var) {
        this.c.getClass();
        lu2.t(obj);
        throw null;
    }

    @Override // c2a
    public final int h(ly4 ly4Var) {
        this.b.getClass();
        iic iicVar = ly4Var.unknownFields;
        int i = iicVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < iicVar.a; i3++) {
            int i4 = iicVar.b[i3] >>> 3;
            w61 w61Var = (w61) iicVar.c[i3];
            int h = xm2.h(i4) + xm2.g(2) + (xm2.g(1) << 1);
            int g = xm2.g(3);
            int size = w61Var.size();
            i2 += xm2.h(size) + size + g + h;
        }
        iicVar.d = i2;
        return i2;
    }

    @Override // c2a
    public final void i(Object obj, kg0 kg0Var, ea4 ea4Var) {
        this.b.getClass();
        jic.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
