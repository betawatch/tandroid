// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ba7 implements yy9 {
    public final yw4 a;
    public final wec b;
    public final d94 c;

    public ba7(wec wecVar, d94 d94Var, yw4 yw4Var) {
        this.b = wecVar;
        d94Var.getClass();
        this.c = d94Var;
        this.a = yw4Var;
    }

    @Override // yy9
    public final yw4 a() {
        yw4 yw4Var = this.a;
        return yo8.A(yw4Var) ? yw4Var.i() : ((ww4) yw4Var.c(5)).b();
    }

    @Override // yy9
    public final void b(Object obj, Object obj2) {
        bz9.k(this.b, obj, obj2);
    }

    @Override // yy9
    public final void c(Object obj) {
        this.b.getClass();
        vec vecVar = ((yw4) obj).unknownFields;
        if (vecVar.e) {
            vecVar.e = false;
        }
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override // yy9
    public final boolean d(Object obj) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }

    @Override // yy9
    public final boolean e(yw4 yw4Var, yw4 yw4Var2) {
        this.b.getClass();
        return yw4Var.unknownFields.equals(yw4Var2.unknownFields);
    }

    @Override // yy9
    public final int f(yw4 yw4Var) {
        this.b.getClass();
        return yw4Var.unknownFields.hashCode();
    }

    @Override // yy9
    public final int g(yw4 yw4Var) {
        this.b.getClass();
        vec vecVar = yw4Var.unknownFields;
        int i = vecVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < vecVar.a; i3++) {
            int i4 = vecVar.b[i3] >>> 3;
            z51 z51Var = (z51) vecVar.c[i3];
            int h = am2.h(i4) + am2.g(2) + (am2.g(1) << 1);
            int g = am2.g(3);
            int size = z51Var.size();
            i2 += am2.h(size) + size + g + h;
        }
        vecVar.d = i2;
        return i2;
    }

    @Override // yy9
    public final void h(Object obj, mf0 mf0Var, c94 c94Var) {
        this.b.getClass();
        wec.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // yy9
    public final void i(Object obj, m25 m25Var) {
        this.c.getClass();
        et2.t(obj);
        throw null;
    }
}
