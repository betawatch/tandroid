// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
        et3 et3Var = launchActivity.y0;
        et3Var.setScaleX(ol.S1(1.0f, 1.25f, f));
        et3Var.setScaleY(ol.S1(1.0f, 1.25f, f));
    }

    @Override // e48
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
