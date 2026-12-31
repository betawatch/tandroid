// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class i58 extends g58 {
    public final /* synthetic */ j58 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i58(j58 j58Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = j58Var;
    }

    @Override // g58
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.B0;
        ft3Var.setScaleX(pm.V1(1.0f, 1.25f, f));
        ft3Var.setScaleY(pm.V1(1.0f, 1.25f, f));
    }

    @Override // g58
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        ft3 ft3Var = launchActivity.B0;
        ft3Var.setScaleX(1.0f);
        ft3Var.setScaleY(1.0f);
    }
}
