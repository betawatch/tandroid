// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class jka extends bec {
    public static final /* synthetic */ int b = 0;

    static {
        bec.h(new jka());
    }

    public static cec i(ds6 ds6Var, ric ricVar) {
        cec L = cec.L(jka.class);
        L.H = ds6Var;
        L.I = ricVar;
        return L;
    }

    @Override // bec
    public final void b(View view, cec cecVar, boolean z, lfc lfcVar, qfc qfcVar) {
        kka kkaVar = (kka) view;
        Object obj = cecVar.H;
        if (obj instanceof u87) {
            kkaVar.f((u87) obj, z);
        } else if (obj instanceof ds6) {
            ds6 ds6Var = (ds6) obj;
            kkaVar.setTag(ds6Var);
            kkaVar.f(ds6Var.e, z);
        }
        Object obj2 = cecVar.I;
        if (obj2 instanceof ric) {
            kkaVar.setNeedPlayMessageListener((ric) obj2);
        }
        kkaVar.e(cecVar.e, false);
    }

    @Override // bec
    public final boolean c(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d && cecVar.H == cecVar2.H;
    }

    @Override // bec
    public final View d(Context context, mc9 mc9Var, int i, stb stbVar) {
        kka kkaVar = new kka(0, stbVar, context);
        kkaVar.setCheckForButtonPress(true);
        return kkaVar;
    }

    @Override // bec
    public final boolean e(cec cecVar, cec cecVar2) {
        return cecVar.d == cecVar2.d && cecVar.H == cecVar2.H;
    }
}
