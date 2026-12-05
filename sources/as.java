// default package

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class as extends LinearLayout implements evb {
    public static final /* synthetic */ int h = 0;
    public Paint a;
    public Paint b;
    public zr c;
    public TextView d;
    public float e;
    public boolean f;

    public final void a(float f) {
        this.e = f;
        this.f = true;
        TextView textView = this.d;
        int w0 = lvb.w0(null, lvb.G6, false);
        int i = lvb.I6;
        textView.setTextColor(mo2.f(f, w0, lvb.w0(null, i, false)));
        Paint paint = this.a;
        paint.setColor(mo2.f(f, mo2.o(lvb.w0(null, lvb.M6, false), 63), lvb.w0(null, i, false)));
        paint.setStrokeWidth(Math.max(2, pl.M(pl.T1(0.5f, 2.0f, f))));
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
        duration.setInterpolator(hv3.e);
        duration.addUpdateListener(new g0(this, (byte) 6));
        duration.start();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        float strokeWidth = paint.getStrokeWidth();
        RectF rectF = pl.P;
        zr zrVar = this.c;
        rectF.set(zrVar.getLeft() + strokeWidth, zrVar.getTop() + strokeWidth, zrVar.getRight() - strokeWidth, zrVar.getBottom() - strokeWidth);
        canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), this.b);
        super.draw(canvas);
        canvas.drawRoundRect(rectF, pl.M(18.0f), pl.M(18.0f), paint);
    }

    @Override // evb
    public final void updateColors() {
        try {
            if (!this.f || this.d == null) {
                return;
            }
            a(this.e);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
