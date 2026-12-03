// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class t3a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ v3a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t3a(v3a v3aVar, Activity activity) {
        super(activity);
        this.b = v3aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v3a v3aVar = this.b;
        RectF rectF = v3aVar.S;
        if (view == v3aVar.O || view == v3aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, ol.S1(v3aVar.U, 0.0f, v3aVar.s), getWidth(), ol.S1(v3aVar.V, getHeight(), v3aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != v3aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + v3aVar.O.getX(), rectF.centerY() + v3aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, ol.S1(v3aVar.U, 0.0f, v3aVar.s), getWidth(), ol.S1(v3aVar.V, getHeight(), v3aVar.s));
        canvas.translate(-v3aVar.Q.getX(), -v3aVar.Q.getY());
        canvas.translate(v3aVar.O.getX() + rectF.left, v3aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / v3aVar.Q.getMeasuredWidth(), rectF.height() / v3aVar.Q.getMeasuredHeight(), v3aVar.Q.getX(), v3aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
