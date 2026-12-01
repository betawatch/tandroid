// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class qfc implements oy2 {
    public final qfc a;
    public final u93 b;

    public qfc(qfc qfcVar, u93 u93Var) {
        this.a = qfcVar;
        this.b = u93Var;
    }

    public final void a(u93 u93Var) {
        if (this.b == u93Var) {
            qmb.g("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        qfc qfcVar = this.a;
        if (qfcVar != null) {
            qfcVar.a(u93Var);
        }
    }

    @Override // qy2
    public final Object fold(Object obj, hu4 hu4Var) {
        return hu4Var.invoke(obj, this);
    }

    @Override // qy2
    public final oy2 get(py2 py2Var) {
        return kje.a(this, py2Var);
    }

    @Override // oy2
    public final py2 getKey() {
        return dk7.d;
    }

    @Override // qy2
    public final qy2 minusKey(py2 py2Var) {
        return kje.b(this, py2Var);
    }

    @Override // qy2
    public final qy2 plus(qy2 qy2Var) {
        return kje.c(this, qy2Var);
    }
}
