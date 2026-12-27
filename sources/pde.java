// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class pde implements z13 {
    public final pde a;
    public final kd3 b;

    public pde(pde pdeVar, kd3 kd3Var) {
        this.a = pdeVar;
        this.b = kd3Var;
    }

    public final void a(kd3 kd3Var) {
        if (this.b == kd3Var) {
            ujd.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        pde pdeVar = this.a;
        if (pdeVar != null) {
            pdeVar.a(kd3Var);
        }
    }

    @Override // b23
    public final Object fold(Object obj, j15 j15Var) {
        return j15Var.invoke(obj, this);
    }

    @Override // b23
    public final z13 get(a23 a23Var) {
        return wkg.a(this, a23Var);
    }

    @Override // z13
    public final a23 getKey() {
        return m9h.e;
    }

    @Override // b23
    public final b23 minusKey(a23 a23Var) {
        return wkg.b(this, a23Var);
    }

    @Override // b23
    public final b23 plus(b23 b23Var) {
        return wkg.c(this, b23Var);
    }
}
