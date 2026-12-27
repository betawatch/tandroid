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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class lx3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public ag3 h;
    public boolean n;
    public final go r;

    public lx3(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        go goVar = new go(this);
        this.r = goVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(an.M(6.0f)));
        textPaint.setTextSize(an.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(oo6.N0("StoryDraftSaved"), textPaint, r1.x, TextUtils.TruncateAt.END), textPaint, an.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        this.d = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        goVar.f(true, 0.0f);
    }

    public final void a(boolean z) {
        ag3 ag3Var;
        if (!z && (ag3Var = this.h) != null) {
            an.r(ag3Var);
            this.h = null;
        }
        this.n = z;
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float e = this.r.e(this.n);
        if (e <= 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(0.0f, (this.n ? c93.k.getInterpolation(e) : 1.0f) * an.M(12.0f));
        float interpolation = c93.h.getInterpolation(e);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = an.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(an.M(135.0f), 0.35f * measuredWidth);
        float v = wr1.v(M, 2.0f, min, an.M(8.0f));
        this.f.rewind();
        this.f.moveTo(v, 0.0f);
        float f = M + v;
        this.f.lineTo(f, 0.0f);
        this.f.lineTo(f, measuredHeight - an.M(18.0f));
        this.f.lineTo(an.M(7.0f) + min, measuredHeight - an.M(18.0f));
        this.f.lineTo(an.M(1.0f) + min, measuredHeight - an.M(12.0f));
        this.f.lineTo(min - an.M(1.0f), measuredHeight - an.M(12.0f));
        this.f.lineTo(min - an.M(7.0f), measuredHeight - an.M(18.0f));
        this.f.lineTo(v, measuredHeight - an.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((v + an.M(11.0f)) - this.e, ((measuredHeight - an.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), an.M(50.0f));
    }
}
