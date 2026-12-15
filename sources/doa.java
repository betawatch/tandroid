// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class doa extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new doa());
    }

    public static gic i(ju6 ju6Var, ymc ymcVar) {
        gic M = gic.M(doa.class);
        M.H = ju6Var;
        M.I = ymcVar;
        return M;
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        eoa eoaVar = (eoa) view;
        Object obj = gicVar.H;
        if (obj instanceof ab7) {
            eoaVar.f((ab7) obj, z);
        } else if (obj instanceof ju6) {
            ju6 ju6Var = (ju6) obj;
            eoaVar.setTag(ju6Var);
            eoaVar.f(ju6Var.e, z);
        }
        Object obj2 = gicVar.I;
        if (obj2 instanceof ymc) {
            eoaVar.setNeedPlayMessageListener((ymc) obj2);
        }
        eoaVar.e(gicVar.e, false);
    }

    @Override // fic
    public final boolean c(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d && gicVar.H == gicVar2.H;
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        eoa eoaVar = new eoa(0, yxbVar, context);
        eoaVar.setCheckForButtonPress(true);
        return eoaVar;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.d == gicVar2.d && gicVar.H == gicVar2.H;
    }
}
