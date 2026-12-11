// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
