// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kz8 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new kz8());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        ma6 ma6Var = (ma6) view;
        ma6Var.setGravity(becVar.A);
        Object obj = becVar.I;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            Object obj2 = becVar.H;
            uub.X(ma6Var, intValue, obj2 instanceof rtb ? (rtb) obj2 : null);
        } else {
            tub tubVar = uub.a;
            ma6Var.setTag(R.id.theme_bind, null);
            ma6Var.setTextColor((int) becVar.C);
        }
        ma6Var.setTextSize(1, becVar.B);
        ma6Var.setTypeface(becVar.r ? ol.o() : null);
        int i = becVar.i;
        ma6Var.setPadding(i, 0, i, becVar.k);
        ma6Var.setText(becVar.m);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new z21(context, null, (byte) 7);
    }
}
