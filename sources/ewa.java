// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ewa extends yqc {
    public static final /* synthetic */ int b = 0;

    static {
        yqc.h(new ewa());
    }

    public static zqc i(g07 g07Var, zvc zvcVar) {
        zqc M = zqc.M(ewa.class);
        M.H = g07Var;
        M.I = zvcVar;
        return M;
    }

    @Override // yqc
    public final void b(View view, zqc zqcVar, boolean z, ksc kscVar, qsc qscVar) {
        fwa fwaVar = (fwa) view;
        Object obj = zqcVar.H;
        if (obj instanceof ug7) {
            fwaVar.f((ug7) obj, z);
        } else if (obj instanceof g07) {
            g07 g07Var = (g07) obj;
            fwaVar.setTag(g07Var);
            fwaVar.f(g07Var.e, z);
        }
        Object obj2 = zqcVar.I;
        if (obj2 instanceof zvc) {
            fwaVar.setNeedPlayMessageListener((zvc) obj2);
        }
        fwaVar.e(zqcVar.e, false);
    }

    @Override // yqc
    public final boolean c(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d && zqcVar.H == zqcVar2.H;
    }

    @Override // yqc
    public final View d(Context context, bn9 bn9Var, int i, f6c f6cVar) {
        fwa fwaVar = new fwa(0, f6cVar, context);
        fwaVar.setCheckForButtonPress(true);
        return fwaVar;
    }

    @Override // yqc
    public final boolean e(zqc zqcVar, zqc zqcVar2) {
        return zqcVar.d == zqcVar2.d && zqcVar.H == zqcVar2.H;
    }
}
