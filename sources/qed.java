// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class qed implements ne0 {
    public final /* synthetic */ g45 a;

    public qed(g45 g45Var) {
        this.a = g45Var;
    }

    @Override // ne0
    public final void a(boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        qf9 qf9Var = this.a.y;
        qf9Var.sendMessage(qf9Var.obtainMessage(1, valueOf));
    }
}
