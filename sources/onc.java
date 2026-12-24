// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class onc implements yz2 {
    public final onc a;
    public final eb3 b;

    public onc(onc oncVar, eb3 eb3Var) {
        this.a = oncVar;
        this.b = eb3Var;
    }

    public final void a(eb3 eb3Var) {
        if (this.b == eb3Var) {
            cub.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        onc oncVar = this.a;
        if (oncVar != null) {
            oncVar.a(eb3Var);
        }
    }

    @Override // a03
    public final Object fold(Object obj, ow4 ow4Var) {
        return ow4Var.invoke(obj, this);
    }

    @Override // a03
    public final yz2 get(zz2 zz2Var) {
        return yre.a(this, zz2Var);
    }

    @Override // yz2
    public final zz2 getKey() {
        return mo7.d;
    }

    @Override // a03
    public final a03 minusKey(zz2 zz2Var) {
        return yre.b(this, zz2Var);
    }

    @Override // a03
    public final a03 plus(a03 a03Var) {
        return yre.c(this, a03Var);
    }
}
