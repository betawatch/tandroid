// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class hr1 extends qz3 {
    public final /* synthetic */ zv1 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hr1(zv1 zv1Var, e eVar, Activity activity, wqb wqbVar, ArrayList arrayList) {
        super(eVar, activity, wqbVar, arrayList);
        this.Q1 = zv1Var;
    }

    @Override // qz3, my0, android.app.Dialog, android.content.DialogInterface, bh0
    public final void dismiss() {
        super.dismiss();
        zv1 zv1Var = this.Q1;
        zv1Var.getClass();
        zv1Var.y6(false, true, 0.0f);
    }
}
