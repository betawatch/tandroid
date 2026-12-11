// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ms extends LinearLayout implements bwb {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public ls c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int x0 = jwb.x0(null, jwb.G6, false);
        int i = jwb.I6;
        textView.setTextColor(vo2.f(f, x0, jwb.x0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(vo2.f(f, vo2.o(jwb.x0(null, jwb.M6, false), 63), jwb.x0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, am.M(am.U1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(nv3.e);
        duration.addUpdateListener(new g0(this, (byte) 7));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = am.P;
        ls lsVar = this.c;
        rectF.set(lsVar.getLeft() + strokeWidth, lsVar.getTop() + strokeWidth, lsVar.getRight() - strokeWidth, lsVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, am.M(18.0f), am.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, am.M(18.0f), am.M(18.0f), paint);
    }

    @Override // bwb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
