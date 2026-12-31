// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class nhf implements sx2 {
    public final nhf a;
    public final a93 b;

    public nhf(nhf nhfVar, a93 a93Var) {
        this.a = nhfVar;
        this.b = a93Var;
    }

    public final void a(a93 a93Var) {
        if (this.b == a93Var) {
            une.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        nhf nhfVar = this.a;
        if (nhfVar != null) {
            nhfVar.a(a93Var);
        }
    }

    @Override // ux2
    public final Object fold(Object obj, vu4 vu4Var) {
        return vu4Var.invoke(obj, this);
    }

    @Override // ux2
    public final sx2 get(tx2 tx2Var) {
        return rqh.a(this, tx2Var);
    }

    @Override // sx2
    public final tx2 getKey() {
        return qci.e;
    }

    @Override // ux2
    public final ux2 minusKey(tx2 tx2Var) {
        return rqh.b(this, tx2Var);
    }

    @Override // ux2
    public final ux2 plus(ux2 ux2Var) {
        return rqh.c(this, ux2Var);
    }
}
