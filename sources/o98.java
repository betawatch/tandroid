// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class o98 extends n98 {
    public final /* synthetic */ p98 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o98(p98 p98Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = p98Var;
    }

    @Override // n98
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        gu3 gu3Var = launchActivity.y0;
        gu3Var.setScaleX(bm.V1(1.0f, 1.25f, f));
        gu3Var.setScaleY(bm.V1(1.0f, 1.25f, f));
    }

    @Override // n98
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.L1;
        if (launchActivity == null) {
            return;
        }
        gu3 gu3Var = launchActivity.y0;
        gu3Var.setScaleX(1.0f);
        gu3Var.setScaleY(1.0f);
    }
}
