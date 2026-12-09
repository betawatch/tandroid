// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class pfd implements xe0 {
    public final /* synthetic */ q55 a;

    public pfd(q55 q55Var) {
        this.a = q55Var;
    }

    @Override // xe0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        eh9 eh9Var = this.a.y;
        eh9Var.sendMessage(eh9Var.obtainMessage(1, valueOf));
    }
}
