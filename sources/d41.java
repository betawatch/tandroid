// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class d41 extends FrameLayout {
    public final sn a;
    public final sn b;
    public final Paint c;
    public final RectF d;
    public final long e;
    public final /* synthetic */ e41 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d41(e41 e41Var, Activity activity) {
        super(activity);
        this.f = e41Var;
        h63 h63Var = h63.h;
        this.a = new sn(320L, this, h63Var);
        this.b = new sn(320L, this, h63Var);
        Paint paint = new Paint(1);
        this.c = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setColor(268435455);
        paint.setStrokeWidth(nm.M(1.66f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        this.d = new RectF();
        this.e = System.currentTimeMillis();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        e41 e41Var = this.f;
        float f = this.a.f(false, e41Var.a);
        float e = this.b.e(e41Var.a >= 1.0f);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float O = width - nm.O(13.0f);
        float O2 = height - nm.O(13.0f);
        float O3 = nm.O(13.0f) + width;
        float O4 = nm.O(13.0f) + height;
        RectF rectF = this.d;
        rectF.set(O, O2, O3, O4);
        float currentTimeMillis = ((System.currentTimeMillis() - this.e) * 0.45f) % 5400.0f;
        float max = Math.max(0.0f, ((1520.0f * currentTimeMillis) / 5400.0f) - 20.0f);
        for (int i = 0; i < 4; i++) {
            pc4 pc4Var = xj2.h;
            pc4Var.getInterpolation((currentTimeMillis - (i * 1350)) / 667.0f);
            max += pc4Var.getInterpolation((currentTimeMillis - (r8 + 667)) / 667.0f) * 250.0f;
        }
        int q1 = aje.q1((1.0f - e) * 1.0f, -1);
        Paint paint = this.c;
        paint.setColor(q1);
        canvas.drawArc(rectF, (-90.0f) - max, Math.max(0.02f, f) * (-360.0f), false, paint);
        if (f < 1.0f && e < 1.0f) {
            invalidate();
        }
        super.onDraw(canvas);
    }
}
