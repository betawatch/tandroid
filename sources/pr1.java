// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class pr1 extends j14 {
    public final /* synthetic */ gw1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(gw1 gw1Var, e eVar, Activity activity, rxb rxbVar, ArrayList arrayList) {
        super(eVar, activity, rxbVar, arrayList);
        this.M1 = gw1Var;
    }

    @Override // j14, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        gw1 gw1Var = this.M1;
        gw1Var.getClass();
        gw1Var.x6(false, true, 0.0f);
    }
}
