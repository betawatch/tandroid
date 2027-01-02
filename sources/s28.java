// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class s28 extends q28 {
    public final /* synthetic */ t28 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s28(t28 t28Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = t28Var;
    }

    @Override // q28
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vr3 vr3Var = launchActivity.B0;
        vr3Var.setScaleX(pm.V1(1.0f, 1.25f, f));
        vr3Var.setScaleY(pm.V1(1.0f, 1.25f, f));
    }

    @Override // q28
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null) {
            return;
        }
        vr3 vr3Var = launchActivity.B0;
        vr3Var.setScaleX(1.0f);
        vr3Var.setScaleY(1.0f);
    }
}
