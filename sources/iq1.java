// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iq1 extends l04 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ wu1 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ iq1(wu1 wu1Var, e eVar, Activity activity, wue wueVar, ArrayList arrayList, byte b) {
        super(eVar, activity, wueVar, arrayList);
        this.P1 = b;
        this.Q1 = wu1Var;
    }

    @Override // l04, sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        byte b = this.P1;
        wu1 wu1Var = this.Q1;
        switch (b) {
            case 0:
                super.dismiss();
                wu1Var.F6(false, true, 0.0f);
                break;
            case 1:
                super.dismiss();
                wu1Var.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                wu1Var.getClass();
                wu1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
