// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class by0 extends iq0 {
    public final /* synthetic */ fy0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public by0(fy0 fy0Var, Context context, ayb aybVar) {
        super(context, aybVar);
        this.s = fy0Var;
    }

    @Override // iq0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && bm.R1() && !bm.E && !bm.Q1()) {
            Point point = bm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
