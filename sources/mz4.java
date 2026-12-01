// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class mz4 extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new mz4());
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        a8a a8aVar = (a8a) view;
        co2 co2Var = hdcVar.l;
        CharSequence charSequence = hdcVar.m;
        CharSequence charSequence2 = hdcVar.n;
        a8aVar.x.setVisibility(8);
        a8aVar.I = null;
        a8aVar.J = null;
        ne0 ne0Var = a8aVar.c;
        ne0Var.setRoundRadius(gl.M(20.0f));
        ne0Var.setImageDrawable(co2Var);
        pf0 pf0Var = a8aVar.d;
        pf0Var.k(charSequence);
        boolean[] zArr = a8aVar.s;
        zArr[0] = false;
        a8aVar.setSubtitle(charSequence2);
        cub.W(a8aVar.e, zArr[0] ? etb.n5 : etb.r5, a8aVar.a);
        qh2 qh2Var = a8aVar.w;
        if (qh2Var != null) {
            qh2Var.setAlpha(1.0f);
        }
        pf0Var.i(null);
        a8aVar.setDivider(z);
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        a8a a8aVar = new a8a(context, false, false, atbVar, false);
        a8aVar.setCellBackgroundVisible(false);
        return a8aVar;
    }
}
