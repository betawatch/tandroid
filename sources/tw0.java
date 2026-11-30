// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class tw0 extends zo0 {
    public final /* synthetic */ xw0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tw0(xw0 xw0Var, Context context, trb trbVar) {
        super(context, trbVar);
        this.s = xw0Var;
    }

    @Override // zo0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && hl.P1() && !hl.E && !hl.O1()) {
            Point point = hl.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
