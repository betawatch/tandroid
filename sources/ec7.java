// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ec7 implements t1a {
    public final jy4 a;
    public final zhc b;
    public final ea4 c;

    public ec7(zhc zhcVar, ea4 ea4Var, jy4 jy4Var) {
        this.b = zhcVar;
        ea4Var.getClass();
        this.c = ea4Var;
        this.a = jy4Var;
    }

    @Override // t1a
    public final jy4 a() {
        jy4 jy4Var = this.a;
        return zr8.A(jy4Var) ? jy4Var.i() : ((hy4) jy4Var.c(5)).b();
    }

    @Override // t1a
    public final void b(Object obj, Object obj2) {
        w1a.k(this.b, obj, obj2);
    }

    @Override // t1a
    public final void c(Object obj) {
        this.b.getClass();
        yhc yhcVar = ((jy4) obj).unknownFields;
        if (yhcVar.e) {
            yhcVar.e = false;
        }
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    @Override // t1a
    public final boolean d(Object obj) {
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }

    @Override // t1a
    public final boolean e(jy4 jy4Var, jy4 jy4Var2) {
        this.b.getClass();
        return jy4Var.unknownFields.equals(jy4Var2.unknownFields);
    }

    @Override // t1a
    public final int f(jy4 jy4Var) {
        this.b.getClass();
        return jy4Var.unknownFields.hashCode();
    }

    @Override // t1a
    public final int g(jy4 jy4Var) {
        this.b.getClass();
        yhc yhcVar = jy4Var.unknownFields;
        int i = yhcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < yhcVar.a; i3++) {
            int i4 = yhcVar.b[i3] >>> 3;
            w61 w61Var = (w61) yhcVar.c[i3];
            int h = xm2.h(i4) + xm2.g(2) + (xm2.g(1) << 1);
            int g = xm2.g(3);
            int size = w61Var.size();
            i2 += xm2.h(size) + size + g + h;
        }
        yhcVar.d = i2;
        return i2;
    }

    @Override // t1a
    public final void h(Object obj, kg0 kg0Var, da4 da4Var) {
        this.b.getClass();
        zhc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // t1a
    public final void i(Object obj, a55 a55Var) {
        this.c.getClass();
        ku2.t(obj);
        throw null;
    }
}
