// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class jq1 extends o04 {
    public final /* synthetic */ kq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq1(kq1 kq1Var, e eVar, Activity activity, rtb rtbVar, ArrayList arrayList) {
        super(eVar, activity, rtbVar, arrayList);
        this.M1 = kq1Var;
    }

    @Override // o04, ky0, android.app.Dialog, android.content.DialogInterface, xg0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
