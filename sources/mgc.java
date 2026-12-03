// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class mgc implements hz2 {
    public final mgc a;
    public final na3 b;

    public mgc(mgc mgcVar, na3 na3Var) {
        this.a = mgcVar;
        this.b = na3Var;
    }

    public final void a(na3 na3Var) {
        if (this.b == na3Var) {
            jnb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        mgc mgcVar = this.a;
        if (mgcVar != null) {
            mgcVar.a(na3Var);
        }
    }

    @Override // jz2
    public final Object fold(Object obj, zu4 zu4Var) {
        return zu4Var.invoke(obj, this);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return jke.a(this, iz2Var);
    }

    @Override // hz2
    public final iz2 getKey() {
        return wk7.d;
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        return jke.b(this, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return jke.c(this, jz2Var);
    }
}
