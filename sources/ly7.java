// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class ly7 implements w36 {
    public final w36 a;
    public final sha b;

    public ly7(w36 w36Var) {
        w36Var.getClass();
        this.a = w36Var;
        this.b = new sha(w36Var.d());
    }

    @Override // w36
    public final void b(k40 k40Var, Object obj) {
        if (obj != null) {
            k40Var.j(this.a, obj);
        } else {
            k40Var.g();
        }
    }

    @Override // w36
    public final Object c(cwf cwfVar) {
        if (cwfVar.i()) {
            return cwfVar.l(this.a);
        }
        return null;
    }

    @Override // w36
    public final rha d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && ly7.class == obj.getClass() && gy5.a(this.a, ((ly7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
