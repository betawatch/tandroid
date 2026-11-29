// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class b1a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ d1a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1a(d1a d1aVar, Activity activity) {
        super(activity);
        this.b = d1aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d1a d1aVar = this.b;
        RectF rectF = d1aVar.S;
        if (view == d1aVar.O || view == d1aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, hm.R1(d1aVar.U, 0.0f, d1aVar.s), getWidth(), hm.R1(d1aVar.V, getHeight(), d1aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != d1aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + d1aVar.O.getX(), rectF.centerY() + d1aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, hm.R1(d1aVar.U, 0.0f, d1aVar.s), getWidth(), hm.R1(d1aVar.V, getHeight(), d1aVar.s));
        canvas.translate(-d1aVar.Q.getX(), -d1aVar.Q.getY());
        canvas.translate(d1aVar.O.getX() + rectF.left, d1aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / d1aVar.Q.getMeasuredWidth(), rectF.height() / d1aVar.Q.getMeasuredHeight(), d1aVar.Q.getX(), d1aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
