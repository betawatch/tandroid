// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class e81 extends View implements vxb {
    public Paint a;
    public Paint b;
    public float c;
    public gn d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = bm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.a);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = cyb.H6;
            paint.setColor(cyb.v0(null, i, false));
            this.b.setColor(cyb.p1(0.2f, cyb.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
