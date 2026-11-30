// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ewa extends View {
    public final Paint a;
    public final lm b;
    public final lm c;
    public float d;
    public float e;

    public ewa(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        epa epaVar = new epa(this, (byte) 8);
        t43 t43Var = t43.h;
        this.b = new lm(epaVar, 420L, t43Var, 0);
        this.c = new lm(new epa(this, (byte) 8), 420L, t43Var, 0);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float e = this.b.e(false, this.d);
        float d = this.c.d(this.d > 0.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float f = this.e;
        RectF rectF = gl.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int p1 = pqb.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(pqb.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
