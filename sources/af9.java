// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class af9 extends zw5 {
    public final ax5 e;

    public af9(ax5 ax5Var) {
        this.e = ax5Var;
    }

    @Override // zw5
    public final boolean k() {
        return false;
    }

    @Override // zw5
    public final void l(Throwable th) {
        Object v = j().v();
        boolean z = v instanceof jp2;
        ax5 ax5Var = this.e;
        if (z) {
            ax5Var.resumeWith(d8i.a(((jp2) v).a));
        } else {
            ax5Var.resumeWith(yng.a(v));
        }
    }
}
