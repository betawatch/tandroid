// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class p91 extends View implements hrd {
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

    @Override // hrd
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = ord.H6;
            paint.setColor(ord.v0(null, i, false));
            this.b.setColor(ord.q1(0.2f, ord.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
