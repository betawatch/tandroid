// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class un9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new un9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((vn9) view).h((wl0) kicVar.H, (gr9) kicVar.I);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        vn9 vn9Var = new vn9(i, cybVar, context);
        vn9Var.setBackground(new tp9(gyb.u0(gyb.X5, cybVar)));
        return vn9Var;
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
