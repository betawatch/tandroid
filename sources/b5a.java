// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class b5a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ d5a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b5a(d5a d5aVar, Activity activity) {
        super(activity);
        this.b = d5aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d5a d5aVar = this.b;
        RectF rectF = d5aVar.S;
        if (view == d5aVar.O || view == d5aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, pl.T1(d5aVar.U, 0.0f, d5aVar.s), getWidth(), pl.T1(d5aVar.V, getHeight(), d5aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != d5aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + d5aVar.O.getX(), rectF.centerY() + d5aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, pl.T1(d5aVar.U, 0.0f, d5aVar.s), getWidth(), pl.T1(d5aVar.V, getHeight(), d5aVar.s));
        canvas.translate(-d5aVar.Q.getX(), -d5aVar.Q.getY());
        canvas.translate(d5aVar.O.getX() + rectF.left, d5aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / d5aVar.Q.getMeasuredWidth(), rectF.height() / d5aVar.Q.getMeasuredHeight(), d5aVar.Q.getX(), d5aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
