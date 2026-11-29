// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class s87 implements yw9 {
    public final bw4 a;
    public final vcc b;
    public final z84 c;

    public s87(vcc vccVar, z84 z84Var, bw4 bw4Var) {
        this.b = vccVar;
        z84Var.getClass();
        this.c = z84Var;
        this.a = bw4Var;
    }

    @Override // yw9
    public final bw4 a() {
        bw4 bw4Var = this.a;
        return um8.A(bw4Var) ? bw4Var.i() : ((zv4) bw4Var.c(5)).b();
    }

    @Override // yw9
    public final void b(Object obj, Object obj2) {
        bx9.k(this.b, obj, obj2);
    }

    @Override // yw9
    public final void c(Object obj) {
        this.b.getClass();
        ucc uccVar = ((bw4) obj).unknownFields;
        if (uccVar.e) {
            uccVar.e = false;
        }
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override // yw9
    public final boolean d(Object obj) {
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override // yw9
    public final boolean e(bw4 bw4Var, bw4 bw4Var2) {
        this.b.getClass();
        return bw4Var.unknownFields.equals(bw4Var2.unknownFields);
    }

    @Override // yw9
    public final int f(bw4 bw4Var) {
        this.b.getClass();
        return bw4Var.unknownFields.hashCode();
    }

    @Override // yw9
    public final void g(Object obj, jcd jcdVar) {
        this.c.getClass();
        ht2.u(obj);
        throw null;
    }

    @Override // yw9
    public final int h(bw4 bw4Var) {
        this.b.getClass();
        ucc uccVar = bw4Var.unknownFields;
        int i = uccVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < uccVar.a; i3++) {
            int i4 = uccVar.b[i3] >>> 3;
            n61 n61Var = (n61) uccVar.c[i3];
            int h = em2.h(i4) + em2.g(2) + (em2.g(1) << 1);
            int g = em2.g(3);
            int size = n61Var.size();
            i2 += em2.h(size) + size + g + h;
        }
        uccVar.d = i2;
        return i2;
    }

    @Override // yw9
    public final void i(Object obj, cg0 cg0Var, y84 y84Var) {
        this.b.getClass();
        vcc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
