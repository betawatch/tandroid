// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class ex0 extends kp0 {
    public final /* synthetic */ ix0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex0(ix0 ix0Var, Context context, atb atbVar) {
        super(context, atbVar);
        this.s = ix0Var;
    }

    @Override // kp0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && gl.P1() && !gl.E && !gl.O1()) {
            Point point = gl.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
