// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class nt extends LinearLayout implements ypd {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public mt c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int v0 = fqd.v0(null, fqd.A6, false);
        int i = fqd.C6;
        textView.setTextColor(fr2.f(f, v0, fqd.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(fr2.f(f, fr2.p(fqd.v0(null, fqd.G6, false), 63), fqd.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, an.M(an.V1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(sz3.e);
        duration.addUpdateListener(new f0(this, (byte) 8));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = an.P;
        mt mtVar = this.c;
        rectF.set(mtVar.getLeft() + strokeWidth, mtVar.getTop() + strokeWidth, mtVar.getRight() - strokeWidth, mtVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), paint);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
