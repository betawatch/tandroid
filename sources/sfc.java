// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class sfc implements oy2 {
    public final sfc a;
    public final u93 b;

    public sfc(sfc sfcVar, u93 u93Var) {
        this.a = sfcVar;
        this.b = u93Var;
    }

    public final void a(u93 u93Var) {
        if (this.b == u93Var) {
            rmb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        sfc sfcVar = this.a;
        if (sfcVar != null) {
            sfcVar.a(u93Var);
        }
    }

    @Override // qy2
    public final Object fold(Object obj, gu4 gu4Var) {
        return gu4Var.invoke(obj, this);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        return lje.a(this, py2Var);
    }

    @Override // oy2
    public final py2 getKey() {
        return dk7.d;
    }

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        return lje.b(this, py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return lje.c(this, qy2Var);
    }
}
