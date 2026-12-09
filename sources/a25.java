// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class a25 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new a25());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        cba cbaVar = (cba) view;
        zo2 zo2Var = sgcVar.l;
        CharSequence charSequence = sgcVar.m;
        CharSequence charSequence2 = sgcVar.n;
        cbaVar.x.setVisibility(8);
        cbaVar.I = null;
        cbaVar.J = null;
        lf0 lf0Var = cbaVar.c;
        lf0Var.setRoundRadius(bm.M(20.0f));
        lf0Var.setImageDrawable(zo2Var);
        ng0 ng0Var = cbaVar.d;
        ng0Var.k(charSequence);
        boolean[] zArr = cbaVar.s;
        zArr[0] = false;
        cbaVar.setSubtitle(charSequence2);
        lxb.W(cbaVar.e, zArr[0] ? nwb.n5 : nwb.r5, cbaVar.a);
        mi2 mi2Var = cbaVar.w;
        if (mi2Var != null) {
            mi2Var.setAlpha(1.0f);
        }
        ng0Var.i(null);
        cbaVar.setDivider(z);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        cba cbaVar = new cba(context, false, false, iwbVar, false);
        cbaVar.setCellBackgroundVisible(false);
        return cbaVar;
    }
}
