// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class tdf implements gg0 {
    public final /* synthetic */ bc5 a;

    public tdf(bc5 bc5Var) {
        this.a = bc5Var;
    }

    @Override // gg0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        lq9 lq9Var = this.a.y;
        lq9Var.sendMessage(lq9Var.obtainMessage(1, valueOf));
    }
}
