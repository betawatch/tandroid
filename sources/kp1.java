// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class kp1 extends xy3 {
    public final /* synthetic */ lp1 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp1(lp1 lp1Var, e eVar, Activity activity, trb trbVar, ArrayList arrayList) {
        super(eVar, activity, trbVar, arrayList);
        this.Q1 = lp1Var;
    }

    @Override // xy3, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        this.Q1.p.x6(false, true, 0.0f);
    }
}
