// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uq2 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new uq2());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        long j = kicVar.C;
        ((vq2) view).a((int) j, (int) (j >>> 32), kicVar.k, kicVar.m, kicVar.o, kicVar.r);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new vq2(cybVar, context, false);
    }
}
