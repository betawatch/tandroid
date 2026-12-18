// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class nr1 extends h44 {
    public final /* synthetic */ or1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr1(or1 or1Var, e eVar, Activity activity, f6c f6cVar, ArrayList arrayList) {
        super(eVar, activity, f6cVar, arrayList);
        this.P1 = or1Var;
    }

    @Override // h44, jz0, android.app.Dialog, android.content.DialogInterface, uh0
    public final void dismiss() {
        super.dismiss();
        this.P1.p.E6(false, true, 0.0f);
    }
}
