// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class r7a extends ga9 {
    public final PointF a = new PointF();
    public final /* synthetic */ s7a b;

    public r7a(s7a s7aVar) {
        this.b = s7aVar;
    }

    @Override // ga9
    public final void e(Canvas canvas, RecyclerView recyclerView) {
        float f;
        fi9 fi9Var;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        s7a s7aVar = this.b;
        n7a n7aVar = s7aVar.o2;
        m7a m7aVar = s7aVar.c2;
        u99 u99Var = s7aVar.n1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (amc.b(m7aVar, u99Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + m7aVar.getMeasuredHeight());
            f = f3;
            width = m7aVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (amc.b(n7aVar, u99Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + n7aVar.getMeasuredHeight() + hm.L(12.0f));
        }
        if (height >= f2 || (fi9Var = m7aVar.M) == null) {
            return;
        }
        float height2 = (f2 - height) / fi9Var.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        m7aVar.M.draw(canvas);
        canvas.restore();
    }
}
