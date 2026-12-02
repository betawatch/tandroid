// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class qc6 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new qc6());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((rc6) view).set((tc6) hdcVar.H);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new rc6(context);
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.H == hdcVar2.H;
    }
}
