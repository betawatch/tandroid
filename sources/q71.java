// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class q71 extends View implements otb {
    public Paint a;
    public Paint b;
    public float c;
    public tm d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = ol.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, ol.M(3.0f), ol.M(3.0f), this.a);
    }

    @Override // otb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = wtb.N6;
            paint.setColor(wtb.w0(null, i, false));
            this.b.setColor(wtb.p1(0.2f, wtb.w0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}
