// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class e7a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ g7a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e7a(g7a g7aVar, Activity activity) {
        super(activity);
        this.b = g7aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        g7a g7aVar = this.b;
        RectF rectF = g7aVar.S;
        if (view == g7aVar.O || view == g7aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, bm.U1(g7aVar.U, 0.0f, g7aVar.s), getWidth(), bm.U1(g7aVar.V, getHeight(), g7aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != g7aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + g7aVar.O.getX(), rectF.centerY() + g7aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, bm.U1(g7aVar.U, 0.0f, g7aVar.s), getWidth(), bm.U1(g7aVar.V, getHeight(), g7aVar.s));
        canvas.translate(-g7aVar.Q.getX(), -g7aVar.Q.getY());
        canvas.translate(g7aVar.O.getX() + rectF.left, g7aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / g7aVar.Q.getMeasuredWidth(), rectF.height() / g7aVar.Q.getMeasuredHeight(), g7aVar.Q.getX(), g7aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
