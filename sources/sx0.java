// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class sx0 extends zp0 {
    public final /* synthetic */ wx0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sx0(wx0 wx0Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.s = wx0Var;
    }

    @Override // zp0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && hm.O1() && !hm.E && !hm.N1()) {
            Point point = hm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
