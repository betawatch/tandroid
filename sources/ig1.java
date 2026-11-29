// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ig1 extends m8 {
    public final /* synthetic */ wg1 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig1(wg1 wg1Var, hg1 hg1Var) {
        super(hg1Var, -2, -2);
        this.o = wg1Var;
    }

    @Override // m8, android.widget.PopupWindow
    public final void dismiss() {
        d(true);
        wg1 wg1Var = this.o;
        if (wg1Var.H0 != this) {
            return;
        }
        v31.e();
        wg1Var.H0 = null;
    }
}
