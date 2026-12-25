// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class bf8 extends af8 {
    public final /* synthetic */ cf8 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf8(cf8 cf8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = cf8Var;
    }

    @Override // af8
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        zx3 zx3Var = launchActivity.B0;
        zx3Var.setScaleX(cn.V1(1.0f, 1.25f, f));
        zx3Var.setScaleY(cn.V1(1.0f, 1.25f, f));
    }

    @Override // af8
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        zx3 zx3Var = launchActivity.B0;
        zx3Var.setScaleX(1.0f);
        zx3Var.setScaleY(1.0f);
    }
}
