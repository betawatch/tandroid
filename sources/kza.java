// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class kza extends View {
    public final Paint a;
    public final um b;
    public final um c;
    public float d;
    public float e;

    public kza(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        doa doaVar = new doa(this, (byte) 12);
        k63 k63Var = k63.h;
        this.b = new um(doaVar, 420L, k63Var, 0);
        this.c = new um(new doa(this, (byte) 12), 420L, k63Var, 0);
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
        RectF rectF = pl.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int p1 = wtb.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(wtb.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
