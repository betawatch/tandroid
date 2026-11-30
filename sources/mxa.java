// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class mxa extends View {
    public final Paint a;
    public final mm b;
    public final mm c;
    public float d;
    public float e;

    public mxa(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        lqa lqaVar = new lqa(this, (byte) 9);
        v43 v43Var = v43.h;
        this.b = new mm(lqaVar, 420L, v43Var, 0);
        this.c = new mm(new lqa(this, (byte) 9), 420L, v43Var, 0);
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
        RectF rectF = hl.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int p1 = xrb.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(xrb.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
