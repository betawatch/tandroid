// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class eg5 extends si5 {
    public final /* synthetic */ hg5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg5(hg5 hg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = hg5Var;
    }

    @Override // si5
    public final void d(si5 si5Var) {
        mg5 mg5Var = this.k0.Q;
        mg5 mg5Var2 = mg5.r5;
        mg5Var.w1(si5Var);
    }

    @Override // si5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (nm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
