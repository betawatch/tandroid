// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class d3a extends FrameLayout {
    private final Path a;
    public final /* synthetic */ f3a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3a(f3a f3aVar, Activity activity) {
        super(activity);
        this.b = f3aVar;
        this.a = new Path();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f3a f3aVar = this.b;
        RectF rectF = f3aVar.S;
        if (view == f3aVar.O || view == f3aVar.y) {
            canvas.save();
            canvas.clipRect(0.0f, gl.S1(f3aVar.U, 0.0f, f3aVar.s), getWidth(), gl.S1(f3aVar.V, getHeight(), f3aVar.s));
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != f3aVar.Q) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        this.a.rewind();
        this.a.addCircle(rectF.centerX() + f3aVar.O.getX(), rectF.centerY() + f3aVar.O.getY(), rectF.width() / 2.0f, Path.Direction.CW);
        canvas.clipPath(this.a);
        canvas.clipRect(0.0f, gl.S1(f3aVar.U, 0.0f, f3aVar.s), getWidth(), gl.S1(f3aVar.V, getHeight(), f3aVar.s));
        canvas.translate(-f3aVar.Q.getX(), -f3aVar.Q.getY());
        canvas.translate(f3aVar.O.getX() + rectF.left, f3aVar.O.getY() + rectF.top);
        canvas.scale(rectF.width() / f3aVar.Q.getMeasuredWidth(), rectF.height() / f3aVar.Q.getMeasuredHeight(), f3aVar.Q.getX(), f3aVar.Q.getY());
        boolean drawChild2 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild2;
    }
}
