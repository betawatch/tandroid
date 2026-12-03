// default package

import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
            iw6.d0(s44Var.d1).O(s44Var.X0, false);
        }
    }
}
