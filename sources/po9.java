// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class po9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new po9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        ((qo9) view).c = (wl0) kicVar.H;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new qo9(context, cybVar);
    }

    @Override // jic
    public final boolean f() {
        return false;
    }
}
