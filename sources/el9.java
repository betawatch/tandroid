// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class el9 extends qz5 {
    public final rz5 e;

    public el9(rz5 rz5Var) {
        this.e = rz5Var;
    }

    @Override // qz5
    public final boolean k() {
        return false;
    }

    @Override // qz5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof pr2;
        rz5 rz5Var = this.e;
        if (z) {
            rz5Var.resumeWith(e6f.a(((pr2) v).a));
        } else {
            rz5Var.resumeWith(lnd.a(v));
        }
    }
}
