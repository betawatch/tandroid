// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ml5 extends io5 {
    public final /* synthetic */ pl5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ml5(pl5 pl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = pl5Var;
    }

    @Override // io5
    public final void d(io5 io5Var) {
        ul5 ul5Var = this.k0.Q;
        ul5 ul5Var2 = ul5.r5;
        ul5Var.w1(io5Var);
    }

    @Override // io5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (cn.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
