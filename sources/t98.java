// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t98 extends r98 {
    public final /* synthetic */ u98 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t98(u98 u98Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = u98Var;
    }

    @Override // r98
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vu3 vu3Var = launchActivity.B0;
        vu3Var.setScaleX(nm.V1(1.0f, 1.25f, f));
        vu3Var.setScaleY(nm.V1(1.0f, 1.25f, f));
    }

    @Override // r98
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vu3 vu3Var = launchActivity.B0;
        vu3Var.setScaleX(1.0f);
        vu3Var.setScaleY(1.0f);
    }
}
