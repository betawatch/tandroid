// default package

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class a24 extends l04 {
    public final /* synthetic */ rzc P1;
    public final /* synthetic */ w34 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a24(w34 w34Var, e eVar, Context context, wue wueVar, ArrayList arrayList, rzc rzcVar) {
        super(eVar, context, wueVar, arrayList);
        this.Q1 = w34Var;
        this.P1 = rzcVar;
    }

    @Override // l04
    public final void A0(boolean z) {
        w34 w34Var = this.Q1;
        ArrayList arrayList = w34Var.t1;
        rzc rzcVar = this.P1;
        if (!z) {
            arrayList.remove(Long.valueOf(rzcVar.id));
        } else if (!arrayList.contains(Long.valueOf(rzcVar.id))) {
            arrayList.add(Long.valueOf(rzcVar.id));
        }
        w34Var.T();
    }

    @Override // l04, sy0, android.app.Dialog, android.content.DialogInterface, th0
    public final void dismiss() {
        this.Q1.y2 = false;
        super.dismiss();
    }
}
