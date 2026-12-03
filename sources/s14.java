// default package

import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
