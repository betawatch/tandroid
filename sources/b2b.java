// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class b2b extends View {
    public final Paint a;
    public final gn b;
    public final gn c;
    public float d;
    public float e;

    public b2b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        jea jeaVar = new jea(this, (byte) 23);
        t63 t63Var = t63.h;
        this.b = new gn(jeaVar, 420L, t63Var, 0);
        this.c = new gn(new jea(this, (byte) 23), 420L, t63Var, 0);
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
        int r1 = nwb.r1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(r1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(nwb.r1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
