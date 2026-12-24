// default package

import android.content.Context;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.FragmentContextView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class cc1 extends FragmentContextView {
    public final /* synthetic */ byte a1 = 0;
    public final /* synthetic */ e b1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(qkc qkcVar, Context context, qkc qkcVar2) {
        super(context, qkcVar2, null, false, null);
        this.b1 = qkcVar;
    }

    @Override // org.telegram.ui.Components.FragmentContextView, android.view.View
    public final void setVisibility(int i) {
        byte b = this.a1;
        e eVar = this.b1;
        switch (b) {
            case 0:
                mc1 mc1Var = (mc1) eVar;
                mc1Var.L.j(mc1Var.M, i == 0, true);
                break;
            default:
                qkc qkcVar = (qkc) eVar;
                qkcVar.Y0.j(qkcVar.J0, i == 0, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(mc1 mc1Var, Context context, mc1 mc1Var2, ac1 ac1Var, h8c h8cVar) {
        super(context, mc1Var2, ac1Var, false, h8cVar);
        this.b1 = mc1Var;
    }
}
