// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class ir3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public lh3 h;
    public boolean n;
    public final mm r;

    public ir3(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        mm mmVar = new mm(this);
        this.r = mmVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(hl.M(6.0f)));
        textPaint.setTextSize(hl.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(xd6.N0("StoryDraftSaved"), textPaint, r1.x, TextUtils.TruncateAt.END), textPaint, hl.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        this.d = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        mmVar.e(true, 0.0f);
    }

    public final void a(boolean z) {
        lh3 lh3Var;
        if (!z && (lh3Var = this.h) != null) {
            hl.r(lh3Var);
            this.h = null;
        }
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float d = this.r.d(this.n);
        if (d <= 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, (this.n ? v43.k.getInterpolation(d) : 1.0f) * hl.M(12.0f));
        float interpolation = v43.h.getInterpolation(d);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = hl.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(hl.M(135.0f), 0.35f * measuredWidth);
        float x = dp1.x(M, 2.0f, min, hl.M(8.0f));
        this.f.rewind();
        this.f.moveTo(x, 0.0f);
        float f = M + x;
        this.f.lineTo(f, 0.0f);
        this.f.lineTo(f, measuredHeight - hl.M(18.0f));
        this.f.lineTo(hl.M(7.0f) + min, measuredHeight - hl.M(18.0f));
        this.f.lineTo(hl.M(1.0f) + min, measuredHeight - hl.M(12.0f));
        this.f.lineTo(min - hl.M(1.0f), measuredHeight - hl.M(12.0f));
        this.f.lineTo(min - hl.M(7.0f), measuredHeight - hl.M(18.0f));
        this.f.lineTo(x, measuredHeight - hl.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((x + hl.M(11.0f)) - this.e, ((measuredHeight - hl.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), hl.M(50.0f));
    }
}
