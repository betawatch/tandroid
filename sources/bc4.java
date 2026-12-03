// default package

import android.content.Context;
import android.view.View;
import j$.util.Objects;
import java.util.ArrayList;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class bc4 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new bc4());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        gc4 gc4Var = (gc4) view;
        gc4Var.R = z;
        gc4Var.setHost(pfcVar instanceof dc4 ? (dc4) pfcVar : null);
        if (gc4Var.k0 != 0.0f) {
            gc4Var.k0 = 0.0f;
            gc4Var.invalidate();
        }
        gc4Var.setScrimHidden(false);
        gc4Var.r((s87) becVar.H, (ArrayList) becVar.I);
        gc4Var.invalidate();
    }

    @Override // aec
    public final boolean c(bec becVar, bec becVar2) {
        return becVar.H == becVar2.H && Objects.equals(becVar.I, becVar2.I) && becVar.j == becVar2.j;
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new gc4(i, rtbVar, context);
    }

    @Override // aec
    public final boolean e(bec becVar, bec becVar2) {
        return becVar.d == becVar2.d && becVar.C == becVar2.C;
    }
}
