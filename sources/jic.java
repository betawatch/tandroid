// default package

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class jic implements mz2 {
    public final jic a;
    public final sa3 b;

    public jic(jic jicVar, sa3 sa3Var) {
        this.a = jicVar;
        this.b = sa3Var;
    }

    public final void a(sa3 sa3Var) {
        if (this.b == sa3Var) {
            fpb.c("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        jic jicVar = this.a;
        if (jicVar != null) {
            jicVar.a(sa3Var);
        }
    }

    @Override // oz2
    public final Object fold(Object obj, ov4 ov4Var) {
        return ov4Var.invoke(obj, this);
    }

    @Override // oz2
    public final mz2 get(nz2 nz2Var) {
        return eme.a(this, nz2Var);
    }

    @Override // mz2
    public final nz2 getKey() {
        return ol7.d;
    }

    @Override // oz2
    public final oz2 minusKey(nz2 nz2Var) {
        return eme.b(this, nz2Var);
    }

    @Override // oz2
    public final oz2 plus(oz2 oz2Var) {
        return eme.c(this, oz2Var);
    }
}
