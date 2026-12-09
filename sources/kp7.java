// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class kp7 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new kp7());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        lp7 lp7Var = (lp7) view;
        lp7Var.a(sgcVar.d, sgcVar.A, (pgb) sgcVar.H);
        lp7Var.b(sgcVar.e, false);
        boolean z2 = sgcVar.f;
        if (lp7Var.h != z2) {
            lp7Var.h = z2;
            lp7Var.G.a(z2);
            lp7Var.invalidate();
        }
        lp7Var.setOnCheckboxClick(sgcVar.E);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new lp7(context, iwbVar);
    }
}
