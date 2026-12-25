// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class nz0 extends xr0 {
    public final /* synthetic */ rz0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nz0(rz0 rz0Var, Context context, z6c z6cVar) {
        super(context, z6cVar);
        this.s = rz0Var;
    }

    @Override // xr0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && cn.S1() && !cn.E && !cn.R1()) {
            Point point = cn.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
