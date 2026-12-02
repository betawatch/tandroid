// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o26 extends e08 {
    private Path o3;
    public final /* synthetic */ kh8 p3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o26(kh8 kh8Var, Context context) {
        super(context);
        this.p3 = kh8Var;
        this.o3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.p3.getBarView();
        RectF rectF = ol.P;
        rectF.set(ol.V1(r0.H1, barView.getLeft() - getLeft(), 0), ol.V1(r0.H1, barView.getTop() - getTop(), 0), ol.V1(r0.H1, barView.getRight() - getLeft(), getWidth()), ol.V1(r0.H1, barView.getBottom() - getTop(), getHeight()));
        this.o3.rewind();
        this.o3.addRoundRect(rectF, ol.M(32.0f), ol.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.o3);
        super.draw(canvas);
        canvas.restore();
    }
}
