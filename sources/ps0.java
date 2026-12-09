// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class ps0 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new ps0());
    }

    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        qs0 qs0Var = (qs0) view;
        fdc fdcVar = (fdc) sgcVar.H;
        qs0Var.a.setText(fdcVar.b);
        qs0Var.b.setText(fdcVar.c);
        if (qs0Var.c != z) {
            qs0Var.invalidate();
        }
        qs0Var.c = z;
        qs0Var.setWillNotDraw(!z);
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new qs0(context);
    }
}
