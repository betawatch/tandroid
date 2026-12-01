// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class cf5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ ef5 b;

    public cf5(ef5 ef5Var, FrameLayout frameLayout) {
        this.b = ef5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ef5 ef5Var = this.b;
        di1 di1Var = ef5Var.A0;
        if (di1Var == null) {
            di1Var = (di1) ef5Var.B0(ef5Var.a0);
            ef5Var.A0 = di1Var;
        }
        di1Var.f.setOnClickListener(new td5(this, (byte) 4));
    }
}
