// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class re9 extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new re9());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        nc7 nc7Var = (nc7) view;
        nc7Var.a((TLObject) kicVar.H, kicVar.A, true);
        nc7Var.setOnClickListener(kicVar.E);
    }

    @Override // jic
    public final boolean c(kic kicVar, kic kicVar2) {
        return kicVar.C == kicVar2.C;
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        nc7 nc7Var = new nc7(context);
        nc7Var.setBackground(gyb.K0(false));
        return nc7Var;
    }

    @Override // jic
    public final boolean e(kic kicVar, kic kicVar2) {
        return kicVar.C == kicVar2.C;
    }
}
