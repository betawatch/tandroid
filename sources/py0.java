// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class py0 extends yq0 {
    public final /* synthetic */ ty0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public py0(ty0 ty0Var, Context context, f6c f6cVar) {
        super(context, f6cVar);
        this.s = ty0Var;
    }

    @Override // yq0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && cm.R1() && !cm.E && !cm.Q1()) {
            Point point = cm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
