// default package

import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class l54 implements View.OnFocusChangeListener {
    public final /* synthetic */ i84 a;

    public l54(i84 i84Var) {
        this.a = i84Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = cm.G0();
            i84 i84Var = this.a;
            i84Var.a1 = G0;
            l47.d0(i84Var.g1).O(i84Var.a1, false);
        }
    }
}
