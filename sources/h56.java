// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h56 extends v38 {
    private Path p3;
    public final /* synthetic */ bl8 q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h56(bl8 bl8Var, Context context) {
        super(context);
        this.q3 = bl8Var;
        this.p3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.q3.getBarView();
        RectF rectF = bm.P;
        rectF.set(bm.X1(r0.o1, barView.getLeft() - getLeft(), 0), bm.X1(r0.o1, barView.getTop() - getTop(), 0), bm.X1(r0.o1, barView.getRight() - getLeft(), getWidth()), bm.X1(r0.o1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, bm.M(32.0f), bm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
