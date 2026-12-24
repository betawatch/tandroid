// default package

import android.app.Activity;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class ns1 extends o54 {
    public final /* synthetic */ os1 P1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns1(os1 os1Var, e eVar, Activity activity, h8c h8cVar, ArrayList arrayList) {
        super(eVar, activity, h8cVar, arrayList);
        this.P1 = os1Var;
    }

    @Override // o54, i01, android.app.Dialog, android.content.DialogInterface, vi0
    public final void dismiss() {
        super.dismiss();
        this.P1.p.E6(false, true, 0.0f);
    }
}
