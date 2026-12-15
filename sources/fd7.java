// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class fd7 implements f3a {
    public final cz4 a;
    public final dkc b;
    public final va4 c;

    public fd7(dkc dkcVar, va4 va4Var, cz4 cz4Var) {
        this.b = dkcVar;
        va4Var.getClass();
        this.c = va4Var;
        this.a = cz4Var;
    }

    @Override // f3a
    public final cz4 a() {
        cz4 cz4Var = this.a;
        return ft8.B(cz4Var) ? cz4Var.i() : ((az4) cz4Var.c(5)).b();
    }

    @Override // f3a
    public final void b(Object obj, Object obj2) {
        i3a.k(this.b, obj, obj2);
    }

    @Override // f3a
    public final void c(Object obj) {
        this.b.getClass();
        ckc ckcVar = ((cz4) obj).unknownFields;
        if (ckcVar.e) {
            ckcVar.e = false;
        }
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // f3a
    public final boolean d(Object obj) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }

    @Override // f3a
    public final boolean e(cz4 cz4Var, cz4 cz4Var2) {
        this.b.getClass();
        return cz4Var.unknownFields.equals(cz4Var2.unknownFields);
    }

    @Override // f3a
    public final int f(cz4 cz4Var) {
        this.b.getClass();
        return cz4Var.unknownFields.hashCode();
    }

    @Override // f3a
    public final int g(cz4 cz4Var) {
        this.b.getClass();
        ckc ckcVar = cz4Var.unknownFields;
        int i = ckcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < ckcVar.a; i3++) {
            int i4 = ckcVar.b[i3] >>> 3;
            z61 z61Var = (z61) ckcVar.c[i3];
            int h = jn2.h(i4) + jn2.g(2) + (jn2.g(1) << 1);
            int g = jn2.g(3);
            int size = z61Var.size();
            i2 += jn2.h(size) + size + g + h;
        }
        ckcVar.d = i2;
        return i2;
    }

    @Override // f3a
    public final void h(Object obj, lg0 lg0Var, ua4 ua4Var) {
        this.b.getClass();
        dkc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // f3a
    public final void i(Object obj, aj9 aj9Var) {
        this.c.getClass();
        zu2.t(obj);
        throw null;
    }
}
