// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class h7a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ j7a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7a(j7a j7aVar, Activity activity) {
        super(activity);
        this.b = j7aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j7a j7aVar = this.b;
        RectF rectF = j7aVar.S;
        if (view == j7aVar.O || view == j7aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, bm.U1(j7aVar.U, 0.0f, j7aVar.s), getWidth(), bm.U1(j7aVar.V, getHeight(), j7aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != j7aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + j7aVar.O.getX(), rectF.centerY() + j7aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, bm.U1(j7aVar.U, 0.0f, j7aVar.s), getWidth(), bm.U1(j7aVar.V, getHeight(), j7aVar.s));
        canvas.translate(-j7aVar.Q.getX(), -j7aVar.Q.getY());
        canvas.translate(j7aVar.O.getX() + rectF.left, j7aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / j7aVar.Q.getMeasuredWidth(), rectF.height() / j7aVar.Q.getMeasuredHeight(), j7aVar.Q.getX(), j7aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
