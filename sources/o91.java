// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class o91 extends View implements ypd {
    public Paint a;
    public Paint b;
    public float c;
    public go d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.f(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), this.a);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = fqd.H6;
            paint.setColor(fqd.v0(null, i, false));
            this.b.setColor(fqd.q1(0.2f, fqd.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
