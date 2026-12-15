// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class r78 extends q78 {
    public final /* synthetic */ s78 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r78(s78 s78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = s78Var;
    }

    @Override // q78
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        au3 au3Var = launchActivity.y0;
        au3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        au3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override // q78
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        au3 au3Var = launchActivity.y0;
        au3Var.setScaleX(1.0f);
        au3Var.setScaleY(1.0f);
    }
}
