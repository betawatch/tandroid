// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class p00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ v00 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p00(v00 v00Var, Context context) {
        super(context);
        this.c = v00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        v00 v00Var = this.c;
        q00 q00Var = v00Var.R1;
        FrameLayout frameLayout = q00Var.b;
        RectF rectF = this.a;
        if (frc.c(frameLayout, this, rectF)) {
            TextView textView = v00Var.S1;
            RectF rectF2 = this.b;
            if (frc.c(textView, this, rectF2)) {
                float M = rectF2.right - am.M(32.0f);
                float centerY = rectF2.centerY() - am.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(am.M(32.0f) / rectF.width(), am.M(32.0f) / rectF.height());
                q00Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
