// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        yi1 yi1Var = qh5Var.A0;
        if (yi1Var == null) {
            yi1Var = (yi1) qh5Var.D0(qh5Var.a0);
            qh5Var.A0 = yi1Var;
        }
        yi1Var.f.setOnClickListener(new tf5(this, (byte) 6));
    }
}
