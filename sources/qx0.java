// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class qx0 extends wp0 {
    public final /* synthetic */ ux0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx0(ux0 ux0Var, Context context, stb stbVar) {
        super(context, stbVar);
        this.s = ux0Var;
    }

    @Override // wp0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.f0 && ol.P1() && !ol.E && !ol.O1()) {
            Point point = ol.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
