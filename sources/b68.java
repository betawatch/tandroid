// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class b68 implements ia6 {
    public final ia6 a;
    public final gra b;

    public b68(ia6 ia6Var) {
        ia6Var.getClass();
        this.a = ia6Var;
        this.b = new gra(ia6Var.d());
    }

    @Override // ia6
    public final void b(u50 u50Var, Object obj) {
        if (obj != null) {
            u50Var.j(this.a, obj);
        } else {
            u50Var.g();
        }
    }

    @Override // ia6
    public final Object c(u8g u8gVar) {
        if (u8gVar.i()) {
            return u8gVar.l(this.a);
        }
        return null;
    }

    @Override // ia6
    public final fra d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && b68.class == obj.getClass() && q46.a(this.a, ((b68) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
