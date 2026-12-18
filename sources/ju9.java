// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ju9 extends d76 {
    public final e76 e;

    public ju9(e76 e76Var) {
        this.e = e76Var;
    }

    @Override // d76
    public final boolean k() {
        return false;
    }

    @Override // d76
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof ot2;
        e76 e76Var = this.e;
        if (z) {
            e76Var.resumeWith(wjf.a(((ot2) v).a));
        } else {
            e76Var.resumeWith(q0e.a(v));
        }
    }
}
