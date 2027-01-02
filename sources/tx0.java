// default package

import android.content.Context;
import android.graphics.Point;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class tx0 extends kq0 {
    public final /* synthetic */ xx0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx0(xx0 xx0Var, Context context, ave aveVar) {
        super(context, aveVar);
        this.s = xx0Var;
    }

    @Override // kq0, android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        if (!this.s.i0 && pm.S1() && !pm.E && !pm.R1()) {
            Point point = pm.q;
            i = View.MeasureSpec.makeMeasureSpec((int) (Math.min(point.x, point.y) * 0.8f), TLObject.FLAG_30);
        }
        super.onMeasure(i, i2);
    }
}
