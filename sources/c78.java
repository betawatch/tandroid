// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class c78 extends b78 {
    public final /* synthetic */ d78 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c78(d78 d78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = d78Var;
    }

    @Override // b78
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ot3 ot3Var = launchActivity.y0;
        ot3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        ot3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override // b78
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ot3 ot3Var = launchActivity.y0;
        ot3Var.setScaleX(1.0f);
        ot3Var.setScaleY(1.0f);
    }
}
