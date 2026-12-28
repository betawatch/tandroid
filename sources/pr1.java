// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class pr1 extends e24 {
    public final /* synthetic */ yv1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(yv1 yv1Var, e eVar, Activity activity, wie wieVar, ArrayList arrayList) {
        super(eVar, activity, wieVar, arrayList);
        this.P1 = yv1Var;
    }

    @Override // e24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        yv1 yv1Var = this.P1;
        yv1Var.getClass();
        yv1Var.F6(false, true, 0.0f);
    }
}
