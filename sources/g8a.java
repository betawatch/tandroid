// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g8a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ i8a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g8a(i8a i8aVar, Activity activity) {
        super(activity);
        this.b = i8aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i8a i8aVar = this.b;
        RectF rectF = i8aVar.V;
        if (view == i8aVar.R || view == i8aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, nm.V1(i8aVar.Y, 0.0f, i8aVar.s), getWidth(), nm.V1(i8aVar.Z, getHeight(), i8aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != i8aVar.T) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        if (i8aVar.X == null) {
            this.a.rewind();
            this.a.addCircle(rectF.centerX() + i8aVar.R.getX(), rectF.centerY() + i8aVar.R.getY(), rectF.width() / 2.0f, Path.Direction.CW);
            canvas.clipPath(this.a);
        }
        canvas.clipRect(0.0f, nm.V1(i8aVar.Y, 0.0f, i8aVar.s), getWidth(), nm.V1(i8aVar.Z, getHeight(), i8aVar.s));
        canvas.translate(-i8aVar.T.getX(), -i8aVar.T.getY());
        canvas.translate(i8aVar.R.getX() + rectF.left, i8aVar.R.getY() + rectF.top);
        canvas.scale(rectF.width() / i8aVar.T.getMeasuredWidth(), rectF.height() / i8aVar.T.getMeasuredHeight(), i8aVar.T.getX(), i8aVar.T.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
