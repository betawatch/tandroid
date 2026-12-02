// default package

import android.view.View;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class s14 implements View.OnFocusChangeListener {
    public final /* synthetic */ r44 a;

    public s14(r44 r44Var) {
        this.a = r44Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] G0 = ol.G0();
            r44 r44Var = this.a;
            r44Var.X0 = G0;
            hw6.d0(r44Var.d1).O(r44Var.X0, false);
        }
    }
}
