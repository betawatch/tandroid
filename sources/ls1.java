// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ls1 extends m54 {
    public final /* synthetic */ ms1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ls1(ms1 ms1Var, e eVar, Activity activity, z6c z6cVar, ArrayList arrayList) {
        super(eVar, activity, z6cVar, arrayList);
        this.P1 = ms1Var;
    }

    @Override // m54, h01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.P1.p.E6(false, true, 0.0f);
    }
}
