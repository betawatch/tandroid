// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class f48 extends e48 {
    public final /* synthetic */ g48 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f48(g48 g48Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = g48Var;
    }

    @Override // e48
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.y0;
        ft3Var.setScaleX(pl.T1(1.0f, 1.25f, f));
        ft3Var.setScaleY(pl.T1(1.0f, 1.25f, f));
    }

    @Override // e48
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.y0;
        ft3Var.setScaleX(1.0f);
        ft3Var.setScaleY(1.0f);
    }
}
