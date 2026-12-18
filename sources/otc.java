// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class otc implements g13 {
    public final otc a;
    public final pc3 b;

    public otc(otc otcVar, pc3 pc3Var) {
        this.a = otcVar;
        this.b = pc3Var;
    }

    public final void a(pc3 pc3Var) {
        if (this.b == pc3Var) {
            wzb.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        otc otcVar = this.a;
        if (otcVar != null) {
            otcVar.a(pc3Var);
        }
    }

    @Override // i13
    public final Object fold(Object obj, l05 l05Var) {
        return l05Var.invoke(obj, this);
    }

    @Override // i13
    public final g13 get(h13 h13Var) {
        return f0f.a(this, h13Var);
    }

    @Override // g13
    public final h13 getKey() {
        return ipf.e;
    }

    @Override // i13
    public final i13 minusKey(h13 h13Var) {
        return f0f.b(this, h13Var);
    }

    @Override // i13
    public final i13 plus(i13 i13Var) {
        return f0f.c(this, i13Var);
    }
}
