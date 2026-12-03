// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class ta7 implements oz9 {
    public final rx4 a;
    public final sfc b;
    public final x94 c;

    public ta7(sfc sfcVar, x94 x94Var, rx4 rx4Var) {
        this.b = sfcVar;
        x94Var.getClass();
        this.c = x94Var;
        this.a = rx4Var;
    }

    @Override // oz9
    public final rx4 a() {
        rx4 rx4Var = this.a;
        return np8.A(rx4Var) ? rx4Var.i() : ((px4) rx4Var.c(5)).b();
    }

    @Override // oz9
    public final void b(Object obj, Object obj2) {
        rz9.k(this.b, obj, obj2);
    }

    @Override // oz9
    public final void c(Object obj) {
        this.b.getClass();
        rfc rfcVar = ((rx4) obj).unknownFields;
        if (rfcVar.e) {
            rfcVar.e = false;
        }
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override // oz9
    public final boolean d(Object obj) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }

    @Override // oz9
    public final boolean e(rx4 rx4Var, rx4 rx4Var2) {
        this.b.getClass();
        return rx4Var.unknownFields.equals(rx4Var2.unknownFields);
    }

    @Override // oz9
    public final int f(rx4 rx4Var) {
        this.b.getClass();
        return rx4Var.unknownFields.hashCode();
    }

    @Override // oz9
    public final int g(rx4 rx4Var) {
        this.b.getClass();
        rfc rfcVar = rx4Var.unknownFields;
        int i = rfcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < rfcVar.a; i3++) {
            int i4 = rfcVar.b[i3] >>> 3;
            l61 l61Var = (l61) rfcVar.c[i3];
            int h = om2.h(i4) + om2.g(2) + (om2.g(1) << 1);
            int g = om2.g(3);
            int size = l61Var.size();
            i2 += om2.h(size) + size + g + h;
        }
        rfcVar.d = i2;
        return i2;
    }

    @Override // oz9
    public final void h(Object obj, zf0 zf0Var, w94 w94Var) {
        this.b.getClass();
        sfc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // oz9
    public final void i(Object obj, uu2 uu2Var) {
        this.c.getClass();
        wt2.u(obj);
        throw null;
    }
}
