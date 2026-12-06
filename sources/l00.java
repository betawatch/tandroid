// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class l00 extends FrameLayout {
    public final RectF a;
    public final RectF b;
    public final /* synthetic */ r00 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l00(r00 r00Var, Context context) {
        super(context);
        this.c = r00Var;
        this.a = new RectF();
        this.b = new RectF();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        r00 r00Var = this.c;
        m00 m00Var = r00Var.R1;
        FrameLayout frameLayout = m00Var.b;
        RectF rectF = this.a;
        if (wqc.c(frameLayout, this, rectF)) {
            TextView textView = r00Var.S1;
            RectF rectF2 = this.b;
            if (wqc.c(textView, this, rectF2)) {
                float M = rectF2.right - ul.M(32.0f);
                float centerY = rectF2.centerY() - ul.M(16.0f);
                if (rectF.isEmpty()) {
                    return;
                }
                canvas.save();
                canvas.translate(M, centerY);
                canvas.scale(ul.M(32.0f) / rectF.width(), ul.M(32.0f) / rectF.height());
                m00Var.b.draw(canvas);
                canvas.restore();
            }
        }
    }
}
