// default package

import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sx0 extends a {
    @Override // org.telegram.ui.ActionBar.a, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (pl.Q1() && !pl.E && !pl.P1()) {
            Point point = pl.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
