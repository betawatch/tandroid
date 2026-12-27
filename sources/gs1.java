// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gs1 extends h54 {
    public final /* synthetic */ hs1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs1(hs1 hs1Var, e eVar, Activity activity, bqd bqdVar, ArrayList arrayList) {
        super(eVar, activity, bqdVar, arrayList);
        this.P1 = hs1Var;
    }

    @Override // h54, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.P1.p.F6(false, true, 0.0f);
    }
}
