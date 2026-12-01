// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class upc extends View {
    public final Paint a;
    public final sc0 b;
    public upb c;

    public upc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        sc0 sc0Var = new sc0(this, false);
        this.b = sc0Var;
        sc0Var.p = gl.M(100.0f);
        sc0Var.o = gl.M(30.0f);
        sc0Var.x = false;
        sc0Var.s = gl.M(24.0f);
        sc0Var.h(gl.M(18.0f));
        sc0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float M = gl.M(4.0f);
        sc0 sc0Var = this.b;
        float c = sc0Var.c() + M + gl.M(7.0f) + this.c.c + gl.M(13.0f);
        float M2 = gl.M(30.0f);
        RectF rectF = gl.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = M2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + gl.M(4.0f), 0.0f);
        sc0Var.g(canvas);
        canvas.translate(sc0Var.A + gl.M(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(30.0f));
    }
}
