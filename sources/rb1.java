// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rb1 extends wb1 {
    public final /* synthetic */ sb1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb1(sb1 sb1Var, int i) {
        super(i);
        this.i0 = sb1Var;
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
