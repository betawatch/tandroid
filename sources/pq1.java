// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class pq1 extends l14 {
    public final /* synthetic */ qq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq1(qq1 qq1Var, e eVar, Activity activity, k0c k0cVar, ArrayList arrayList) {
        super(eVar, activity, k0cVar, arrayList);
        this.M1 = qq1Var;
    }

    @Override // l14, ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.x6(false, true, 0.0f);
    }
}
