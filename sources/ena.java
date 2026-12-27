// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ena extends zo9 {
    public final PointF a = new PointF();
    public final /* synthetic */ fna b;

    public ena(fna fnaVar) {
        this.b = fnaVar;
    }

    @Override // zo9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        y5b y5bVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        fna fnaVar = this.b;
        ana anaVar = fnaVar.n2;
        zma zmaVar = fnaVar.b2;
        oo9 oo9Var = fnaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (ipe.b(zmaVar, oo9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + zmaVar.getMeasuredHeight());
            f = f3;
            width = zmaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (ipe.b(anaVar, oo9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + anaVar.getMeasuredHeight() + an.M(12.0f));
        }
        if (height >= f2 || (y5bVar = zmaVar.P) == null) {
            return;
        }
        float height2 = (f2 - height) / y5bVar.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        zmaVar.P.draw(canvas);
        canvas.restore();
    }
}
