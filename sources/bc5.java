// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class bc5 extends af5 {
    public final /* synthetic */ ec5 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bc5(ec5 ec5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.h0 = ec5Var;
    }

    @Override // af5
    public final void d(af5 af5Var) {
        jc5 jc5Var = this.h0.N;
        jc5 jc5Var2 = jc5.o5;
        jc5Var.v1(af5Var);
    }

    @Override // af5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (gl.P1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
