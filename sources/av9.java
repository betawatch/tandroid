// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class av9 extends yhc {
    public static final /* synthetic */ int b = 0;

    static {
        yhc.h(new av9());
    }

    @Override // yhc
    public final void b(View view, zhc zhcVar, boolean z, kjc kjcVar, pjc pjcVar) {
        ((cv9) view).d((wl0) zhcVar.H, (zu9) zhcVar.I, zhcVar.s);
    }

    @Override // yhc
    public final View d(Context context, ag9 ag9Var, int i, rxb rxbVar) {
        cv9 cv9Var = new cv9(context, rxbVar);
        cv9Var.setBackground(new mp9(vxb.u0(vxb.X5, rxbVar)));
        return cv9Var;
    }

    @Override // yhc
    public final boolean f() {
        return false;
    }
}
