// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class b81 extends View implements h0c {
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
        rectF.set(0.0f, 0.0f, this.d.f(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, bm.M(3.0f), bm.M(3.0f), this.a);
    }

    @Override // h0c
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = p0c.H6;
            paint.setColor(p0c.v0(null, i, false));
            this.b.setColor(p0c.p1(0.2f, p0c.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
