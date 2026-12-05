// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class fd5 extends cg5 {
    public final /* synthetic */ id5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd5(id5 id5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = id5Var;
    }

    @Override // cg5
    public final void d(cg5 cg5Var) {
        nd5 nd5Var = this.h0.N;
        nd5 nd5Var2 = nd5.o5;
        nd5Var.v1(cg5Var);
    }

    @Override // cg5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pl.Q1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
