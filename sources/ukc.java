// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class ukc implements b03 {
    public final ukc a;
    public final jb3 b;

    public ukc(ukc ukcVar, jb3 jb3Var) {
        this.a = ukcVar;
        this.b = jb3Var;
    }

    public final void a(jb3 jb3Var) {
        if (this.b == jb3Var) {
            trb.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        ukc ukcVar = this.a;
        if (ukcVar != null) {
            ukcVar.a(jb3Var);
        }
    }

    @Override // d03
    public final Object fold(Object obj, hw4 hw4Var) {
        return hw4Var.invoke(obj, this);
    }

    @Override // d03
    public final b03 get(c03 c03Var) {
        return zoe.a(this, c03Var);
    }

    @Override // b03
    public final c03 getKey() {
        return in7.d;
    }

    @Override // d03
    public final d03 minusKey(c03 c03Var) {
        return zoe.b(this, c03Var);
    }

    @Override // d03
    public final d03 plus(d03 d03Var) {
        return zoe.c(this, d03Var);
    }
}
