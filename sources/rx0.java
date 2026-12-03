// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class rx0 extends xp0 {
    public final /* synthetic */ vx0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rx0(vx0 vx0Var, Context context, stb stbVar) {
        super(context, stbVar);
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
