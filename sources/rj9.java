// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class rj9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new rj9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((sj9) view).i((xk0) hdcVar.H, (cn9) hdcVar.I);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        sj9 sj9Var = new sj9(i, atbVar, context);
        sj9Var.setBackground(new ol9(etb.v0(etb.d6, atbVar)));
        return sj9Var;
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
