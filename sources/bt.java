// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class bt extends LinearLayout implements tue {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public at c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int v0 = ave.v0(null, ave.A6, false);
        int i = ave.C6;
        textView.setTextColor(en2.f(f, v0, ave.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(en2.f(f, en2.p(ave.v0(null, ave.G6, false), 63), ave.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, pm.M(pm.V1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(dv3.e);
        duration.addUpdateListener(new f0(this, (byte) 8));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = pm.P;
        at atVar = this.c;
        rectF.set(atVar.getLeft() + strokeWidth, atVar.getTop() + strokeWidth, atVar.getRight() - strokeWidth, atVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, pm.M(18.0f), pm.M(18.0f), paint);
    }

    @Override // tue
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
