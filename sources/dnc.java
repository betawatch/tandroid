// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class dnc extends View {
    public final Paint a;
    public final ic0 b;
    public enb c;

    public dnc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        ic0 ic0Var = new ic0(this, false);
        this.b = ic0Var;
        ic0Var.p = gl.M(100.0f);
        ic0Var.o = gl.M(30.0f);
        ic0Var.x = false;
        ic0Var.s = gl.M(24.0f);
        ic0Var.h(gl.M(18.0f));
        ic0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float M = gl.M(4.0f);
        ic0 ic0Var = this.b;
        float c = ic0Var.c() + M + gl.M(7.0f) + this.c.c + gl.M(13.0f);
        float M2 = gl.M(30.0f);
        RectF rectF = gl.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = M2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + gl.M(4.0f), 0.0f);
        ic0Var.g(canvas);
        canvas.translate(ic0Var.A + gl.M(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), gl.M(30.0f));
    }
}
