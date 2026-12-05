// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class fb7 implements w0a {
    public final by4 a;
    public final ihc b;
    public final x94 c;

    public fb7(ihc ihcVar, x94 x94Var, by4 by4Var) {
        this.b = ihcVar;
        x94Var.getClass();
        this.c = x94Var;
        this.a = by4Var;
    }

    @Override // w0a
    public final by4 a() {
        by4 by4Var = this.a;
        return xq8.A(by4Var) ? by4Var.i() : ((zx4) by4Var.c(5)).b();
    }

    @Override // w0a
    public final void b(Object obj, Object obj2) {
        z0a.k(this.b, obj, obj2);
    }

    @Override // w0a
    public final void c(Object obj) {
        this.b.getClass();
        hhc hhcVar = ((by4) obj).unknownFields;
        if (hhcVar.e) {
            hhcVar.e = false;
        }
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }

    @Override // w0a
    public final boolean d(Object obj) {
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }

    @Override // w0a
    public final boolean e(by4 by4Var, by4 by4Var2) {
        this.b.getClass();
        return by4Var.unknownFields.equals(by4Var2.unknownFields);
    }

    @Override // w0a
    public final int f(by4 by4Var) {
        this.b.getClass();
        return by4Var.unknownFields.hashCode();
    }

    @Override // w0a
    public final int g(by4 by4Var) {
        this.b.getClass();
        hhc hhcVar = by4Var.unknownFields;
        int i = hhcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < hhcVar.a; i3++) {
            int i4 = hhcVar.b[i3] >>> 3;
            m61 m61Var = (m61) hhcVar.c[i3];
            int h = om2.h(i4) + om2.g(2) + (om2.g(1) << 1);
            int g = om2.g(3);
            int size = m61Var.size();
            i2 += om2.h(size) + size + g + h;
        }
        hhcVar.d = i2;
        return i2;
    }

    @Override // w0a
    public final void h(Object obj, ag0 ag0Var, w94 w94Var) {
        this.b.getClass();
        ihc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // w0a
    public final void i(Object obj, p35 p35Var) {
        this.c.getClass();
        zt2.t(obj);
        throw null;
    }
}
