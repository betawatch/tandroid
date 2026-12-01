// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final class mc6 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new mc6());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((nc6) view).set((sc6) hdcVar.H);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        nc6 nc6Var = new nc6(i, context, false);
        nc6Var.setLayoutParams(new lc9(-2, -2));
        return nc6Var;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.H == hdcVar2.H;
    }
}
