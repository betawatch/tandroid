// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jz0 extends tr0 {
    public final /* synthetic */ nz0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz0(nz0 nz0Var, Context context, krd krdVar) {
        super(context, krdVar);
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
