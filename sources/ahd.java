// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class ahd implements ye0 {
    public final /* synthetic */ g65 a;

    public ahd(g65 g65Var) {
        this.a = g65Var;
    }

    @Override // ye0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        xh9 xh9Var = this.a.y;
        xh9Var.sendMessage(xh9Var.obtainMessage(1, valueOf));
    }
}
