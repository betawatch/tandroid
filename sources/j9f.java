// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class j9f implements hz2 {
    public final j9f a;
    public final pa3 b;

    public j9f(j9f j9fVar, pa3 pa3Var) {
        this.a = j9fVar;
        this.b = pa3Var;
    }

    public final void a(pa3 pa3Var) {
        if (this.b == pa3Var) {
            rfe.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        j9f j9fVar = this.a;
        if (j9fVar != null) {
            j9fVar.a(pa3Var);
        }
    }

    @Override // jz2
    public final Object fold(Object obj, lx4 lx4Var) {
        return lx4Var.invoke(obj, this);
    }

    @Override // jz2
    public final hz2 get(iz2 iz2Var) {
        return ghh.a(this, iz2Var);
    }

    @Override // hz2
    public final iz2 getKey() {
        return d5i.e;
    }

    @Override // jz2
    public final jz2 minusKey(iz2 iz2Var) {
        return ghh.b(this, iz2Var);
    }

    @Override // jz2
    public final jz2 plus(jz2 jz2Var) {
        return ghh.c(this, jz2Var);
    }
}
