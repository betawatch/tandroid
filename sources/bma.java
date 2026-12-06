// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class bma extends xfc {
    public static final /* synthetic */ int b = 0;

    static {
        xfc.h(new bma());
    }

    public static yfc i(ts6 ts6Var, nkc nkcVar) {
        yfc L = yfc.L(bma.class);
        L.H = ts6Var;
        L.I = nkcVar;
        return L;
    }

    @Override // xfc
    public final void b(View view, yfc yfcVar, boolean z, hhc hhcVar, mhc mhcVar) {
        cma cmaVar = (cma) view;
        Object obj = yfcVar.H;
        if (obj instanceof k97) {
            cmaVar.f((k97) obj, z);
        } else if (obj instanceof ts6) {
            ts6 ts6Var = (ts6) obj;
            cmaVar.setTag(ts6Var);
            cmaVar.f(ts6Var.e, z);
        }
        Object obj2 = yfcVar.I;
        if (obj2 instanceof nkc) {
            cmaVar.setNeedPlayMessageListener((nkc) obj2);
        }
        cmaVar.e(yfcVar.e, false);
    }

    @Override // xfc
    public final boolean c(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d && yfcVar.H == yfcVar2.H;
    }

    @Override // xfc
    public final View d(Context context, ce9 ce9Var, int i, nvb nvbVar) {
        cma cmaVar = new cma(0, nvbVar, context);
        cmaVar.setCheckForButtonPress(true);
        return cmaVar;
    }

    @Override // xfc
    public final boolean e(yfc yfcVar, yfc yfcVar2) {
        return yfcVar.d == yfcVar2.d && yfcVar.H == yfcVar2.H;
    }
}
