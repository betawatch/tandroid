// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class thb extends fic {
    public static final /* synthetic */ int c = 0;
    public it2 b;

    static {
        fic.h(new thb());
    }

    @Override // fic
    public final void a(dg9 dg9Var, View view, gic gicVar) {
        ((tsa) view).l(gicVar != null && gicVar.h, false);
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        tsa tsaVar = (tsa) view;
        tsaVar.k(gicVar.w, (ab7) gicVar.H, false);
        tsaVar.i(gicVar.e, false);
        tsaVar.l(gicVar.h, false);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        if (this.b == null) {
            this.b = new it2(context, yxbVar);
        }
        tsa tsaVar = new tsa(context, this.b, i);
        tsaVar.x0 = true;
        tsaVar.e0 = true;
        return tsaVar;
    }

    @Override // fic
    public final boolean e(gic gicVar, gic gicVar2) {
        return gicVar.r == gicVar2.r && gicVar.e == gicVar2.e && gicVar.C == gicVar2.C;
    }
}
