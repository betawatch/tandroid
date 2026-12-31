// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sp8 extends at {
    public fya e;
    public Paint f;
    public float h;

    @Override // at, android.view.View
    public final void draw(Canvas canvas) {
        int M = pm.M(10.0f);
        fya fyaVar = this.e;
        fyaVar.c.set(pm.M(5.0f), pm.M(5.0f), getMeasuredWidth() - pm.M(5.0f), getMeasuredHeight() - pm.M(5.0f));
        float f = -M;
        fyaVar.a.set(f, f, getWidth() + M, getHeight() + M);
        canvas.save();
        float f2 = 1.0f - this.h;
        canvas.scale(f2, f2, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
        fyaVar.d(canvas);
        canvas.restore();
        invalidate();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), this.f);
        super.draw(canvas);
    }
}
