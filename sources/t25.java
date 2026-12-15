// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class t25 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new t25());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        fca fcaVar = (fca) view;
        lp2 lp2Var = kicVar.l;
        CharSequence charSequence = kicVar.m;
        CharSequence charSequence2 = kicVar.n;
        fcaVar.x.setVisibility(8);
        fcaVar.I = null;
        fcaVar.J = null;
        mf0 mf0Var = fcaVar.c;
        mf0Var.setRoundRadius(bm.M(20.0f));
        mf0Var.setImageDrawable(lp2Var);
        og0 og0Var = fcaVar.d;
        og0Var.k(charSequence);
        boolean[] zArr = fcaVar.s;
        zArr[0] = false;
        fcaVar.setSubtitle(charSequence2);
        izb.W(fcaVar.e, zArr[0] ? gyb.h5 : gyb.l5, fcaVar.a);
        yi2 yi2Var = fcaVar.w;
        if (yi2Var != null) {
            yi2Var.setAlpha(1.0f);
        }
        og0Var.i(null);
        fcaVar.setDivider(z);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        fca fcaVar = new fca(context, false, false, cybVar, false);
        fcaVar.setCellBackgroundVisible(false);
        return fcaVar;
    }
}
