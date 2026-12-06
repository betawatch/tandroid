// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class lb7 implements h1a {
    public final hy4 a;
    public final phc b;
    public final ba4 c;

    public lb7(phc phcVar, ba4 ba4Var, hy4 hy4Var) {
        this.b = phcVar;
        ba4Var.getClass();
        this.c = ba4Var;
        this.a = hy4Var;
    }

    @Override // h1a
    public final hy4 a() {
        hy4 hy4Var = this.a;
        return er8.A(hy4Var) ? hy4Var.i() : ((fy4) hy4Var.c(5)).b();
    }

    @Override // h1a
    public final void b(Object obj, Object obj2) {
        k1a.k(this.b, obj, obj2);
    }

    @Override // h1a
    public final void c(Object obj) {
        this.b.getClass();
        ohc ohcVar = ((hy4) obj).unknownFields;
        if (ohcVar.e) {
            ohcVar.e = false;
        }
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override // h1a
    public final boolean d(Object obj) {
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override // h1a
    public final boolean e(hy4 hy4Var, hy4 hy4Var2) {
        this.b.getClass();
        return hy4Var.unknownFields.equals(hy4Var2.unknownFields);
    }

    @Override // h1a
    public final int f(hy4 hy4Var) {
        this.b.getClass();
        return hy4Var.unknownFields.hashCode();
    }

    @Override // h1a
    public final void g(Object obj, bu9 bu9Var) {
        this.c.getClass();
        gu2.t(obj);
        throw null;
    }

    @Override // h1a
    public final int h(hy4 hy4Var) {
        this.b.getClass();
        ohc ohcVar = hy4Var.unknownFields;
        int i = ohcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ohcVar.a; i3++) {
            int i4 = ohcVar.b[i3] >>> 3;
            r61 r61Var = (r61) ohcVar.c[i3];
            int h = sm2.h(i4) + sm2.g(2) + (sm2.g(1) << 1);
            int g = sm2.g(3);
            int size = r61Var.size();
            i2 += sm2.h(size) + size + g + h;
        }
        ohcVar.d = i2;
        return i2;
    }

    @Override // h1a
    public final void i(Object obj, fg0 fg0Var, aa4 aa4Var) {
        this.b.getClass();
        phc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
