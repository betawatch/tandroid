// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hs1 extends i54 {
    public final /* synthetic */ is1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hs1(is1 is1Var, e eVar, Activity activity, krd krdVar, ArrayList arrayList) {
        super(eVar, activity, krdVar, arrayList);
        this.P1 = is1Var;
    }

    @Override // i54, d01, android.app.Dialog, android.content.DialogInterface, si0
    public final void dismiss() {
        super.dismiss();
        this.P1.p.F6(false, true, 0.0f);
    }
}
