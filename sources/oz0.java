// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class oz0 extends yr0 {
    public final /* synthetic */ sz0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz0(sz0 sz0Var, Context context, h8c h8cVar) {
        super(context, h8cVar);
        this.s = sz0Var;
    }

    @Override // yr0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && cn.S1() && !cn.E && !cn.R1()) {
            Point point = cn.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
