// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class at1 extends h54 {
    public final /* synthetic */ qx1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at1(qx1 qx1Var, e eVar, Activity activity, bqd bqdVar, ArrayList arrayList) {
        super(eVar, activity, bqdVar, arrayList);
        this.P1 = qx1Var;
    }

    @Override // h54, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        qx1 qx1Var = this.P1;
        qx1Var.getClass();
        qx1Var.F6(false, true, 0.0f);
    }
}
