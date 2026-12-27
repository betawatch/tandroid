// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class ij7 implements cba {
    public final b45 a;
    public final tce b;
    public final bf4 c;

    public ij7(tce tceVar, bf4 bf4Var, b45 b45Var) {
        this.b = tceVar;
        bf4Var.getClass();
        this.c = bf4Var;
        this.a = b45Var;
    }

    @Override // cba
    public final b45 a() {
        b45 b45Var = this.a;
        return g09.B(b45Var) ? b45Var.i() : ((z35) b45Var.c(5)).b();
    }

    @Override // cba
    public final void b(Object obj, Object obj2) {
        fba.k(this.b, obj, obj2);
    }

    @Override // cba
    public final void c(Object obj) {
        this.b.getClass();
        sce sceVar = ((b45) obj).unknownFields;
        if (sceVar.e) {
            sceVar.e = false;
        }
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }

    @Override // cba
    public final boolean d(Object obj) {
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }

    @Override // cba
    public final boolean e(b45 b45Var, b45 b45Var2) {
        this.b.getClass();
        return b45Var.unknownFields.equals(b45Var2.unknownFields);
    }

    @Override // cba
    public final int f(b45 b45Var) {
        this.b.getClass();
        return b45Var.unknownFields.hashCode();
    }

    @Override // cba
    public final void g(Object obj, h3a h3aVar) {
        this.c.getClass();
        rw2.u(obj);
        throw null;
    }

    @Override // cba
    public final int h(b45 b45Var) {
        this.b.getClass();
        sce sceVar = b45Var.unknownFields;
        int i = sceVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < sceVar.a; i3++) {
            int i4 = sceVar.b[i3] >>> 3;
            j81 j81Var = (j81) sceVar.c[i3];
            int h = fp2.h(i4) + fp2.g(2) + (fp2.g(1) << 1);
            int g = fp2.g(3);
            int size = j81Var.size();
            i2 += fp2.h(size) + size + g + h;
        }
        sceVar.d = i2;
        return i2;
    }

    @Override // cba
    public final void i(Object obj, uh0 uh0Var, af4 af4Var) {
        this.b.getClass();
        tce.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
