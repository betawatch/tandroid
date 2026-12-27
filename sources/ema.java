// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ema extends ao9 {
    public final PointF a = new PointF();
    public final /* synthetic */ fma b;

    public ema(fma fmaVar) {
        this.b = fmaVar;
    }

    @Override // ao9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        z4b z4bVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        fma fmaVar = this.b;
        ama amaVar = fmaVar.n2;
        zla zlaVar = fmaVar.b2;
        pn9 pn9Var = fmaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (tne.b(zlaVar, pn9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + zlaVar.getMeasuredHeight());
            f = f3;
            width = zlaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (tne.b(amaVar, pn9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + amaVar.getMeasuredHeight() + an.M(12.0f));
        }
        if (height >= f2 || (z4bVar = zlaVar.P) == null) {
            return;
        }
        float height2 = (f2 - height) / z4bVar.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        zlaVar.P.draw(canvas);
        canvas.restore();
    }
}
