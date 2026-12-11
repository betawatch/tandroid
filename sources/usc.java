// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class usc extends View {
    public final Paint a;
    public final qd0 b;
    public ysb c;

    public usc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        qd0 qd0Var = new qd0(this, false);
        this.b = qd0Var;
        qd0Var.p = am.M(100.0f);
        qd0Var.o = am.M(30.0f);
        qd0Var.x = false;
        qd0Var.s = am.M(24.0f);
        qd0Var.h(am.M(18.0f));
        qd0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float M = am.M(4.0f);
        qd0 qd0Var = this.b;
        float c = qd0Var.c() + M + am.M(7.0f) + this.c.c + am.M(13.0f);
        float M2 = am.M(30.0f);
        RectF rectF = am.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = M2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + am.M(4.0f), 0.0f);
        qd0Var.g(canvas);
        canvas.translate(qd0Var.A + am.M(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), am.M(30.0f));
    }
}
