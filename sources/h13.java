// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h13 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new h13());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        wba wbaVar = (wba) view;
        wbaVar.w = (TLRPC.TL_help_country) kicVar.H;
        wbaVar.f();
        wbaVar.setDivider(z);
        wbaVar.c(kicVar.e, false);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.K(kicVar2);
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        wba wbaVar = new wba(context, cybVar);
        wbaVar.setBackground(null);
        return wbaVar;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.L(kicVar2);
    }
}
