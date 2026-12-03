// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class kza extends View {
    public final Paint a;
    public final tm b;
    public final tm c;
    public float d;
    public float e;

    public kza(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        foa foaVar = new foa(this, (byte) 11);
        j63 j63Var = j63.h;
        this.b = new tm(foaVar, 420L, j63Var, 0);
        this.c = new tm(new foa(this, (byte) 11), 420L, j63Var, 0);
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
        RectF rectF = ol.P;
        rectF.set(width - f, height - f, width + f, height + f);
        int p1 = xtb.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(xtb.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
