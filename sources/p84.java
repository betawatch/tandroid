// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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
