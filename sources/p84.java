// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class p84 extends gdc {
    static {
        gdc.h(new p84());
    }

    public static hdc i(String str, CharSequence charSequence, int i) {
        hdc L = hdc.L(p84.class);
        L.b = false;
        L.A = i;
        L.m = str;
        L.n = charSequence;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        ((q84) view).a(hdcVar.A, hdcVar.m, hdcVar.n);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        return new q84(0, atbVar, context);
    }
}
