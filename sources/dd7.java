// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class dd7 implements d3a {
    public final az4 a;
    public final bkc b;
    public final va4 c;

    public dd7(bkc bkcVar, va4 va4Var, az4 az4Var) {
        this.b = bkcVar;
        va4Var.getClass();
        this.c = va4Var;
        this.a = az4Var;
    }

    @Override // d3a
    public final az4 a() {
        az4 az4Var = this.a;
        return dt8.B(az4Var) ? az4Var.i() : ((yy4) az4Var.c(5)).b();
    }

    @Override // d3a
    public final void b(Object obj, Object obj2) {
        g3a.k(this.b, obj, obj2);
    }

    @Override // d3a
    public final void c(Object obj) {
        this.b.getClass();
        akc akcVar = ((az4) obj).unknownFields;
        if (akcVar.e) {
            akcVar.e = false;
        }
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // d3a
    public final boolean d(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // d3a
    public final boolean e(az4 az4Var, az4 az4Var2) {
        this.b.getClass();
        return az4Var.unknownFields.equals(az4Var2.unknownFields);
    }

    @Override // d3a
    public final int f(az4 az4Var) {
        this.b.getClass();
        return az4Var.unknownFields.hashCode();
    }

    @Override // d3a
    public final int g(az4 az4Var) {
        this.b.getClass();
        akc akcVar = az4Var.unknownFields;
        int i = akcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < akcVar.a; i3++) {
            int i4 = akcVar.b[i3] >>> 3;
            z61 z61Var = (z61) akcVar.c[i3];
            int h = jn2.h(i4) + jn2.g(2) + (jn2.g(1) << 1);
            int g = jn2.g(3);
            int size = z61Var.size();
            i2 += jn2.h(size) + size + g + h;
        }
        akcVar.d = i2;
        return i2;
    }

    @Override // d3a
    public final void h(Object obj, lg0 lg0Var, ua4 ua4Var) {
        this.b.getClass();
        bkc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // d3a
    public final void i(Object obj, yi9 yi9Var) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
