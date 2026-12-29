// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class gg5 extends ui5 {
    public final /* synthetic */ jg5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gg5(jg5 jg5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = jg5Var;
    }

    @Override // ui5
    public final void d(ui5 ui5Var) {
        og5 og5Var = this.k0.Q;
        og5 og5Var2 = og5.r5;
        og5Var.w1(ui5Var);
    }

    @Override // ui5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (nm.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
