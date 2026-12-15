// default package

import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class n24 implements View.OnFocusChangeListener {
    public final /* synthetic */ m54 a;

    public n24(m54 m54Var) {
        this.a = m54Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = bm.G0();
            m54 m54Var = this.a;
            m54Var.X0 = G0;
            my6.d0(m54Var.d1).O(m54Var.X0, false);
        }
    }
}
