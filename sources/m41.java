// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m41 extends FrameLayout {
    public final hn a;
    public final hn b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ n41 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m41(n41 n41Var, Activity activity) {
        super(activity);
        this.f = n41Var;
        i83 i83Var = i83.h;
        this.a = new hn(320L, this, i83Var);
        this.b = new hn(320L, this, i83Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(cm.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        n41 n41Var = this.f;
        float e = this.a.e(false, n41Var.a);
        float d = this.b.d(n41Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - cm.O(13.0f);
        float O2 = height - cm.O(13.0f);
        float O3 = cm.O(13.0f) + width;
        float O4 = cm.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            if4 if4Var = ql2.h;
            if4Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += if4Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int p1 = j6c.p1((1.0f - d) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(p1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, e) * (-360.0f), false, paint);
        if (e < 1.0f && d < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
