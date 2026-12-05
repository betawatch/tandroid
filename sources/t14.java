// default package

import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t14 implements View.OnFocusChangeListener {
    public final /* synthetic */ s44 a;

    public t14(s44 s44Var) {
        this.a = s44Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = pl.G0();
            s44 s44Var = this.a;
            s44Var.X0 = G0;
            sw6.d0(s44Var.d1).O(s44Var.X0, false);
        }
    }
}
