// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a25 extends fgc {
    public static final /* synthetic */ int b = 0;

    static {
        fgc.h(new a25());
    }

    @Override // fgc
    public final void b(View view, ggc ggcVar, boolean z, rhc rhcVar, whc whcVar) {
        vaa vaaVar = (vaa) view;
        zo2 zo2Var = ggcVar.l;
        CharSequence charSequence = ggcVar.m;
        CharSequence charSequence2 = ggcVar.n;
        vaaVar.x.setVisibility(8);
        vaaVar.I = null;
        vaaVar.J = null;
        lf0 lf0Var = vaaVar.c;
        lf0Var.setRoundRadius(am.M(20.0f));
        lf0Var.setImageDrawable(zo2Var);
        ng0 ng0Var = vaaVar.d;
        ng0Var.k(charSequence);
        boolean[] zArr = vaaVar.s;
        zArr[0] = false;
        vaaVar.setSubtitle(charSequence2);
        hxb.W(vaaVar.e, zArr[0] ? jwb.n5 : jwb.r5, vaaVar.a);
        mi2 mi2Var = vaaVar.w;
        if (mi2Var != null) {
            mi2Var.setAlpha(1.0f);
        }
        ng0Var.i(null);
        vaaVar.setDivider(z);
    }

    @Override // fgc
    public final View d(Context context, ye9 ye9Var, int i, ewb ewbVar) {
        vaa vaaVar = new vaa(context, false, false, ewbVar, false);
        vaaVar.setCellBackgroundVisible(false);
        return vaaVar;
    }
}
