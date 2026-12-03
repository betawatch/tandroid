// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class pqc extends View {
    public final Paint a;
    public final gd0 b;
    public nqb c;

    public pqc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        gd0 gd0Var = new gd0(this, false);
        this.b = gd0Var;
        gd0Var.p = pl.M(100.0f);
        gd0Var.o = pl.M(30.0f);
        gd0Var.x = false;
        gd0Var.s = pl.M(24.0f);
        gd0Var.h(pl.M(18.0f));
        gd0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float M = pl.M(4.0f);
        gd0 gd0Var = this.b;
        float c = gd0Var.c() + M + pl.M(7.0f) + this.c.c + pl.M(13.0f);
        float M2 = pl.M(30.0f);
        RectF rectF = pl.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = M2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + pl.M(4.0f), 0.0f);
        gd0Var.g(canvas);
        canvas.translate(gd0Var.A + pl.M(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), pl.M(30.0f));
    }
}
