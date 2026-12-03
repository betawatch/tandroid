// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class e48 extends d48 {
    public final /* synthetic */ f48 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e48(f48 f48Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = f48Var;
    }

    @Override // d48
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        et3 et3Var = launchActivity.y0;
        et3Var.setScaleX(ol.S1(1.0f, 1.25f, f));
        et3Var.setScaleY(ol.S1(1.0f, 1.25f, f));
    }

    @Override // d48
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        et3 et3Var = launchActivity.y0;
        et3Var.setScaleX(1.0f);
        et3Var.setScaleY(1.0f);
    }
}
