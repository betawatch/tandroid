// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class cg6 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new cg6());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((dg6) view).set((ig6) kicVar.H);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        dg6 dg6Var = new dg6(i, context, false);
        dg6Var.setLayoutParams(new tg9(-2, -2));
        return dg6Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.H == kicVar2.H;
    }
}
