// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class jq1 extends uy3 {
    public final /* synthetic */ cv1 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jq1(cv1 cv1Var, e eVar, Activity activity, kqb kqbVar, ArrayList arrayList) {
        super(eVar, activity, kqbVar, arrayList);
        this.Q1 = cv1Var;
    }

    @Override // uy3, nx0, android.app.Dialog, android.content.DialogInterface, ag0
    public final void dismiss() {
        super.dismiss();
        cv1 cv1Var = this.Q1;
        cv1Var.getClass();
        cv1Var.x6(false, true, 0.0f);
    }
}
