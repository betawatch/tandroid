// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class lo9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new lo9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        mo9 mo9Var = (mo9) view;
        wl0 wl0Var = (wl0) zhcVar.H;
        fq9 fq9Var = (fq9) zhcVar.I;
        mo9Var.a = wl0Var;
        mo9Var.w = fq9Var;
        mo9Var.x = fi6.a0;
        mo9Var.c(wl0Var);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        return new mo9(context, rxbVar);
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
