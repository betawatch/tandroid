// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ma6 extends ia8 {
    private Path s3;
    public final /* synthetic */ sr8 t3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma6(sr8 sr8Var, Context context) {
        super(context);
        this.t3 = sr8Var;
        this.s3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.t3.getBarView();
        RectF rectF = cm.P;
        rectF.set(cm.X1(r0.r1, barView.getLeft() - getLeft(), 0), cm.X1(r0.r1, barView.getTop() - getTop(), 0), cm.X1(r0.r1, barView.getRight() - getLeft(), getWidth()), cm.X1(r0.r1, barView.getBottom() - getTop(), getHeight()));
        this.s3.rewind();
        this.s3.addRoundRect(rectF, cm.M(32.0f), cm.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.s3);
        super.draw(canvas);
        canvas.restore();
    }
}
