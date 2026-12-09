// default package

import android.content.Context;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class sd9 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new sd9());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        yb7 yb7Var = (yb7) view;
        yb7Var.a((TLObject) sgcVar.H, sgcVar.A, true);
        yb7Var.setOnClickListener(sgcVar.E);
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.C == sgcVar2.C;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        yb7 yb7Var = new yb7(context);
        yb7Var.setBackground(nwb.M0(false));
        return yb7Var;
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.C == sgcVar2.C;
    }
}
