// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class g64 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new g64());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        h64 h64Var = (h64) view;
        h64Var.n = (cnc) kicVar.H;
        h64Var.r = kicVar;
        h64Var.b(kicVar.A, false);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new h64(context, cybVar);
    }
}
