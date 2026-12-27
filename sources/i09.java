// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class i09 extends mt {
    public ndb e;
    public Paint f;
    public float h;

    @Override // mt, android.view.View
    public final void draw(Canvas canvas) {
        int M = an.M(10.0f);
        ndb ndbVar = this.e;
        ndbVar.c.set(an.M(5.0f), an.M(5.0f), getMeasuredWidth() - an.M(5.0f), getMeasuredHeight() - an.M(5.0f));
        float f = -M;
        ndbVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        ndbVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), this.f);
        super.draw(canvas);
    }
}
