// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class r68 extends q68 {
    public final /* synthetic */ s68 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r68(s68 s68Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = s68Var;
    }

    @Override // q68
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        mt3 mt3Var = launchActivity.y0;
        mt3Var.setScaleX(am.U1(1.0f, 1.25f, f));
        mt3Var.setScaleY(am.U1(1.0f, 1.25f, f));
    }

    @Override // q68
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        mt3 mt3Var = launchActivity.y0;
        mt3Var.setScaleX(1.0f);
        mt3Var.setScaleY(1.0f);
    }
}
