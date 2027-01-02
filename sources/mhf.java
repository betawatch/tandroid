// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mhf implements sw2 {
    public final mhf a;
    public final w73 b;

    public mhf(mhf mhfVar, w73 w73Var) {
        this.a = mhfVar;
        this.b = w73Var;
    }

    public final void a(w73 w73Var) {
        if (this.b == w73Var) {
            fce.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        mhf mhfVar = this.a;
        if (mhfVar != null) {
            mhfVar.a(w73Var);
        }
    }

    @Override // uw2
    public final Object fold(Object obj, bt4 bt4Var) {
        return bt4Var.invoke(obj, this);
    }

    @Override // uw2
    public final sw2 get(tw2 tw2Var) {
        return lqh.a(this, tw2Var);
    }

    @Override // sw2
    public final tw2 getKey() {
        return kci.e;
    }

    @Override // uw2
    public final uw2 minusKey(tw2 tw2Var) {
        return lqh.b(this, tw2Var);
    }

    @Override // uw2
    public final uw2 plus(uw2 uw2Var) {
        return lqh.c(this, uw2Var);
    }
}
