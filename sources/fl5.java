// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class fl5 extends bo5 {
    public final /* synthetic */ il5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fl5(il5 il5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = il5Var;
    }

    @Override // bo5
    public final void d(bo5 bo5Var) {
        nl5 nl5Var = this.k0.Q;
        nl5 nl5Var2 = nl5.r5;
        nl5Var.w1(bo5Var);
    }

    @Override // bo5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (an.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
