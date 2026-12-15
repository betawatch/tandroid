// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class q25 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new q25());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        cca ccaVar = (cca) view;
        lp2 lp2Var = gicVar.l;
        CharSequence charSequence = gicVar.m;
        CharSequence charSequence2 = gicVar.n;
        ccaVar.x.setVisibility(8);
        ccaVar.I = null;
        ccaVar.J = null;
        mf0 mf0Var = ccaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = ccaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = ccaVar.s;
        zArr[0] = false;
        ccaVar.setSubtitle(charSequence2);
        ezb.W(ccaVar.e, zArr[0] ? cyb.h5 : cyb.l5, ccaVar.a);
        yi2 yi2Var = ccaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        ccaVar.setDivider(z);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        cca ccaVar = new cca(context, false, false, yxbVar, false);
        ccaVar.setCellBackgroundVisible(false);
        return ccaVar;
    }
}
