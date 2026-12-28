// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class r5f implements fz2 {
    public final r5f a;
    public final oa3 b;

    public r5f(r5f r5fVar, oa3 oa3Var) {
        this.a = r5fVar;
        this.b = oa3Var;
    }

    public final void a(oa3 oa3Var) {
        if (this.b == oa3Var) {
            vce.b("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        r5f r5fVar = this.a;
        if (r5fVar != null) {
            r5fVar.a(oa3Var);
        }
    }

    @Override // hz2
    public final Object fold(Object obj, kx4 kx4Var) {
        return kx4Var.invoke(obj, this);
    }

    @Override // hz2
    public final fz2 get(gz2 gz2Var) {
        return wdh.a(this, gz2Var);
    }

    @Override // fz2
    public final gz2 getKey() {
        return k1i.e;
    }

    @Override // hz2
    public final hz2 minusKey(gz2 gz2Var) {
        return wdh.b(this, gz2Var);
    }

    @Override // hz2
    public final hz2 plus(hz2 hz2Var) {
        return wdh.c(this, hz2Var);
    }
}
