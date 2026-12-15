// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class co9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new co9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        do9 do9Var = (do9) view;
        wl0 wl0Var = (wl0) kicVar.H;
        bo9 bo9Var = (bo9) kicVar.I;
        do9Var.a = wl0Var;
        do9Var.F = bo9Var;
        do9Var.c(wl0Var);
        do9Var.h();
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        do9 do9Var = new do9(i, cybVar, context);
        do9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        return do9Var;
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
