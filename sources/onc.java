// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class onc extends View {
    public final Paint a;
    public final id0 b;
    public qnb c;

    public onc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        id0 id0Var = new id0(this, false);
        this.b = id0Var;
        id0Var.p = hm.L(100.0f);
        id0Var.o = hm.L(30.0f);
        id0Var.x = false;
        id0Var.s = hm.L(24.0f);
        id0Var.h(hm.L(18.0f));
        id0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float L = hm.L(4.0f);
        id0 id0Var = this.b;
        float c = id0Var.c() + L + hm.L(7.0f) + this.c.c + hm.L(13.0f);
        float L2 = hm.L(30.0f);
        RectF rectF = hm.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = L2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + hm.L(4.0f), 0.0f);
        id0Var.g(canvas);
        canvas.translate(id0Var.A + hm.L(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hm.L(30.0f));
    }
}
