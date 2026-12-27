// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class u10 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ a20 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u10(a20 a20Var, Context context) {
        super(context);
        this.c = a20Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        a20 a20Var = this.c;
        v10 v10Var = a20Var.U1;
        FrameLayout frameLayout = v10Var.b;
        RectF rectF = this.a;
        if (ipe.c(frameLayout, this, rectF)) {
            TextView textView = a20Var.V1;
            RectF rectF2 = this.b;
            if (ipe.c(textView, this, rectF2)) {
                float M = rectF2.right - an.M(32.0f);
                float centerY = rectF2.centerY() - an.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(an.M(32.0f) / rectF.width(), an.M(32.0f) / rectF.height());
                v10Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
