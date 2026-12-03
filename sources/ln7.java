// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class ln7 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new ln7());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        mn7 mn7Var = (mn7) view;
        mn7Var.a(becVar.d, becVar.A, (vdb) becVar.H);
        mn7Var.b(becVar.e, false);
        boolean z2 = becVar.f;
        if (mn7Var.h != z2) {
            mn7Var.h = z2;
            mn7Var.G.a(z2);
            mn7Var.invalidate();
        }
        mn7Var.setOnCheckboxClick(becVar.E);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new mn7(context, rtbVar);
    }
}
