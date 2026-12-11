// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v38 extends m28 {
    private Path p3;
    public final /* synthetic */ fjb q3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v38(fjb fjbVar, Context context) {
        super(context);
        this.q3 = fjbVar;
        this.p3 = new Path();
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final void draw(Canvas canvas) {
        ViewGroup barView;
        barView = this.q3.getBarView();
        RectF rectF = am.P;
        rectF.set(am.X1(r0.d1, barView.getLeft() - getLeft(), 0), am.X1(r0.d1, barView.getTop() - getTop(), 0), am.X1(r0.d1, barView.getRight() - getLeft(), getWidth()), am.X1(r0.d1, barView.getBottom() - getTop(), getHeight()));
        this.p3.rewind();
        this.p3.addRoundRect(rectF, am.M(32.0f), am.M(32.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.p3);
        super.draw(canvas);
        canvas.restore();
    }
}
