// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class mxa extends kce {
    public static final /* synthetic */ int b = 0;

    static {
        kce.h(new mxa());
    }

    public static lce i(k17 k17Var, rhe rheVar) {
        lce M = lce.M(mxa.class);
        M.H = k17Var;
        M.I = rheVar;
        return M;
    }

    @Override // kce
    public final void b(View view, lce lceVar, boolean z, wde wdeVar, cee ceeVar) {
        nxa nxaVar = (nxa) view;
        Object obj = lceVar.H;
        if (obj instanceof vh7) {
            nxaVar.f((vh7) obj, z);
        } else if (obj instanceof k17) {
            k17 k17Var = (k17) obj;
            nxaVar.setTag(k17Var);
            nxaVar.f(k17Var.e, z);
        }
        Object obj2 = lceVar.I;
        if (obj2 instanceof rhe) {
            nxaVar.setNeedPlayMessageListener((rhe) obj2);
        }
        nxaVar.e(lceVar.e, false);
    }

    @Override // kce
    public final boolean c(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d && lceVar.H == lceVar2.H;
    }

    @Override // kce
    public final View d(Context context, oo9 oo9Var, int i, krd krdVar) {
        nxa nxaVar = new nxa(0, krdVar, context);
        nxaVar.setCheckForButtonPress(true);
        return nxaVar;
    }

    @Override // kce
    public final boolean e(lce lceVar, lce lceVar2) {
        return lceVar.d == lceVar2.d && lceVar.H == lceVar2.H;
    }
}
