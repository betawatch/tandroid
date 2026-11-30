// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class de5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ fe5 b;

    public de5(fe5 fe5Var, FrameLayout frameLayout) {
        this.b = fe5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        fe5 fe5Var = this.b;
        rh1 rh1Var = fe5Var.A0;
        if (rh1Var == null) {
            rh1Var = (rh1) fe5Var.B0(fe5Var.a0);
            fe5Var.A0 = rh1Var;
        }
        rh1Var.f.setOnClickListener(new uc5(this, (byte) 4));
    }
}
