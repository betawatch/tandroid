// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class g05 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new g05());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        o8a o8aVar = (o8a) view;
        po2 po2Var = becVar.l;
        CharSequence charSequence = becVar.m;
        CharSequence charSequence2 = becVar.n;
        o8aVar.x.setVisibility(8);
        o8aVar.I = null;
        o8aVar.J = null;
        af0 af0Var = o8aVar.c;
        af0Var.setRoundRadius(ol.M(20.0f));
        af0Var.setImageDrawable(po2Var);
        cg0 cg0Var = o8aVar.d;
        cg0Var.k(charSequence);
        boolean[] zArr = o8aVar.s;
        zArr[0] = false;
        o8aVar.setSubtitle(charSequence2);
        uub.W(o8aVar.e, zArr[0] ? wtb.n5 : wtb.r5, o8aVar.a);
        di2 di2Var = o8aVar.w;
        if (di2Var != null) {
            di2Var.setAlpha(1.0f);
        }
        cg0Var.i(null);
        o8aVar.setDivider(z);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        o8a o8aVar = new o8a(context, false, false, rtbVar, false);
        o8aVar.setCellBackgroundVisible(false);
        return o8aVar;
    }
}
