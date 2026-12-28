// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f10 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ l10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(l10 l10Var, Context context) {
        super(context);
        this.c = l10Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        l10 l10Var = this.c;
        g10 g10Var = l10Var.U1;
        FrameLayout frameLayout = g10Var.b;
        RectF rectF = this.a;
        if (wff.c(frameLayout, this, rectF)) {
            TextView textView = l10Var.V1;
            RectF rectF2 = this.b;
            if (wff.c(textView, this, rectF2)) {
                float M = rectF2.right - nm.M(32.0f);
                float centerY = rectF2.centerY() - nm.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(nm.M(32.0f) / rectF.width(), nm.M(32.0f) / rectF.height());
                g10Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
