// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class cjc implements rz2 {
    public final cjc a;
    public final xa3 b;

    public cjc(cjc cjcVar, xa3 xa3Var) {
        this.a = cjcVar;
        this.b = xa3Var;
    }

    public final void a(xa3 xa3Var) {
        if (this.b == xa3Var) {
            bqb.d("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        cjc cjcVar = this.a;
        if (cjcVar != null) {
            cjcVar.a(xa3Var);
        }
    }

    @Override // tz2
    public final Object fold(Object obj, tv4 tv4Var) {
        return tv4Var.invoke(obj, this);
    }

    @Override // tz2
    public final rz2 get(sz2 sz2Var) {
        return xme.a(this, sz2Var);
    }

    @Override // rz2
    public final sz2 getKey() {
        return um7.d;
    }

    @Override // tz2
    public final tz2 minusKey(sz2 sz2Var) {
        return xme.b(this, sz2Var);
    }

    @Override // tz2
    public final tz2 plus(tz2 tz2Var) {
        return xme.c(this, tz2Var);
    }
}
