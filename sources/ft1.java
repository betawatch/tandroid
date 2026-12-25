// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ft1 extends m54 {
    public final /* synthetic */ wx1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft1(wx1 wx1Var, e eVar, Activity activity, z6c z6cVar, ArrayList arrayList) {
        super(eVar, activity, z6cVar, arrayList);
        this.P1 = wx1Var;
    }

    @Override // m54, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        wx1 wx1Var = this.P1;
        wx1Var.getClass();
        wx1Var.E6(false, true, 0.0f);
    }
}
