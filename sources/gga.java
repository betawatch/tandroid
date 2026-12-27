// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gga extends FrameLayout {
    private final Path a;
    public final /* synthetic */ iga b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gga(iga igaVar, Activity activity) {
        super(activity);
        this.b = igaVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        iga igaVar = this.b;
        RectF rectF = igaVar.V;
        if (view == igaVar.R || view == igaVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, an.V1(igaVar.Y, 0.0f, igaVar.s), getWidth(), an.V1(igaVar.Z, getHeight(), igaVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != igaVar.T) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (igaVar.X == null) {
            this.a.rewind();
            this.a.addCircle(rectF.centerX() + igaVar.R.getX(), rectF.centerY() + igaVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        canvas.clipRect(0.0f, an.V1(igaVar.Y, 0.0f, igaVar.s), getWidth(), an.V1(igaVar.Z, getHeight(), igaVar.s));
        canvas.translate(-igaVar.T.getX(), -igaVar.T.getY());
        canvas.translate(igaVar.R.getX() + rectF.left, igaVar.R.getY() + rectF.top);
        canvas.scale(rectF.width() / igaVar.T.getMeasuredWidth(), rectF.height() / igaVar.T.getMeasuredHeight(), igaVar.T.getX(), igaVar.T.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
