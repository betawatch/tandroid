// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class a97 implements wx9 {
    public final bw4 a;
    public final rdc b;
    public final h84 c;

    public a97(rdc rdcVar, h84 h84Var, bw4 bw4Var) {
        this.b = rdcVar;
        h84Var.getClass();
        this.c = h84Var;
        this.a = bw4Var;
    }

    @Override // wx9
    public final bw4 a() {
        bw4 bw4Var = this.a;
        return tn8.A(bw4Var) ? bw4Var.i() : ((zv4) bw4Var.c(5)).b();
    }

    @Override // wx9
    public final void b(Object obj, Object obj2) {
        zx9.k(this.b, obj, obj2);
    }

    @Override // wx9
    public final void c(Object obj) {
        this.b.getClass();
        qdc qdcVar = ((bw4) obj).unknownFields;
        if (qdcVar.e) {
            qdcVar.e = false;
        }
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override // wx9
    public final boolean d(Object obj) {
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override // wx9
    public final boolean e(bw4 bw4Var, bw4 bw4Var2) {
        this.b.getClass();
        return bw4Var.unknownFields.equals(bw4Var2.unknownFields);
    }

    @Override // wx9
    public final int f(bw4 bw4Var) {
        this.b.getClass();
        return bw4Var.unknownFields.hashCode();
    }

    @Override // wx9
    public final void g(Object obj, pdd pddVar) {
        this.c.getClass();
        ls2.t(obj);
        throw null;
    }

    @Override // wx9
    public final int h(bw4 bw4Var) {
        this.b.getClass();
        qdc qdcVar = bw4Var.unknownFields;
        int i = qdcVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < qdcVar.a; i3++) {
            int i4 = qdcVar.b[i3] >>> 3;
            o51 o51Var = (o51) qdcVar.c[i3];
            int h = hl2.h(i4) + hl2.g(2) + (hl2.g(1) << 1);
            int g = hl2.g(3);
            int size = o51Var.size();
            i2 += hl2.h(size) + size + g + h;
        }
        qdcVar.d = i2;
        return i2;
    }

    @Override // wx9
    public final void i(Object obj, cf0 cf0Var, g84 g84Var) {
        this.b.getClass();
        rdc.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
