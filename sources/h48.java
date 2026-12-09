// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class h48 extends y28 {
    private Path p3;
    public final /* synthetic */ kjb q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h48(kjb kjbVar, Context context) {
        super(context);
        this.q3 = kjbVar;
        this.p3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.q3.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(r0.d1, barView.getLeft() - getLeft(), 0), bm.X1(r0.d1, barView.getTop() - getTop(), 0), bm.X1(r0.d1, barView.getRight() - getLeft(), getWidth()), bm.X1(r0.d1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
