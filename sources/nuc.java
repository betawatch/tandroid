// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class nuc extends View {
    public final Paint a;
    public final rd0 b;
    public mub c;

    public nuc(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-14538189);
        rd0 rd0Var = new rd0(this, false);
        this.b = rd0Var;
        rd0Var.p = bm.M(100.0f);
        rd0Var.o = bm.M(30.0f);
        rd0Var.x = false;
        rd0Var.s = bm.M(24.0f);
        rd0Var.h(bm.M(18.0f));
        rd0Var.t = 0.58f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.c == null) {
            return;
        }
        float M = bm.M(4.0f);
        rd0 rd0Var = this.b;
        float c = rd0Var.c() + M + bm.M(7.0f) + this.c.c + bm.M(13.0f);
        float M2 = bm.M(30.0f);
        RectF rectF = bm.P;
        rectF.set((getWidth() - c) / 2.0f, 0.0f, (getWidth() + c) / 2.0f, getHeight());
        float f = M2 / 2.0f;
        canvas.drawRoundRect(rectF, f, f, this.a);
        canvas.save();
        canvas.translate(rectF.left + bm.M(4.0f), 0.0f);
        rd0Var.g(canvas);
        canvas.translate(rd0Var.A + bm.M(7.0f), 0.0f);
        this.c.c(0.0f, f, 1.0f, -1, canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), bm.M(30.0f));
    }
}
