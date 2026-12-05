// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class hb1 extends mb1 {
    public final /* synthetic */ ib1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hb1(ib1 ib1Var, int i) {
        super(i);
        this.i0 = ib1Var;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void finishFragment() {
        setFinishing(true);
        this.i0.dismiss();
    }

    @Override // org.telegram.ui.ActionBar.e
    public final void removeSelfFromStack() {
        this.i0.dismiss();
    }
}
