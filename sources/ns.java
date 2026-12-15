// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ns extends LinearLayout implements vxb {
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
        int v0 = cyb.v0(null, cyb.A6, false);
        int i = cyb.C6;
        textView.setTextColor(hp2.f(f, v0, cyb.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(hp2.f(f, hp2.o(cyb.v0(null, cyb.G6, false), 63), cyb.v0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, bm.M(bm.U1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(dw3.e);
        duration.addUpdateListener(new g0(this, (byte) 7));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = bm.P;
        ms msVar = this.c;
        rectF.set(msVar.getLeft() + strokeWidth, msVar.getTop() + strokeWidth, msVar.getRight() - strokeWidth, msVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, bm.M(18.0f), bm.M(18.0f), paint);
    }

    @Override // vxb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
