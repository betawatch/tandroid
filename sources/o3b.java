// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class o3b extends View {
    public final Paint a;
    public final gn b;
    public final gn c;
    public float d;
    public float e;

    public o3b(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        byte b = 25;
        bfa bfaVar = new bfa(this, b);
        f73 f73Var = f73.h;
        this.b = new gn(bfaVar, 420L, f73Var, 0);
        this.c = new gn(new bfa(this, b), 420L, f73Var, 0);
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
        int p1 = gyb.p1(0.25f, -1);
        Paint paint = this.a;
        paint.setColor(p1);
        canvas.drawArc(rectF, 135.0f, 270.0f, false, paint);
        if (d > 0.0f) {
            paint.setColor(gyb.p1(d, -1));
            canvas.drawArc(rectF, 135.0f, e * 270.0f, false, paint);
        }
    }
}
