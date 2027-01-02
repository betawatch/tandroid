// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class i77 implements yt9 {
    public final sv4 a;
    public final rgf b;
    public final v74 c;

    public i77(rgf rgfVar, v74 v74Var, sv4 sv4Var) {
        this.b = rgfVar;
        v74Var.getClass();
        this.c = v74Var;
        this.a = sv4Var;
    }

    @Override // yt9
    public final sv4 a() {
        sv4 sv4Var = this.a;
        return qm8.B(sv4Var) ? sv4Var.i() : ((qv4) sv4Var.c(5)).b();
    }

    @Override // yt9
    public final void b(Object obj, Object obj2) {
        bu9.k(this.b, obj, obj2);
    }

    @Override // yt9
    public final void c(Object obj) {
        this.b.getClass();
        qgf qgfVar = ((sv4) obj).unknownFields;
        if (qgfVar.e) {
            qgfVar.e = false;
        }
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }

    @Override // yt9
    public final boolean d(Object obj) {
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }

    @Override // yt9
    public final boolean e(sv4 sv4Var, sv4 sv4Var2) {
        this.b.getClass();
        return sv4Var.unknownFields.equals(sv4Var2.unknownFields);
    }

    @Override // yt9
    public final int f(sv4 sv4Var) {
        this.b.getClass();
        return sv4Var.unknownFields.hashCode();
    }

    @Override // yt9
    public final void g(Object obj, yhg yhgVar) {
        this.c.getClass();
        sr2.t(obj);
        throw null;
    }

    @Override // yt9
    public final int h(sv4 sv4Var) {
        this.b.getClass();
        qgf qgfVar = sv4Var.unknownFields;
        int i = qgfVar.d;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < qgfVar.a; i3++) {
            int i4 = qgfVar.b[i3] >>> 3;
            p61 p61Var = (p61) qgfVar.c[i3];
            int h = jk2.h(i4) + jk2.g(2) + (jk2.g(1) << 1);
            int g = jk2.g(3);
            int size = p61Var.size();
            i2 += jk2.h(size) + size + g + h;
        }
        qgfVar.d = i2;
        return i2;
    }

    @Override // yt9
    public final void i(Object obj, ug0 ug0Var, u74 u74Var) {
        this.b.getClass();
        rgf.a(obj);
        this.c.getClass();
        obj.getClass();
        throw new ClassCastException();
    }
}
