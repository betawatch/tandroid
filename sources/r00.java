// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class r00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ x00 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r00(x00 x00Var, Context context) {
        super(context);
        this.c = x00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        x00 x00Var = this.c;
        s00 s00Var = x00Var.R1;
        FrameLayout frameLayout = s00Var.b;
        RectF rectF = this.a;
        if (rwc.c(frameLayout, this, rectF)) {
            TextView textView = x00Var.S1;
            RectF rectF2 = this.b;
            if (rwc.c(textView, this, rectF2)) {
                float M = rectF2.right - bm.M(32.0f);
                float centerY = rectF2.centerY() - bm.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(bm.M(32.0f) / rectF.width(), bm.M(32.0f) / rectF.height());
                s00Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
