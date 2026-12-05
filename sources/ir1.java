// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ir1 extends p04 {
    public final /* synthetic */ bw1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ir1(bw1 bw1Var, e eVar, Activity activity, hvb hvbVar, ArrayList arrayList) {
        super(eVar, activity, hvbVar, arrayList);
        this.M1 = bw1Var;
    }

    @Override // p04, ly0, android.app.Dialog, android.content.DialogInterface, yg0
    public final void dismiss() {
        super.dismiss();
        bw1 bw1Var = this.M1;
        bw1Var.getClass();
        bw1Var.y6(false, true, 0.0f);
    }
}
