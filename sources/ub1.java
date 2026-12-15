// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
