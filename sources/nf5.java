// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class nf5 extends ki5 {
    public final /* synthetic */ qf5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nf5(qf5 qf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = qf5Var;
    }

    @Override // ki5
    public final void d(ki5 ki5Var) {
        vf5 vf5Var = this.h0.N;
        vf5 vf5Var2 = vf5.o5;
        vf5Var.v1(ki5Var);
    }

    @Override // ki5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
