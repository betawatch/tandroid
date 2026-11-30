// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class l28 extends k28 {
    public final /* synthetic */ m28 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l28(m28 m28Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = m28Var;
    }

    @Override // k28
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        qr3 qr3Var = launchActivity.y0;
        qr3Var.setScaleX(hl.S1(1.0f, 1.25f, f));
        qr3Var.setScaleY(hl.S1(1.0f, 1.25f, f));
    }

    @Override // k28
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        qr3 qr3Var = launchActivity.y0;
        qr3Var.setScaleX(1.0f);
        qr3Var.setScaleY(1.0f);
    }
}
