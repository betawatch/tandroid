// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class jy0 extends vq0 {
    public final /* synthetic */ ny0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jy0(ny0 ny0Var, Context context, ule uleVar) {
        super(context, uleVar);
        this.s = ny0Var;
    }

    @Override // vq0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && nm.S1() && !nm.E && !nm.R1()) {
            Point point = nm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
