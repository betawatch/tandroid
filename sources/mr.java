// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class mr extends LinearLayout implements vsb {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public lr c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int w0 = ctb.w0(null, ctb.G6, false);
        int i = ctb.I6;
        textView.setTextColor(yn2.f(f, w0, ctb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(yn2.f(f, yn2.o(ctb.w0(null, ctb.M6, false), 63), ctb.w0(null, i, false)));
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
        duration.setInterpolator(mu3.e);
        duration.addUpdateListener(new g0(this, (byte) 6));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = gl.P;
        lr lrVar = this.c;
        rectF.set(lrVar.getLeft() + strokeWidth, lrVar.getTop() + strokeWidth, lrVar.getRight() - strokeWidth, lrVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, gl.M(18.0f), gl.M(18.0f), paint);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
