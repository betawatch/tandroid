// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class tr1 extends y04 {
    public final /* synthetic */ kw1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tr1(kw1 kw1Var, e eVar, Activity activity, iwb iwbVar, ArrayList arrayList) {
        super(eVar, activity, iwbVar, arrayList);
        this.M1 = kw1Var;
    }

    @Override // y04, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        kw1 kw1Var = this.M1;
        kw1Var.getClass();
        kw1Var.y6(false, true, 0.0f);
    }
}
