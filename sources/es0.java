// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class es0 extends aec {
    public static final /* synthetic */ int b = 0;

    static {
        aec.h(new es0());
    }

    @Override // aec
    public final void b(View view, bec becVar, boolean z, kfc kfcVar, pfc pfcVar) {
        fs0 fs0Var = (fs0) view;
        rac racVar = (rac) becVar.H;
        fs0Var.a.setText(racVar.b);
        fs0Var.b.setText(racVar.c);
        if (fs0Var.c != z) {
            fs0Var.invalidate();
        }
        fs0Var.c = z;
        fs0Var.setWillNotDraw(!z);
    }

    @Override // aec
    public final View d(Context context, lc9 lc9Var, int i, rtb rtbVar) {
        return new fs0(context);
    }
}
