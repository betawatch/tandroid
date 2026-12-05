// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class o58 extends n58 {
    public final /* synthetic */ p58 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o58(p58 p58Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = p58Var;
    }

    @Override // n58
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        gt3 gt3Var = launchActivity.y0;
        gt3Var.setScaleX(pl.T1(1.0f, 1.25f, f));
        gt3Var.setScaleY(pl.T1(1.0f, 1.25f, f));
    }

    @Override // n58
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        gt3 gt3Var = launchActivity.y0;
        gt3Var.setScaleX(1.0f);
        gt3Var.setScaleY(1.0f);
    }
}
