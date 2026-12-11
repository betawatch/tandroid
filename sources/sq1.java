// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class sq1 extends w04 {
    public final /* synthetic */ tq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq1(tq1 tq1Var, e eVar, Activity activity, ewb ewbVar, ArrayList arrayList) {
        super(eVar, activity, ewbVar, arrayList);
        this.M1 = tq1Var;
    }

    @Override // w04, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.z6(false, true, 0.0f);
    }
}
