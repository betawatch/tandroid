// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hl5 extends do5 {
    public final /* synthetic */ kl5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hl5(kl5 kl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = kl5Var;
    }

    @Override // do5
    public final void d(do5 do5Var) {
        pl5 pl5Var = this.k0.Q;
        pl5 pl5Var2 = pl5.r5;
        pl5Var.w1(do5Var);
    }

    @Override // do5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (an.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(an.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
