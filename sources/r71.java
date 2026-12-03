// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class r71 extends View implements ptb {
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

    @Override // ptb
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = wtb.N6;
            paint.setColor(wtb.w0(null, i, false));
            this.b.setColor(wtb.p1(0.2f, wtb.w0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }
}
