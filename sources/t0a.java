// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t0a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ v0a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0a(v0a v0aVar, Activity activity) {
        super(activity);
        this.b = v0aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v0a v0aVar = this.b;
        RectF rectF = v0aVar.S;
        if (view == v0aVar.O || view == v0aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, gl.S1(v0aVar.U, 0.0f, v0aVar.s), getWidth(), gl.S1(v0aVar.V, getHeight(), v0aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != v0aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + v0aVar.O.getX(), rectF.centerY() + v0aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, gl.S1(v0aVar.U, 0.0f, v0aVar.s), getWidth(), gl.S1(v0aVar.V, getHeight(), v0aVar.s));
        canvas.translate(-v0aVar.Q.getX(), -v0aVar.Q.getY());
        canvas.translate(v0aVar.O.getX() + rectF.left, v0aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / v0aVar.Q.getMeasuredWidth(), rectF.height() / v0aVar.Q.getMeasuredHeight(), v0aVar.Q.getX(), v0aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
