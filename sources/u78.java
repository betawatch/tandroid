// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class u78 extends t78 {
    public final /* synthetic */ v78 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u78(v78 v78Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = v78Var;
    }

    @Override // t78
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        cu3 cu3Var = launchActivity.y0;
        cu3Var.setScaleX(bm.U1(1.0f, 1.25f, f));
        cu3Var.setScaleY(bm.U1(1.0f, 1.25f, f));
    }

    @Override // t78
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null) {
            return;
        }
        cu3 cu3Var = launchActivity.y0;
        cu3Var.setScaleX(1.0f);
        cu3Var.setScaleY(1.0f);
    }
}
