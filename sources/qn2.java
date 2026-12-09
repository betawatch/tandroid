// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class qn2 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new qn2());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        view.requestLayout();
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        rn2 rn2Var = new rn2(context, iwbVar, (byte) 0);
        rn2Var.setIsSingleCell(true);
        rn2Var.setViewType(35);
        return rn2Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d;
    }

    @Override // rgc
    public final boolean f() {
        return false;
    }
}
