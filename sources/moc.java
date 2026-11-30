// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class moc extends View {
    public final Paint a;
    public final ic0 b;
    public mob c;

    public moc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        ic0 ic0Var = new ic0(this, false);
        this.b = ic0Var;
        ic0Var.p = hl.M(100.0f);
        ic0Var.o = hl.M(30.0f);
        ic0Var.x = false;
        ic0Var.s = hl.M(24.0f);
        ic0Var.h(hl.M(18.0f));
        ic0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float M = hl.M(4.0f);
        ic0 ic0Var = this.b;
        float c = ic0Var.c() + M + hl.M(7.0f) + this.c.c + hl.M(13.0f);
        float M2 = hl.M(30.0f);
        RectF rectF = hl.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = M2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + hl.M(4.0f), 0.0f);
        ic0Var.g(canvas);
        canvas.translate(ic0Var.A + hl.M(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(30.0f));
    }
}
