// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class d85 extends gtc {
    public static final /* synthetic */ int b = 0;

    static {
        gtc.h(new d85());
    }

    @Override // gtc
    public final void b(View view, htc htcVar, boolean z, suc sucVar, yuc yucVar) {
        rla rlaVar = (rla) view;
        sr2 sr2Var = htcVar.l;
        CharSequence charSequence = htcVar.m;
        CharSequence charSequence2 = htcVar.n;
        rlaVar.x.setVisibility(8);
        rlaVar.L = null;
        rlaVar.M = null;
        yg0 yg0Var = rlaVar.c;
        yg0Var.setRoundRadius(cn.M(20.0f));
        yg0Var.setImageDrawable(sr2Var);
        ai0 ai0Var = rlaVar.d;
        ai0Var.k(charSequence);
        boolean[] zArr = rlaVar.s;
        zArr[0] = false;
        rlaVar.setSubtitle(charSequence2);
        n9c.W(rlaVar.e, zArr[0] ? l8c.h5 : l8c.l5, rlaVar.a);
        fl2 fl2Var = rlaVar.w;
        if (fl2Var != null) {
            fl2Var.setAlpha(1.0f);
        }
        ai0Var.i(null);
        rlaVar.setDivider(z);
    }

    @Override // gtc
    public final View d(Context context, uo9 uo9Var, int i, h8c h8cVar) {
        rla rlaVar = new rla(context, false, false, h8cVar, false);
        rlaVar.setCellBackgroundVisible(false);
        return rlaVar;
    }
}
