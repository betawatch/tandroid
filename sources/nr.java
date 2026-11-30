// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class nr extends LinearLayout implements qrb {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public mr c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int w0 = xrb.w0(null, xrb.G6, false);
        int i = xrb.I6;
        textView.setTextColor(fn2.f(f, w0, xrb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(fn2.f(f, fn2.o(xrb.w0(null, xrb.M6, false), 63), xrb.w0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, hl.M(hl.S1(0.5f, 2.0f, f))));
        invalidate();
    }

    public final void b(boolean z, boolean z2) {
        float f = z ? 1.0f : 0.0f;
        float f2 = this.e;
        if (f == f2 && z2) {
            return;
        }
        if (!z2) {
            a(f);
            return;
        }
        ValueAnimator duration = ValueAnimator.ofFloat(f2, f).setDuration(250L);
        duration.setInterpolator(rt3.e);
        duration.addUpdateListener(new g0(this, (byte) 6));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = hl.P;
        mr mrVar = this.c;
        rectF.set(mrVar.getLeft() + strokeWidth, mrVar.getTop() + strokeWidth, mrVar.getRight() - strokeWidth, mrVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, hl.M(18.0f), hl.M(18.0f), paint);
    }

    @Override // qrb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}
