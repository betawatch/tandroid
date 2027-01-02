// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class at7 implements ry5 {
    public final ry5 a;
    public final v7a b;

    public at7(ry5 ry5Var) {
        ry5Var.getClass();
        this.a = ry5Var;
        this.b = new v7a(ry5Var.d());
    }

    @Override // ry5
    public final void b(x40 x40Var, Object obj) {
        if (obj != null) {
            x40Var.j(this.a, obj);
        } else {
            x40Var.g();
        }
    }

    @Override // ry5
    public final Object c(gti gtiVar) {
        if (gtiVar.i()) {
            return gtiVar.l(this.a);
        }
        return null;
    }

    @Override // ry5
    public final u7a d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && at7.class == obj.getClass() && mt5.a(this.a, ((at7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
