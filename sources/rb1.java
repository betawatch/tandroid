// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
