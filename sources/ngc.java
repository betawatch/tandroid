// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ngc implements hz2 {
    public final ngc a;
    public final na3 b;

    public ngc(ngc ngcVar, na3 na3Var) {
        this.a = ngcVar;
        this.b = na3Var;
    }

    public final void a(na3 na3Var) {
        if (this.b == na3Var) {
            knb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        ngc ngcVar = this.a;
        if (ngcVar != null) {
            ngcVar.a(na3Var);
        }
    }

    @Override // jz2
    public final Object fold(Object obj, av4 av4Var) {
        return av4Var.invoke(obj, this);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return kke.a(this, iz2Var);
    }

    @Override // hz2
    public final iz2 getKey() {
        return xk7.d;
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        return kke.b(this, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return kke.c(this, jz2Var);
    }
}
