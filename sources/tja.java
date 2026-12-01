// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class tja extends gdc {
    public static final /* synthetic */ int b = 0;

    static {
        gdc.h(new tja());
    }

    public static hdc i(ir6 ir6Var, whc whcVar) {
        hdc L = hdc.L(tja.class);
        L.H = ir6Var;
        L.I = whcVar;
        return L;
    }

    @Override // gdc
    public final void b(View view, hdc hdcVar, boolean z, qec qecVar, vec vecVar) {
        uja ujaVar = (uja) view;
        Object obj = hdcVar.H;
        if (obj instanceof z77) {
            ujaVar.f((z77) obj, z);
        } else if (obj instanceof ir6) {
            ir6 ir6Var = (ir6) obj;
            ujaVar.setTag(ir6Var);
            ujaVar.f(ir6Var.e, z);
        }
        Object obj2 = hdcVar.I;
        if (obj2 instanceof whc) {
            ujaVar.setNeedPlayMessageListener((whc) obj2);
        }
        ujaVar.e(hdcVar.e, false);
    }

    @Override // gdc
    public final boolean c(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d && hdcVar.H == hdcVar2.H;
    }

    @Override // gdc
    public final View d(Context context, ub9 ub9Var, int i, atb atbVar) {
        uja ujaVar = new uja(0, atbVar, context);
        ujaVar.setCheckForButtonPress(true);
        return ujaVar;
    }

    @Override // gdc
    public final boolean e(hdc hdcVar, hdc hdcVar2) {
        return hdcVar.d == hdcVar2.d && hdcVar.H == hdcVar2.H;
    }
}
