// default package

import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class bg8 extends ag8 {
    public final /* synthetic */ cg8 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bg8(cg8 cg8Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.n0 = cg8Var;
    }

    @Override // ag8
    public final void h(float f) {
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity == null) {
            return;
        }
        by3 by3Var = launchActivity.B0;
        by3Var.setScaleX(cn.V1(1.0f, 1.25f, f));
        by3Var.setScaleY(cn.V1(1.0f, 1.25f, f));
    }

    @Override // ag8
    public final void j() {
        super/*android.app.Dialog*/.dismiss();
        LaunchActivity launchActivity = LaunchActivity.O1;
        if (launchActivity == null) {
            return;
        }
        by3 by3Var = launchActivity.B0;
        by3Var.setScaleX(1.0f);
        by3Var.setScaleY(1.0f);
    }
}
