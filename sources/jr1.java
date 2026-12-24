// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class jr1 extends l14 {
    public final /* synthetic */ zv1 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr1(zv1 zv1Var, e eVar, Activity activity, k0c k0cVar, ArrayList arrayList) {
        super(eVar, activity, k0cVar, arrayList);
        this.M1 = zv1Var;
    }

    @Override // l14, ry0, android.app.Dialog, android.content.DialogInterface, jh0
    public final void dismiss() {
        super.dismiss();
        zv1 zv1Var = this.M1;
        zv1Var.getClass();
        zv1Var.x6(false, true, 0.0f);
    }
}
