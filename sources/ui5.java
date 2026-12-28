// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ui5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ wi5 b;

    public ui5(wi5 wi5Var, FrameLayout frameLayout) {
        this.b = wi5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        wi5 wi5Var = this.b;
        cj1 cj1Var = wi5Var.D0;
        if (cj1Var == null) {
            cj1Var = (cj1) wi5Var.K0(wi5Var.d0);
            wi5Var.D0 = cj1Var;
        }
        cj1Var.f.setOnClickListener(new s35(this, (byte) 9));
    }
}
