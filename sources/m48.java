// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m48 implements a96 {
    public final a96 a;
    public final ppa b;

    public m48(a96 a96Var) {
        a96Var.getClass();
        this.a = a96Var;
        this.b = new ppa(a96Var.d());
    }

    @Override // a96
    public final void b(u40 u40Var, Object obj) {
        if (obj != null) {
            u40Var.j(this.a, obj);
        } else {
            u40Var.g();
        }
    }

    @Override // a96
    public final Object c(i6g i6gVar) {
        if (i6gVar.i()) {
            return i6gVar.l(this.a);
        }
        return null;
    }

    @Override // a96
    public final opa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && m48.class == obj.getClass() && j36.a(this.a, ((m48) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
