// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class uq1 extends y04 {
    public final /* synthetic */ vq1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq1(vq1 vq1Var, e eVar, Activity activity, iwb iwbVar, ArrayList arrayList) {
        super(eVar, activity, iwbVar, arrayList);
        this.M1 = vq1Var;
    }

    @Override // y04, vy0, android.app.Dialog, android.content.DialogInterface, ih0
    public final void dismiss() {
        super.dismiss();
        this.M1.p.y6(false, true, 0.0f);
    }
}
