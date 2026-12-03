// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class ngc implements iz2 {
    public final ngc a;
    public final oa3 b;

    public ngc(ngc ngcVar, oa3 oa3Var) {
        this.a = ngcVar;
        this.b = oa3Var;
    }

    public final void a(oa3 oa3Var) {
        if (this.b == oa3Var) {
            knb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        ngc ngcVar = this.a;
        if (ngcVar != null) {
            ngcVar.a(oa3Var);
        }
    }

    @Override // kz2
    public final Object fold(Object obj, bv4 bv4Var) {
        return bv4Var.invoke(obj, this);
    }

    @Override // kz2
    public final iz2 get(jz2 jz2Var) {
        return jke.a(this, jz2Var);
    }

    @Override // iz2
    public final jz2 getKey() {
        return xk7.d;
    }

    @Override // kz2
    public final kz2 minusKey(jz2 jz2Var) {
        return jke.b(this, jz2Var);
    }

    @Override // kz2
    public final kz2 plus(kz2 kz2Var) {
        return jke.c(this, kz2Var);
    }
}
