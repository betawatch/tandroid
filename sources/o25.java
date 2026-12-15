// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class o25 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new o25());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        zba zbaVar = (zba) view;
        lp2 lp2Var = zhcVar.l;
        CharSequence charSequence = zhcVar.m;
        CharSequence charSequence2 = zhcVar.n;
        zbaVar.x.setVisibility(8);
        zbaVar.I = null;
        zbaVar.J = null;
        mf0 mf0Var = zbaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = zbaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = zbaVar.s;
        zArr[0] = false;
        zbaVar.setSubtitle(charSequence2);
        xyb.W(zbaVar.e, zArr[0] ? vxb.h5 : vxb.l5, zbaVar.a);
        yi2 yi2Var = zbaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        zbaVar.setDivider(z);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        zba zbaVar = new zba(context, false, false, rxbVar, false);
        zbaVar.setCellBackgroundVisible(false);
        return zbaVar;
    }
}
