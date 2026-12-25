// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class pt extends LinearLayout implements w6c {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public ot c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int v0 = d7c.v0(null, d7c.A6, false);
        int i = d7c.C6;
        textView.setTextColor(mr2.f(f, v0, d7c.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(mr2.f(f, mr2.p(d7c.v0(null, d7c.G6, false), 63), d7c.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, cn.M(cn.V1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(xz3.e);
        duration.addUpdateListener(new f0(this, (byte) 8));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = cn.P;
        ot otVar = this.c;
        rectF.set(otVar.getLeft() + strokeWidth, otVar.getTop() + strokeWidth, otVar.getRight() - strokeWidth, otVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, cn.M(18.0f), cn.M(18.0f), paint);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
