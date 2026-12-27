// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class do5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ fo5 b;

    public do5(fo5 fo5Var, FrameLayout frameLayout) {
        this.b = fo5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        fo5 fo5Var = this.b;
        mk1 mk1Var = fo5Var.D0;
        if (mk1Var == null) {
            mk1Var = (mk1) fo5Var.K0(fo5Var.d0);
            fo5Var.D0 = mk1Var;
        }
        mk1Var.f.setOnClickListener(new s75(this, (byte) 9));
    }
}
