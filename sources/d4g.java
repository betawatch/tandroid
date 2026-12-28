// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class d4g implements nf0 {
    public final /* synthetic */ z75 a;

    public d4g(z75 z75Var) {
        this.a = z75Var;
    }

    @Override // nf0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        gh9 gh9Var = this.a.y;
        gh9Var.sendMessage(gh9Var.obtainMessage(1, valueOf));
    }
}
