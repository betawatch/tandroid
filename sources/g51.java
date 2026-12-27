// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class g51 extends FrameLayout {
    public final go a;
    public final go b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ h51 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g51(h51 h51Var, Activity activity) {
        super(activity);
        this.f = h51Var;
        d93 d93Var = d93.h;
        this.a = new go(320L, this, d93Var);
        this.b = new go(320L, this, d93Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(an.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        h51 h51Var = this.f;
        float f = this.a.f(false, h51Var.a);
        float e = this.b.e(h51Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - an.O(13.0f);
        float O2 = height - an.O(13.0f);
        float O3 = an.O(13.0f) + width;
        float O4 = an.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            fg4 fg4Var = lm2.h;
            fg4Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += fg4Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int q1 = ord.q1((1.0f - e) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(q1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, f) * (-360.0f), false, paint);
        if (f < 1.0f && e < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
