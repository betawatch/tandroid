// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class ei9 extends mx5 {
    public final nx5 e;

    public ei9(nx5 nx5Var) {
        this.e = nx5Var;
    }

    @Override // mx5
    public final boolean k() {
        return false;
    }

    @Override // mx5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof iq2;
        nx5 nx5Var = this.e;
        if (z) {
            nx5Var.resumeWith(e2f.a(((iq2) v).a));
        } else {
            nx5Var.resumeWith(sjd.a(v));
        }
    }
}
