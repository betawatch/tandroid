// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class bq1 extends wy3 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ ku1 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ bq1(ku1 ku1Var, e eVar, Activity activity, ave aveVar, ArrayList arrayList, byte b) {
        super(eVar, activity, aveVar, arrayList);
        this.P1 = b;
        this.Q1 = ku1Var;
    }

    @Override // wy3, ny0, android.app.Dialog, android.content.DialogInterface, sh0
    public final void dismiss() {
        byte b = this.P1;
        ku1 ku1Var = this.Q1;
        switch (b) {
            case 0:
                super.dismiss();
                ku1Var.F6(false, true, 0.0f);
                break;
            case 1:
                super.dismiss();
                ku1Var.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                ku1Var.getClass();
                ku1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
