// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class eqa extends xkc {
    public static final /* synthetic */ int b = 0;

    static {
        xkc.h(new eqa());
    }

    public static ykc i(nv6 nv6Var, dqc dqcVar) {
        ykc M = ykc.M(eqa.class);
        M.H = nv6Var;
        M.I = dqcVar;
        return M;
    }

    @Override // xkc
    public final void b(View view, ykc ykcVar, boolean z, jmc jmcVar, pmc pmcVar) {
        fqa fqaVar = (fqa) view;
        Object obj = ykcVar.H;
        if (obj instanceof fc7) {
            fqaVar.f((fc7) obj, z);
        } else if (obj instanceof nv6) {
            nv6 nv6Var = (nv6) obj;
            fqaVar.setTag(nv6Var);
            fqaVar.f(nv6Var.e, z);
        }
        Object obj2 = ykcVar.I;
        if (obj2 instanceof dqc) {
            fqaVar.setNeedPlayMessageListener((dqc) obj2);
        }
        fqaVar.e(ykcVar.e, false);
    }

    @Override // xkc
    public final boolean c(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d && ykcVar.H == ykcVar2.H;
    }

    @Override // xkc
    public final View d(Context context, bi9 bi9Var, int i, k0c k0cVar) {
        fqa fqaVar = new fqa(0, k0cVar, context);
        fqaVar.setCheckForButtonPress(true);
        return fqaVar;
    }

    @Override // xkc
    public final boolean e(ykc ykcVar, ykc ykcVar2) {
        return ykcVar.d == ykcVar2.d && ykcVar.H == ykcVar2.H;
    }
}
