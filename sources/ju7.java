// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class ju7 implements i06 {
    public final i06 a;
    public final nda b;

    public ju7(i06 i06Var) {
        i06Var.getClass();
        this.a = i06Var;
        this.b = new nda(i06Var.d());
    }

    @Override // i06
    public final void b(m30 m30Var, Object obj) {
        if (obj != null) {
            m30Var.j(this.a, obj);
        } else {
            m30Var.g();
        }
    }

    @Override // i06
    public final Object c(qqf qqfVar) {
        if (qqfVar.i()) {
            return qqfVar.l(this.a);
        }
        return null;
    }

    @Override // i06
    public final mda d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ju7.class == obj.getClass() && uu5.a(this.a, ((ju7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
