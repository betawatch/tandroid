// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tcb extends gdc {
    public static final /* synthetic */ int c = 0;
    public as2 b;

    static {
        gdc.h(new tcb());
    }

    @Override // gdc
    public final void a(ub9 ub9Var, View view, hdc hdcVar) {
        ((joa) view).l(hdcVar != null && hdcVar.h, false);
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        joa joaVar = (joa) view;
        joaVar.k(hdcVar.w, (z77) hdcVar.H, false);
        joaVar.i(hdcVar.e, false);
        joaVar.l(hdcVar.h, false);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        if (this.b == null) {
            this.b = new as2(context, atbVar);
        }
        joa joaVar = new joa(context, this.b, i);
        joaVar.x0 = true;
        joaVar.e0 = true;
        return joaVar;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.r == hdcVar2.r && hdcVar.e == hdcVar2.e && hdcVar.C == hdcVar2.C;
    }
}
