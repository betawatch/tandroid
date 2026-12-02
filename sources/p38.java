// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
        ks3 ks3Var = launchActivity.y0;
        ks3Var.setScaleX(gl.S1(1.0f, 1.25f, f));
        ks3Var.setScaleY(gl.S1(1.0f, 1.25f, f));
    }

    @Override // o38
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null) {
            return;
        }
        ks3 ks3Var = launchActivity.y0;
        ks3Var.setScaleX(1.0f);
        ks3Var.setScaleY(1.0f);
    }
}
