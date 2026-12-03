// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class ua7 implements pz9 {
    public final sx4 a;
    public final tfc b;
    public final x94 c;

    public ua7(tfc tfcVar, x94 x94Var, sx4 sx4Var) {
        this.b = tfcVar;
        x94Var.getClass();
        this.c = x94Var;
        this.a = sx4Var;
    }

    @Override // pz9
    public final sx4 a() {
        sx4 sx4Var = this.a;
        return op8.A(sx4Var) ? sx4Var.i() : ((qx4) sx4Var.c(5)).b();
    }

    @Override // pz9
    public final void b(Object obj, Object obj2) {
        sz9.k(this.b, obj, obj2);
    }

    @Override // pz9
    public final void c(Object obj) {
        this.b.getClass();
        sfc sfcVar = ((sx4) obj).unknownFields;
        if (sfcVar.e) {
            sfcVar.e = false;
        }
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override // pz9
    public final boolean d(Object obj) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override // pz9
    public final boolean e(sx4 sx4Var, sx4 sx4Var2) {
        this.b.getClass();
        return sx4Var.unknownFields.equals(sx4Var2.unknownFields);
    }

    @Override // pz9
    public final int f(sx4 sx4Var) {
        this.b.getClass();
        return sx4Var.unknownFields.hashCode();
    }

    @Override // pz9
    public final int g(sx4 sx4Var) {
        this.b.getClass();
        sfc sfcVar = sx4Var.unknownFields;
        int i = sfcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sfcVar.a; i3++) {
            int i4 = sfcVar.b[i3] >>> 3;
            l61 l61Var = (l61) sfcVar.c[i3];
            int h = om2.h(i4) + om2.g(2) + (om2.g(1) << 1);
            int g = om2.g(3);
            int size = l61Var.size();
            i2 += om2.h(size) + size + g + h;
        }
        sfcVar.d = i2;
        return i2;
    }

    @Override // pz9
    public final void h(Object obj, zf0 zf0Var, w94 w94Var) {
        this.b.getClass();
        tfc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // pz9
    public final void i(Object obj, uu2 uu2Var) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }
}
