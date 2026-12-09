// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fgb extends rgc {
    public static final /* synthetic */ int c = 0;
    public xs2 b;

    static {
        rgc.h(new fgb());
    }

    @Override // rgc
    public final void a(hf9 hf9Var, View view, sgc sgcVar) {
        ((ora) view).l(sgcVar != null && sgcVar.h, false);
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        ora oraVar = (ora) view;
        oraVar.k(sgcVar.w, (pa7) sgcVar.H, false);
        oraVar.i(sgcVar.e, false);
        oraVar.l(sgcVar.h, false);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        if (this.b == null) {
            this.b = new xs2(context, iwbVar);
        }
        ora oraVar = new ora(context, this.b, i);
        oraVar.x0 = true;
        oraVar.e0 = true;
        return oraVar;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.r == sgcVar2.r && sgcVar.e == sgcVar2.e && sgcVar.C == sgcVar2.C;
    }
}
