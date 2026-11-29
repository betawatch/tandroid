// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class p18 extends o18 {
    public final /* synthetic */ q18 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p18(q18 q18Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = q18Var;
    }

    @Override // o18
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ls3 ls3Var = launchActivity.y0;
        ls3Var.setScaleX(hm.R1(1.0f, 1.25f, f));
        ls3Var.setScaleY(hm.R1(1.0f, 1.25f, f));
    }

    @Override // o18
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
