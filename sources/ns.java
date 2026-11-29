// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ns extends LinearLayout implements tqb {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public ms c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int w0 = brb.w0(null, brb.G6, false);
        int i = brb.I6;
        textView.setTextColor(co2.f(f, w0, brb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(co2.f(f, co2.p(brb.w0(null, brb.M6, false), 63), brb.w0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, hm.L(hm.R1(0.5f, 2.0f, f))));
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
        duration.addUpdateListener(new g0(this, (byte) 7));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = hm.P;
        ms msVar = this.c;
        rectF.set(msVar.getLeft() + strokeWidth, msVar.getTop() + strokeWidth, msVar.getRight() - strokeWidth, msVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, hm.L(18.0f), hm.L(18.0f), paint);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}
