// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ns extends LinearLayout implements oxb {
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
        int v0 = vxb.v0(null, vxb.A6, false);
        int i = vxb.C6;
        textView.setTextColor(hp2.f(f, v0, vxb.v0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(hp2.f(f, hp2.o(vxb.v0(null, vxb.G6, false), 63), vxb.v0(null, i, false)));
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
        duration.setInterpolator(bw3.e);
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

    @Override // oxb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
