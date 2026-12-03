// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class l18 extends d08 {
    private Path o3;
    public final /* synthetic */ rgb p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l18(rgb rgbVar, Context context) {
        super(context);
        this.p3 = rgbVar;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = ol.P;
        rectF.set(ol.V1(r0.x1, barView.getLeft() - getLeft(), 0), ol.V1(r0.x1, barView.getTop() - getTop(), 0), ol.V1(r0.x1, barView.getRight() - getLeft(), getWidth()), ol.V1(r0.x1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, ol.M(32.0f), ol.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
