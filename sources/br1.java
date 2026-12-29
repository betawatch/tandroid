// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class br1 extends f24 {
    public final /* synthetic */ byte P1;
    public final /* synthetic */ yv1 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ br1(yv1 yv1Var, e eVar, Activity activity, ule uleVar, ArrayList arrayList, byte b) {
        super(eVar, activity, uleVar, arrayList);
        this.P1 = b;
        this.Q1 = yv1Var;
    }

    @Override // f24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        byte b = this.P1;
        yv1 yv1Var = this.Q1;
        switch (b) {
            case 0:
                super.dismiss();
                yv1Var.F6(false, true, 0.0f);
                break;
            default:
                super.dismiss();
                yv1Var.F6(false, true, 0.0f);
                break;
        }
    }
}
