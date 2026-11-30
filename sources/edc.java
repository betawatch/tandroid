// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class edc implements tx2 {
    public final edc a;
    public final x83 b;

    public edc(edc edcVar, x83 x83Var) {
        this.a = edcVar;
        this.b = x83Var;
    }

    public final void a(x83 x83Var) {
        if (this.b == x83Var) {
            wtb.i("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        edc edcVar = this.a;
        if (edcVar != null) {
            edcVar.a(x83Var);
        }
    }

    @Override // vx2
    public final Object fold(Object obj, ft4 ft4Var) {
        return ft4Var.invoke(obj, this);
    }

    @Override // vx2
    public final tx2 get(ux2 ux2Var) {
        return x1e.a(this, ux2Var);
    }

    @Override // tx2
    public final ux2 getKey() {
        return zh7.d;
    }

    @Override // vx2
    public final vx2 minusKey(ux2 ux2Var) {
        return x1e.b(this, ux2Var);
    }

    @Override // vx2
    public final vx2 plus(vx2 vx2Var) {
        return x1e.c(this, vx2Var);
    }
}
