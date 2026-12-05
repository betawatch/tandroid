// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class r71 extends View implements evb {
    public Paint a;
    public Paint b;
    public float c;
    public um d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, pl.M(3.0f), pl.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, pl.M(3.0f), pl.M(3.0f), this.a);
    }

    @Override // evb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = lvb.N6;
            paint.setColor(lvb.w0(null, i, false));
            this.b.setColor(lvb.p1(0.2f, lvb.w0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
