// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class hs7 implements dz5 {
    public final dz5 a;
    public final iba b;

    public hs7(dz5 dz5Var) {
        dz5Var.getClass();
        this.a = dz5Var;
        this.b = new iba(dz5Var.d());
    }

    @Override // dz5
    public final void b(c40 c40Var, Object obj) {
        if (obj != null) {
            c40Var.j(this.a, obj);
        } else {
            c40Var.g();
        }
    }

    @Override // dz5
    public final Object c(hof hofVar) {
        if (hofVar.i()) {
            return hofVar.l(this.a);
        }
        return null;
    }

    @Override // dz5
    public final hba d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && hs7.class == obj.getClass() && pt5.a(this.a, ((hs7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
