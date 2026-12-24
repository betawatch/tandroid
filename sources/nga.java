// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class nga extends FrameLayout {
    private final Path a;
    public final /* synthetic */ pga b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nga(pga pgaVar, Activity activity) {
        super(activity);
        this.b = pgaVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pga pgaVar = this.b;
        RectF rectF = pgaVar.V;
        if (view == pgaVar.R || view == pgaVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, cn.V1(pgaVar.Y, 0.0f, pgaVar.s), getWidth(), cn.V1(pgaVar.Z, getHeight(), pgaVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != pgaVar.T) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (pgaVar.X == null) {
            this.a.rewind();
            this.a.addCircle(rectF.centerX() + pgaVar.R.getX(), rectF.centerY() + pgaVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        canvas.clipRect(0.0f, cn.V1(pgaVar.Y, 0.0f, pgaVar.s), getWidth(), cn.V1(pgaVar.Z, getHeight(), pgaVar.s));
        canvas.translate(-pgaVar.T.getX(), -pgaVar.T.getY());
        canvas.translate(pgaVar.R.getX() + rectF.left, pgaVar.R.getY() + rectF.top);
        canvas.scale(rectF.width() / pgaVar.T.getMeasuredWidth(), rectF.height() / pgaVar.T.getMeasuredHeight(), pgaVar.T.getX(), pgaVar.T.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
