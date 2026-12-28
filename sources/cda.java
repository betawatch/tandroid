// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cda extends uf9 {
    public final PointF a = new PointF();
    public final /* synthetic */ dda b;

    public cda(dda ddaVar) {
        this.b = ddaVar;
    }

    @Override // uf9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        wua wuaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        dda ddaVar = this.b;
        yca ycaVar = ddaVar.n2;
        xca xcaVar = ddaVar.b2;
        kf9 kf9Var = ddaVar.m1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (wff.b(xcaVar, kf9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + xcaVar.getMeasuredHeight());
            f = f3;
            width = xcaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (wff.b(ycaVar, kf9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + ycaVar.getMeasuredHeight() + nm.M(12.0f));
        }
        if (height >= f2 || (wuaVar = xcaVar.P) == null) {
            return;
        }
        float height2 = (f2 - height) / wuaVar.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        xcaVar.P.draw(canvas);
        canvas.restore();
    }
}
