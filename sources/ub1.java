// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ub1 extends zb1 {
    public final /* synthetic */ vb1 i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub1(vb1 vb1Var, int i) {
        super(i);
        this.i0 = vb1Var;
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
