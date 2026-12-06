// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class a38 extends s18 {
    private Path p3;
    public final /* synthetic */ oib q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a38(oib oibVar, Context context) {
        super(context);
        this.q3 = oibVar;
        this.p3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.q3.getBarView();
        RectF rectF = ul.P;
        rectF.set(ul.W1(r0.d1, barView.getLeft() - getLeft(), 0), ul.W1(r0.d1, barView.getTop() - getTop(), 0), ul.W1(r0.d1, barView.getRight() - getLeft(), getWidth()), ul.W1(r0.d1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, ul.M(32.0f), ul.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
