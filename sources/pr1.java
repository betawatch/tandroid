// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pr1 extends m14 {
    public final /* synthetic */ gw1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(gw1 gw1Var, e eVar, Activity activity, cyb cybVar, ArrayList arrayList) {
        super(eVar, activity, cybVar, arrayList);
        this.M1 = gw1Var;
    }

    @Override // m14, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        gw1 gw1Var = this.M1;
        gw1Var.getClass();
        gw1Var.x6(false, true, 0.0f);
    }
}
