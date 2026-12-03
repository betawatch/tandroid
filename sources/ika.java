// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ika extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new ika());
    }

    public static bec i(bs6 bs6Var, qic qicVar) {
        bec L = bec.L(ika.class);
        L.H = bs6Var;
        L.I = qicVar;
        return L;
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        jka jkaVar = (jka) view;
        Object obj = becVar.H;
        if (obj instanceof s87) {
            jkaVar.f((s87) obj, z);
        } else if (obj instanceof bs6) {
            bs6 bs6Var = (bs6) obj;
            jkaVar.setTag(bs6Var);
            jkaVar.f(bs6Var.e, z);
        }
        Object obj2 = becVar.I;
        if (obj2 instanceof qic) {
            jkaVar.setNeedPlayMessageListener((qic) obj2);
        }
        jkaVar.e(becVar.e, false);
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d && becVar.H == becVar2.H;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        jka jkaVar = new jka(0, rtbVar, context);
        jkaVar.setCheckForButtonPress(true);
        return jkaVar;
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d && becVar.H == becVar2.H;
    }
}
