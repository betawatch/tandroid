// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class iy7 implements t36 {
    public final t36 a;
    public final pha b;

    public iy7(t36 t36Var) {
        t36Var.getClass();
        this.a = t36Var;
        this.b = new pha(t36Var.d());
    }

    @Override // t36
    public final void b(k40 k40Var, Object obj) {
        if (obj != null) {
            k40Var.j(this.a, obj);
        } else {
            k40Var.g();
        }
    }

    @Override // t36
    public final Object c(yvf yvfVar) {
        if (yvfVar.i()) {
            return yvfVar.l(this.a);
        }
        return null;
    }

    @Override // t36
    public final oha d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && iy7.class == obj.getClass() && dy5.a(this.a, ((iy7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
