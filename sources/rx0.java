// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class rx0 extends xp0 {
    public final /* synthetic */ vx0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx0(vx0 vx0Var, Context context, hvb hvbVar) {
        super(context, hvbVar);
        this.s = vx0Var;
    }

    @Override // xp0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && pl.Q1() && !pl.E && !pl.P1()) {
            Point point = pl.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
