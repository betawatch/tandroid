// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class nr extends LinearLayout implements hqb {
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
        int w0 = pqb.w0(null, pqb.G6, false);
        int i = pqb.I6;
        textView.setTextColor(en2.f(f, w0, pqb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(en2.f(f, en2.o(pqb.w0(null, pqb.M6, false), 63), pqb.w0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, gl.M(gl.S1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(nt3.e);
        duration.addUpdateListener(new g0(this, (byte) 6));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = gl.P;
        mr mrVar = this.c;
        rectF.set(mrVar.getLeft() + strokeWidth, mrVar.getTop() + strokeWidth, mrVar.getRight() - strokeWidth, mrVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), paint);
    }

    @Override // hqb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
