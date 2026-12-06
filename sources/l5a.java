// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l5a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ n5a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l5a(n5a n5aVar, Activity activity) {
        super(activity);
        this.b = n5aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        n5a n5aVar = this.b;
        RectF rectF = n5aVar.S;
        if (view == n5aVar.O || view == n5aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, ul.T1(n5aVar.U, 0.0f, n5aVar.s), getWidth(), ul.T1(n5aVar.V, getHeight(), n5aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != n5aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + n5aVar.O.getX(), rectF.centerY() + n5aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, ul.T1(n5aVar.U, 0.0f, n5aVar.s), getWidth(), ul.T1(n5aVar.V, getHeight(), n5aVar.s));
        canvas.translate(-n5aVar.Q.getX(), -n5aVar.Q.getY());
        canvas.translate(n5aVar.O.getX() + rectF.left, n5aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / n5aVar.Q.getMeasuredWidth(), rectF.height() / n5aVar.Q.getMeasuredHeight(), n5aVar.Q.getX(), n5aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
