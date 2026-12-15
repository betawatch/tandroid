// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ro9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new ro9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        so9 so9Var = (so9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        mq9 mq9Var = (mq9) kicVar.I;
        so9Var.a = wl0Var;
        so9Var.w = mq9Var;
        so9Var.x = ki6.a0;
        so9Var.c(wl0Var);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new so9(context, cybVar);
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
