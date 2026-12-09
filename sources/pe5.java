// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pe5 extends mh5 {
    public final /* synthetic */ se5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pe5(se5 se5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = se5Var;
    }

    @Override // mh5
    public final void d(mh5 mh5Var) {
        xe5 xe5Var = this.h0.N;
        xe5 xe5Var2 = xe5.o5;
        xe5Var.v1(mh5Var);
    }

    @Override // mh5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
