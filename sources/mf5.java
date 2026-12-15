// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class mf5 extends ji5 {
    public final /* synthetic */ pf5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mf5(pf5 pf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = pf5Var;
    }

    @Override // ji5
    public final void d(ji5 ji5Var) {
        uf5 uf5Var = this.h0.N;
        uf5 uf5Var2 = uf5.o5;
        uf5Var.v1(ji5Var);
    }

    @Override // ji5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
