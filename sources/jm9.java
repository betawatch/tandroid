// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class jm9 extends z06 {
    public final a16 e;

    public jm9(a16 a16Var) {
        this.e = a16Var;
    }

    @Override // z06
    public final boolean k() {
        return false;
    }

    @Override // z06
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof yr2;
        a16 a16Var = this.e;
        if (z) {
            a16Var.resumeWith(f7f.a(((yr2) v).a));
        } else {
            a16Var.resumeWith(jod.a(v));
        }
    }
}
