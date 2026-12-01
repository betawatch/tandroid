// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class p38 extends o38 {
    public final /* synthetic */ q38 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p38(q38 q38Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = q38Var;
    }

    @Override // o38
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ls3 ls3Var = launchActivity.y0;
        ls3Var.setScaleX(gl.S1(1.0f, 1.25f, f));
        ls3Var.setScaleY(gl.S1(1.0f, 1.25f, f));
    }

    @Override // o38
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ls3 ls3Var = launchActivity.y0;
        ls3Var.setScaleX(1.0f);
        ls3Var.setScaleY(1.0f);
    }
}
