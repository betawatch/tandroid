// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class qq1 extends m14 {
    public final /* synthetic */ rq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq1(rq1 rq1Var, e eVar, Activity activity, ayb aybVar, ArrayList arrayList) {
        super(eVar, activity, aybVar, arrayList);
        this.M1 = rq1Var;
    }

    @Override // m14, vy0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.x6(false, true, 0.0f);
    }
}
