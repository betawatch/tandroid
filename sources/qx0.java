// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class qx0 extends wp0 {
    public final /* synthetic */ ux0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx0(ux0 ux0Var, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.s = ux0Var;
    }

    @Override // wp0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && ol.P1() && !ol.E && !ol.O1()) {
            Point point = ol.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
