// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ofa extends FrameLayout {
    private final Path a;
    public final /* synthetic */ qfa b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ofa(qfa qfaVar, Activity activity) {
        super(activity);
        this.b = qfaVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qfa qfaVar = this.b;
        RectF rectF = qfaVar.V;
        if (view == qfaVar.R || view == qfaVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, cn.V1(qfaVar.Y, 0.0f, qfaVar.s), getWidth(), cn.V1(qfaVar.Z, getHeight(), qfaVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != qfaVar.T) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (qfaVar.X == null) {
            this.a.rewind();
            this.a.addCircle(rectF.centerX() + qfaVar.R.getX(), rectF.centerY() + qfaVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        canvas.clipRect(0.0f, cn.V1(qfaVar.Y, 0.0f, qfaVar.s), getWidth(), cn.V1(qfaVar.Z, getHeight(), qfaVar.s));
        canvas.translate(-qfaVar.T.getX(), -qfaVar.T.getY());
        canvas.translate(qfaVar.R.getX() + rectF.left, qfaVar.R.getY() + rectF.top);
        canvas.scale(rectF.width() / qfaVar.T.getMeasuredWidth(), rectF.height() / qfaVar.T.getMeasuredHeight(), qfaVar.T.getX(), qfaVar.T.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
