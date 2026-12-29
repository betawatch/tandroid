// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class rr1 extends f24 {
    public final /* synthetic */ yv1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rr1(yv1 yv1Var, e eVar, Activity activity, ule uleVar, ArrayList arrayList) {
        super(eVar, activity, uleVar, arrayList);
        this.P1 = yv1Var;
    }

    @Override // f24, dz0, android.app.Dialog, android.content.DialogInterface, zh0
    public final void dismiss() {
        super.dismiss();
        yv1 yv1Var = this.P1;
        yv1Var.getClass();
        yv1Var.F6(false, true, 0.0f);
    }
}
