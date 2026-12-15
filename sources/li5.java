// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class li5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ ni5 b;

    public li5(ni5 ni5Var, FrameLayout frameLayout) {
        this.b = ni5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        ni5 ni5Var = this.b;
        bj1 bj1Var = ni5Var.A0;
        if (bj1Var == null) {
            bj1Var = (bj1) ni5Var.D0(ni5Var.a0);
            ni5Var.A0 = bj1Var;
        }
        bj1Var.f.setOnClickListener(new qg5(this, (byte) 6));
    }
}
