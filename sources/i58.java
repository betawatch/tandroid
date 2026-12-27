// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class i58 implements y96 {
    public final y96 a;
    public final zpa b;

    public i58(y96 y96Var) {
        y96Var.getClass();
        this.a = y96Var;
        this.b = new zpa(y96Var.d());
    }

    @Override // y96
    public final void b(s50 s50Var, Object obj) {
        if (obj != null) {
            s50Var.j(this.a, obj);
        } else {
            s50Var.g();
        }
    }

    @Override // y96
    public final Object c(mqh mqhVar) {
        if (mqhVar.i()) {
            return mqhVar.l(this.a);
        }
        return null;
    }

    @Override // y96
    public final ypa d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && i58.class == obj.getClass() && g46.a(this.a, ((i58) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
