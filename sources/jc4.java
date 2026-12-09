// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class jc4 extends rgc {
    public static final /* synthetic */ int b = 0;

    static {
        rgc.h(new jc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // rgc
    public final void b(View view, sgc sgcVar, boolean z, bic bicVar, gic gicVar) {
        qc4 qc4Var = (qc4) view;
        qc4Var.b0 = z;
        qc4Var.setHost(gicVar instanceof mc4 ? (mc4) gicVar : null);
        if (qc4Var.J0 != 0.0f) {
            qc4Var.J0 = 0.0f;
            qc4Var.invalidate();
        }
        qc4Var.setScrimHidden(false);
        qc4Var.x((pa7) sgcVar.H, (ArrayList) sgcVar.I);
        qc4Var.invalidate();
    }

    @Override // rgc
    public final boolean c(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.H == sgcVar2.H && Objects.equals(sgcVar.I, sgcVar2.I) && sgcVar.j == sgcVar2.j;
    }

    @Override // rgc
    public final View d(Context context, hf9 hf9Var, int i, iwb iwbVar) {
        return new qc4(i, iwbVar, context);
    }

    @Override // rgc
    public final boolean e(sgc sgcVar, sgc sgcVar2) {
        return sgcVar.d == sgcVar2.d && sgcVar.C == sgcVar2.C;
    }
}
