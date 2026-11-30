// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class m21 extends FrameLayout {
    public final mm a;
    public final mm b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ n21 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m21(n21 n21Var, Activity activity) {
        super(activity);
        this.f = n21Var;
        v43 v43Var = v43.h;
        this.a = new mm(320L, this, v43Var);
        this.b = new mm(320L, this, v43Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(hl.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        n21 n21Var = this.f;
        float e = this.a.e(false, n21Var.a);
        float d = this.b.d(n21Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - hl.O(13.0f);
        float O2 = height - hl.O(13.0f);
        float O3 = hl.O(13.0f) + width;
        float O4 = hl.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            i94 i94Var = mi2.h;
            i94Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += i94Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int p1 = xrb.p1((1.0f - d) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(p1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, e) * (-360.0f), false, paint);
        if (e < 1.0f && d < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
