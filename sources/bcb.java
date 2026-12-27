// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class bcb extends View {
    public final Paint a;
    public final go b;
    public final go c;
    public float d;
    public float e;

    public bcb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        byte b = 3;
        ubb ubbVar = new ubb(this, b);
        c93 c93Var = c93.h;
        this.b = new go(ubbVar, 420L, c93Var, 0);
        this.c = new go(new ubb(this, b), 420L, c93Var, 0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f = this.b.f(false, this.d);
        float e = this.c.e(this.d > 0.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f2 = this.e;
        RectF rectF = an.P;
        rectF.set(width - f2, height - f2, width + f2, height + f2);
        int q1 = fqd.q1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(q1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (e > 0.0f) {
            paint.setColor(fqd.q1(e, -1));
            canvas.drawArc(rectF, 135.0f, f * 270.0f, false, paint);
        }
    }
}
