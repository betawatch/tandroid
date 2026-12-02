// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ao9 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new ao9());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((bo9) view).g((xk0) hdcVar.H, (om9) hdcVar.I);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new bo9(context, atbVar);
    }

    @Override // gdc
    public final boolean f() {
        return false;
    }
}
