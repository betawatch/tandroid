// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class os extends LinearLayout implements c6c {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public ns c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int v0 = j6c.v0(null, j6c.A6, false);
        int i = j6c.C6;
        textView.setTextColor(lq2.f(f, v0, j6c.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(lq2.f(f, lq2.o(j6c.v0(null, j6c.G6, false), 63), j6c.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, cm.M(cm.U1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(ry3.e);
        duration.addUpdateListener(new f0(this, (byte) 7));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = cm.P;
        ns nsVar = this.c;
        rectF.set(nsVar.getLeft() + strokeWidth, nsVar.getTop() + strokeWidth, nsVar.getRight() - strokeWidth, nsVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), paint);
    }

    @Override // c6c
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
