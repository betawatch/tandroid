// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class cd7 implements c3a {
    public final zy4 a;
    public final zjc b;
    public final ua4 c;

    public cd7(zjc zjcVar, ua4 ua4Var, zy4 zy4Var) {
        this.b = zjcVar;
        ua4Var.getClass();
        this.c = ua4Var;
        this.a = zy4Var;
    }

    @Override // c3a
    public final zy4 a() {
        zy4 zy4Var = this.a;
        return ct8.B(zy4Var) ? zy4Var.i() : ((xy4) zy4Var.c(5)).b();
    }

    @Override // c3a
    public final void b(Object obj, Object obj2) {
        f3a.k(this.b, obj, obj2);
    }

    @Override // c3a
    public final void c(Object obj) {
        this.b.getClass();
        yjc yjcVar = ((zy4) obj).unknownFields;
        if (yjcVar.e) {
            yjcVar.e = false;
        }
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // c3a
    public final boolean d(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // c3a
    public final boolean e(zy4 zy4Var, zy4 zy4Var2) {
        this.b.getClass();
        return zy4Var.unknownFields.equals(zy4Var2.unknownFields);
    }

    @Override // c3a
    public final int f(zy4 zy4Var) {
        this.b.getClass();
        return zy4Var.unknownFields.hashCode();
    }

    @Override // c3a
    public final int g(zy4 zy4Var) {
        this.b.getClass();
        yjc yjcVar = zy4Var.unknownFields;
        int i = yjcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < yjcVar.a; i3++) {
            int i4 = yjcVar.b[i3] >>> 3;
            z61 z61Var = (z61) yjcVar.c[i3];
            int h = jn2.h(i4) + jn2.g(2) + (jn2.g(1) << 1);
            int g = jn2.g(3);
            int size = z61Var.size();
            i2 += jn2.h(size) + size + g + h;
        }
        yjcVar.d = i2;
        return i2;
    }

    @Override // c3a
    public final void h(Object obj, lg0 lg0Var, ta4 ta4Var) {
        this.b.getClass();
        zjc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // c3a
    public final void i(Object obj, xi9 xi9Var) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
