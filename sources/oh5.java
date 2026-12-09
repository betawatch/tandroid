// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class oh5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ qh5 b;

    public oh5(qh5 qh5Var, FrameLayout frameLayout) {
        this.b = qh5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        qh5 qh5Var = this.b;
        aj1 aj1Var = qh5Var.A0;
        if (aj1Var == null) {
            aj1Var = (aj1) qh5Var.C0(qh5Var.a0);
            qh5Var.A0 = aj1Var;
        }
        aj1Var.f.setOnClickListener(new tf5(this, (byte) 6));
    }
}
