// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class q00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ w00 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q00(w00 w00Var, Context context) {
        super(context);
        this.c = w00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        w00 w00Var = this.c;
        r00 r00Var = w00Var.R1;
        FrameLayout frameLayout = r00Var.b;
        RectF rectF = this.a;
        if (ktc.c(frameLayout, this, rectF)) {
            TextView textView = w00Var.S1;
            RectF rectF2 = this.b;
            if (ktc.c(textView, this, rectF2)) {
                float M = rectF2.right - bm.M(32.0f);
                float centerY = rectF2.centerY() - bm.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(bm.M(32.0f) / rectF.width(), bm.M(32.0f) / rectF.height());
                r00Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
