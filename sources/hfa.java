// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class hfa extends FrameLayout {
    private final Path a;
    public final /* synthetic */ jfa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hfa(jfa jfaVar, Activity activity) {
        super(activity);
        this.b = jfaVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jfa jfaVar = this.b;
        RectF rectF = jfaVar.V;
        if (view == jfaVar.R || view == jfaVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, an.V1(jfaVar.Y, 0.0f, jfaVar.s), getWidth(), an.V1(jfaVar.Z, getHeight(), jfaVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != jfaVar.T) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (jfaVar.X == null) {
            this.a.rewind();
            this.a.addCircle(rectF.centerX() + jfaVar.R.getX(), rectF.centerY() + jfaVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        canvas.clipRect(0.0f, an.V1(jfaVar.Y, 0.0f, jfaVar.s), getWidth(), an.V1(jfaVar.Z, getHeight(), jfaVar.s));
        canvas.translate(-jfaVar.T.getX(), -jfaVar.T.getY());
        canvas.translate(jfaVar.R.getX() + rectF.left, jfaVar.R.getY() + rectF.top);
        canvas.scale(rectF.width() / jfaVar.T.getMeasuredWidth(), rectF.height() / jfaVar.T.getMeasuredHeight(), jfaVar.T.getX(), jfaVar.T.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
