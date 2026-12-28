// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class b88 extends a88 {
    public final /* synthetic */ c88 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b88(c88 c88Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = c88Var;
    }

    @Override // a88
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        uu3 uu3Var = launchActivity.B0;
        uu3Var.setScaleX(nm.V1(1.0f, 1.25f, f));
        uu3Var.setScaleY(nm.V1(1.0f, 1.25f, f));
    }

    @Override // a88
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        uu3 uu3Var = launchActivity.B0;
        uu3Var.setScaleX(1.0f);
        uu3Var.setScaleY(1.0f);
    }
}
