// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class pf5 extends mi5 {
    public final /* synthetic */ sf5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pf5(sf5 sf5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = sf5Var;
    }

    @Override // mi5
    public final void d(mi5 mi5Var) {
        xf5 xf5Var = this.h0.N;
        xf5 xf5Var2 = xf5.o5;
        xf5Var.v1(mi5Var);
    }

    @Override // mi5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (bm.R1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
