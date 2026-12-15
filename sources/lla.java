// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class lla extends jic {
    public static final /* synthetic */ int b = 0;

    static {
        jic.h(new lla());
    }

    @Override // jic
    public final void b(View view, kic kicVar, boolean z, vjc vjcVar, akc akcVar) {
        Object obj = kicVar.H;
        if (obj instanceof l19) {
            l19 l19Var = (l19) obj;
            ((nla) view).b(kicVar.m, l19Var.d, l19Var.e, z);
        } else if (obj instanceof aj7) {
            ((nla) view).a(kicVar.m, ((aj7) obj).b, true, z);
        }
    }

    @Override // jic
    public final View d(Context context, gg9 gg9Var, int i, cyb cybVar) {
        return new nla(context);
    }
}
