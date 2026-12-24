// default package

import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ql5 extends mo5 {
    public final /* synthetic */ tl5 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ql5(tl5 tl5Var, LaunchActivity launchActivity) {
        super(launchActivity);
        this.k0 = tl5Var;
    }

    @Override // mo5
    public final void d(mo5 mo5Var) {
        yl5 yl5Var = this.k0.Q;
        yl5 yl5Var2 = yl5.r5;
        yl5Var.w1(mo5Var);
    }

    @Override // mo5, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (cn.S1()) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(420.0f), View.MeasureSpec.getSize(i)), TLObject.FLAG_30), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }
}
