// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class s31 extends FrameLayout {
    public final un a;
    public final un b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ t31 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s31(t31 t31Var, Activity activity) {
        super(activity);
        this.f = t31Var;
        t43 t43Var = t43.h;
        this.a = new un(320L, this, t43Var);
        this.b = new un(320L, this, t43Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(pm.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        t31 t31Var = this.f;
        float f = this.a.f(false, t31Var.a);
        float e = this.b.e(t31Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - pm.O(13.0f);
        float O2 = height - pm.O(13.0f);
        float O3 = pm.O(13.0f) + width;
        float O4 = pm.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            pa4 pa4Var = mi2.h;
            pa4Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += pa4Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int q1 = ave.q1((1.0f - e) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(q1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, f) * (-360.0f), false, paint);
        if (f < 1.0f && e < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
