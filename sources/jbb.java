// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class jbb extends View {
    public final Paint a;
    public final hn b;
    public final hn c;
    public float d;
    public float e;

    public jbb(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        byte b = 0;
        ibb ibbVar = new ibb(this, b);
        i83 i83Var = i83.h;
        this.b = new hn(ibbVar, 420L, i83Var, 0);
        this.c = new hn(new ibb(this, b), 420L, i83Var, 0);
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
        RectF rectF = cm.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int p1 = j6c.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(j6c.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
