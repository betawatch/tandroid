// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class q71 extends View implements ptb {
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

    @Override // ptb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = xtb.N6;
            paint.setColor(xtb.w0(null, i, false));
            this.b.setColor(xtb.p1(0.2f, xtb.w0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
