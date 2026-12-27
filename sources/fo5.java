// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class fo5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ ho5 b;

    public fo5(ho5 ho5Var, FrameLayout frameLayout) {
        this.b = ho5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ho5 ho5Var = this.b;
        nk1 nk1Var = ho5Var.D0;
        if (nk1Var == null) {
            nk1Var = (nk1) ho5Var.K0(ho5Var.d0);
            ho5Var.D0 = nk1Var;
        }
        nk1Var.f.setOnClickListener(new t75(this, (byte) 9));
    }
}
