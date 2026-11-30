// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class f18 extends e18 {
    public final /* synthetic */ g18 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f18(g18 g18Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = g18Var;
    }

    @Override // e18
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        nr3 nr3Var = launchActivity.y0;
        nr3Var.setScaleX(gl.S1(1.0f, 1.25f, f));
        nr3Var.setScaleY(gl.S1(1.0f, 1.25f, f));
    }

    @Override // e18
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        nr3 nr3Var = launchActivity.y0;
        nr3Var.setScaleX(1.0f);
        nr3Var.setScaleY(1.0f);
    }
}
