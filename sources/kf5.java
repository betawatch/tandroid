// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class kf5 extends hi5 {
    public final /* synthetic */ nf5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf5(nf5 nf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = nf5Var;
    }

    @Override // hi5
    public final void d(hi5 hi5Var) {
        sf5 sf5Var = this.h0.N;
        sf5 sf5Var2 = sf5.o5;
        sf5Var.v1(hi5Var);
    }

    @Override // hi5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
