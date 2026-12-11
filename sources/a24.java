// default package

import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a24 implements View.OnFocusChangeListener {
    public final /* synthetic */ y44 a;

    public a24(y44 y44Var) {
        this.a = y44Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = am.G0();
            y44 y44Var = this.a;
            y44Var.X0 = G0;
            rx6.d0(y44Var.d1).O(y44Var.X0, false);
        }
    }
}
