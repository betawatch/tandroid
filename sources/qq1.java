// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qq1 extends l14 {
    public final /* synthetic */ rq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq1(rq1 rq1Var, e eVar, Activity activity, yxb yxbVar, ArrayList arrayList) {
        super(eVar, activity, yxbVar, arrayList);
        this.M1 = rq1Var;
    }

    @Override // l14, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.x6(false, true, 0.0f);
    }
}
