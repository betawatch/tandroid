// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class et7 implements lz5 {
    public final lz5 a;
    public final ica b;

    public et7(lz5 lz5Var) {
        lz5Var.getClass();
        this.a = lz5Var;
        this.b = new ica(lz5Var.d());
    }

    @Override // lz5
    public final void b(c30 c30Var, Object obj) {
        if (obj != null) {
            c30Var.j(this.a, obj);
        } else {
            c30Var.g();
        }
    }

    @Override // lz5
    public final Object c(npf npfVar) {
        if (npfVar.i()) {
            return npfVar.l(this.a);
        }
        return null;
    }

    @Override // lz5
    public final hca d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && et7.class == obj.getClass() && xt5.a(this.a, ((et7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
