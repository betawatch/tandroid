// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class oo9 extends fic {
    public static final /* synthetic */ int b = 0;

    static {
        fic.h(new oo9());
    }

    @Override // fic
    public final void b(View view, gic gicVar, boolean z, rjc rjcVar, wjc wjcVar) {
        po9 po9Var = (po9) view;
        wl0 wl0Var = (wl0) gicVar.H;
        jq9 jq9Var = (jq9) gicVar.I;
        po9Var.a = wl0Var;
        po9Var.w = jq9Var;
        po9Var.x = hi6.a0;
        po9Var.c(wl0Var);
    }

    @Override // fic
    public final View d(Context context, dg9 dg9Var, int i, yxb yxbVar) {
        return new po9(context, yxbVar);
    }

    @Override // fic
    public final boolean f() {
        return false;
    }
}
