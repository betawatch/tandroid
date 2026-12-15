// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l3b extends View {
    public final Paint a;
    public final gn b;
    public final gn c;
    public float d;
    public float e;

    public l3b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        byte b = 24;
        zea zeaVar = new zea(this, b);
        f73 f73Var = f73.h;
        this.b = new gn(zeaVar, 420L, f73Var, 0);
        this.c = new gn(new zea(this, b), 420L, f73Var, 0);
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
        RectF rectF = bm.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int p1 = cyb.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(cyb.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
