// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class adb extends View {
    public final Paint a;
    public final go b;
    public final go c;
    public float d;
    public float e;

    public adb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        byte b = 3;
        tcb tcbVar = new tcb(this, b);
        d93 d93Var = d93.h;
        this.b = new go(tcbVar, 420L, d93Var, 0);
        this.c = new go(new tcb(this, b), 420L, d93Var, 0);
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
        int q1 = ord.q1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(q1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (e > 0.0f) {
            paint.setColor(ord.q1(e, -1));
            canvas.drawArc(rectF, 135.0f, f * 270.0f, false, paint);
        }
    }
}
