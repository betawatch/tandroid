// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class lsc extends View {
    public final Paint a;
    public final ld0 b;
    public hsb c;

    public lsc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        ld0 ld0Var = new ld0(this, false);
        this.b = ld0Var;
        ld0Var.p = ul.M(100.0f);
        ld0Var.o = ul.M(30.0f);
        ld0Var.x = false;
        ld0Var.s = ul.M(24.0f);
        ld0Var.h(ul.M(18.0f));
        ld0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float M = ul.M(4.0f);
        ld0 ld0Var = this.b;
        float c = ld0Var.c() + M + ul.M(7.0f) + this.c.c + ul.M(13.0f);
        float M2 = ul.M(30.0f);
        RectF rectF = ul.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = M2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + ul.M(4.0f), 0.0f);
        ld0Var.g(canvas);
        canvas.translate(ld0Var.A + ul.M(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(30.0f));
    }
}
