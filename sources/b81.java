// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class b81 extends View implements bwb {
    public Paint a;
    public Paint b;
    public float c;
    public fn d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = am.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.e(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, am.M(3.0f), am.M(3.0f), this.a);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = jwb.N6;
            paint.setColor(jwb.x0(null, i, false));
            this.b.setColor(jwb.r1(0.2f, jwb.x0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
