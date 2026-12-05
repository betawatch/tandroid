// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sba extends ee9 {
    public final PointF a = new PointF();
    public final /* synthetic */ tba b;

    public sba(tba tbaVar) {
        this.b = tbaVar;
    }

    @Override // ee9
    public final void f(Canvas canvas, RecyclerView recyclerView) {
        float f;
        vta vtaVar;
        float height = recyclerView.getHeight();
        float width = recyclerView.getWidth();
        tba tbaVar = this.b;
        oba obaVar = tbaVar.k2;
        nba nbaVar = tbaVar.Y1;
        td9 td9Var = tbaVar.j1;
        PointF pointF = this.a;
        float f2 = 0.0f;
        if (pqc.b(nbaVar, td9Var, pointF)) {
            float f3 = pointF.x;
            height = Math.min(height, pointF.y);
            f2 = Math.max(0.0f, pointF.y + nbaVar.getMeasuredHeight());
            f = f3;
            width = nbaVar.getMeasuredWidth() + f3;
        } else {
            f = 0.0f;
        }
        if (pqc.b(obaVar, td9Var, pointF)) {
            height = Math.min(height, pointF.y);
            f2 = Math.max(f2, pointF.y + obaVar.getMeasuredHeight() + pl.M(12.0f));
        }
        if (height >= f2 || (vtaVar = nbaVar.M) == null) {
            return;
        }
        float height2 = (f2 - height) / vtaVar.getHeight();
        canvas.save();
        canvas.clipRect(f, height, width, f2);
        canvas.translate(f, height);
        canvas.scale(height2, height2);
        nbaVar.M.draw(canvas);
        canvas.restore();
    }
}
