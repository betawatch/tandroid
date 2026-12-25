// default package

import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ko5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final /* synthetic */ FrameLayout a;
    public final /* synthetic */ mo5 b;

    public ko5(mo5 mo5Var, FrameLayout frameLayout) {
        this.b = mo5Var;
        this.a = frameLayout;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        mo5 mo5Var = this.b;
        rk1 rk1Var = mo5Var.D0;
        if (rk1Var == null) {
            rk1Var = (rk1) mo5Var.K0(mo5Var.d0);
            mo5Var.D0 = rk1Var;
        }
        rk1Var.f.setOnClickListener(new w75(this, (byte) 9));
    }
}
