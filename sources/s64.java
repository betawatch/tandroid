// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class s64 implements View.OnFocusChangeListener {
    public final /* synthetic */ p94 a;

    public s64(p94 p94Var) {
        this.a = p94Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        if (z) {
            String[] H0 = cn.H0();
            p94 p94Var = this.a;
            p94Var.a1 = H0;
            x57.e0(p94Var.g1).P(p94Var.a1, false);
        }
    }
}
