// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oi5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ qi5 b;

    public oi5(qi5 qi5Var, FrameLayout frameLayout) {
        this.b = qi5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        qi5 qi5Var = this.b;
        bj1 bj1Var = qi5Var.A0;
        if (bj1Var == null) {
            bj1Var = (bj1) qi5Var.D0(qi5Var.a0);
            qi5Var.A0 = bj1Var;
        }
        bj1Var.f.setOnClickListener(new tg5(this, (byte) 6));
    }
}
