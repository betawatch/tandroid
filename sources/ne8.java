// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ne8 extends me8 {
    public final /* synthetic */ oe8 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne8(oe8 oe8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = oe8Var;
    }

    @Override // me8
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        tw3 tw3Var = launchActivity.B0;
        tw3Var.setScaleX(cm.U1(1.0f, 1.25f, f));
        tw3Var.setScaleY(cm.U1(1.0f, 1.25f, f));
    }

    @Override // me8
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        tw3 tw3Var = launchActivity.B0;
        tw3Var.setScaleX(1.0f);
        tw3Var.setScaleY(1.0f);
    }
}
