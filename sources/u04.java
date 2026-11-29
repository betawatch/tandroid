// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u04 implements View.OnFocusChangeListener {
    public final /* synthetic */ t34 a;

    public u04(t34 t34Var) {
        this.a = t34Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] F0 = hm.F0();
            t34 t34Var = this.a;
            t34Var.X0 = F0;
            iu6.d0(t34Var.d1).O(t34Var.X0, false);
        }
    }
}
