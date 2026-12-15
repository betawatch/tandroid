// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ji5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ li5 b;

    public ji5(li5 li5Var, FrameLayout frameLayout) {
        this.b = li5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        li5 li5Var = this.b;
        bj1 bj1Var = li5Var.A0;
        if (bj1Var == null) {
            bj1Var = (bj1) li5Var.D0(li5Var.a0);
            li5Var.A0 = bj1Var;
        }
        bj1Var.f.setOnClickListener(new og5(this, (byte) 6));
    }
}
