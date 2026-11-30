// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class t61 extends View implements hqb {
    public Paint a;
    public Paint b;
    public float c;
    public lm d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, gl.M(3.0f), gl.M(3.0f), this.a);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = pqb.N6;
            paint.setColor(pqb.w0(null, i, false));
            this.b.setColor(pqb.p1(0.2f, pqb.w0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
