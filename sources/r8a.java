// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r8a extends db9 {
    public final PointF a = new PointF();
    public final /* synthetic */ s8a b;

    public r8a(s8a s8aVar) {
        this.b = s8aVar;
    }

    @Override // db9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        eu8 eu8Var;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        s8a s8aVar = this.b;
        n8a n8aVar = s8aVar.o2;
        m8a m8aVar = s8aVar.c2;
        ra9 ra9Var = s8aVar.n1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (xmc.b(m8aVar, ra9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + m8aVar.getMeasuredHeight());
            f = f3;
            width = m8aVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (xmc.b(n8aVar, ra9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + n8aVar.getMeasuredHeight() + hl.M(12.0f));
        }
        if (height >= f2 || (eu8Var = m8aVar.M) == null) {
            return;
        }
        float height2 = (f2 - height) / eu8Var.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        m8aVar.M.draw(canvas);
        canvas.restore();
    }
}
