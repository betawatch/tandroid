// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class s3a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ u3a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3a(u3a u3aVar, Activity activity) {
        super(activity);
        this.b = u3aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u3a u3aVar = this.b;
        RectF rectF = u3aVar.S;
        if (view == u3aVar.O || view == u3aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, ol.S1(u3aVar.U, 0.0f, u3aVar.s), getWidth(), ol.S1(u3aVar.V, getHeight(), u3aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != u3aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + u3aVar.O.getX(), rectF.centerY() + u3aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, ol.S1(u3aVar.U, 0.0f, u3aVar.s), getWidth(), ol.S1(u3aVar.V, getHeight(), u3aVar.s));
        canvas.translate(-u3aVar.Q.getX(), -u3aVar.Q.getY());
        canvas.translate(u3aVar.O.getX() + rectF.left, u3aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / u3aVar.Q.getMeasuredWidth(), rectF.height() / u3aVar.Q.getMeasuredHeight(), u3aVar.Q.getX(), u3aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
