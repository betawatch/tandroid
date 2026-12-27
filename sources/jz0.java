// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class jz0 extends tr0 {
    public final /* synthetic */ nz0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz0(nz0 nz0Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.s = nz0Var;
    }

    @Override // tr0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && an.S1() && !an.E && !an.R1()) {
            Point point = an.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
