// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class l81 extends View implements rle {
    public Paint a;
    public Paint b;
    public float c;
    public sn d;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), this.b);
        rectF.set(0.0f, 0.0f, this.d.f(false, this.c) * getMeasuredWidth(), getMeasuredHeight());
        canvas.drawRoundRect(rectF, nm.M(3.0f), nm.M(3.0f), this.a);
    }

    @Override // rle
    public final void updateColors() {
        try {
            Paint paint = this.a;
            int i = yle.H6;
            paint.setColor(yle.v0(null, i, false));
            this.b.setColor(yle.q1(0.2f, yle.v0(null, i, false)));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
