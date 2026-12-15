// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class r25 extends hic {
    public static final /* synthetic */ int b = 0;

    static {
        hic.h(new r25());
    }

    @Override // hic
    public final void b(View view, iic iicVar, boolean z, tjc tjcVar, yjc yjcVar) {
        dca dcaVar = (dca) view;
        lp2 lp2Var = iicVar.l;
        CharSequence charSequence = iicVar.m;
        CharSequence charSequence2 = iicVar.n;
        dcaVar.x.setVisibility(8);
        dcaVar.I = null;
        dcaVar.J = null;
        mf0 mf0Var = dcaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = dcaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = dcaVar.s;
        zArr[0] = false;
        dcaVar.setSubtitle(charSequence2);
        gzb.W(dcaVar.e, zArr[0] ? eyb.h5 : eyb.l5, dcaVar.a);
        yi2 yi2Var = dcaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        dcaVar.setDivider(z);
    }

    @Override // hic
    public final View d(Context context, eg9 eg9Var, int i, ayb aybVar) {
        dca dcaVar = new dca(context, false, false, aybVar, false);
        dcaVar.setCellBackgroundVisible(false);
        return dcaVar;
    }
}
