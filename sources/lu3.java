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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class lu3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public fd3 h;
    public boolean n;
    public final sn r;

    public lu3(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        sn snVar = new sn(this);
        this.r = snVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(nm.M(6.0f)));
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(fj6.N0("StoryDraftSaved"), textPaint, r1.x, TextUtils.TruncateAt.END), textPaint, nm.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        this.d = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        snVar.f(true, 0.0f);
    }

    public final void a(boolean z) {
        fd3 fd3Var;
        if (!z && (fd3Var = this.h) != null) {
            nm.r(fd3Var);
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
        canvas.translate(0.0f, (this.n ? i63.k.getInterpolation(e) : 1.0f) * nm.M(12.0f));
        float interpolation = i63.h.getInterpolation(e);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = nm.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(nm.M(135.0f), 0.35f * measuredWidth);
        float v = oq1.v(M, 2.0f, min, nm.M(8.0f));
        this.f.rewind();
        this.f.moveTo(v, 0.0f);
        float f = M + v;
        this.f.lineTo(f, 0.0f);
        this.f.lineTo(f, measuredHeight - nm.M(18.0f));
        this.f.lineTo(nm.M(7.0f) + min, measuredHeight - nm.M(18.0f));
        this.f.lineTo(nm.M(1.0f) + min, measuredHeight - nm.M(12.0f));
        this.f.lineTo(min - nm.M(1.0f), measuredHeight - nm.M(12.0f));
        this.f.lineTo(min - nm.M(7.0f), measuredHeight - nm.M(18.0f));
        this.f.lineTo(v, measuredHeight - nm.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((v + nm.M(11.0f)) - this.e, ((measuredHeight - nm.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), nm.M(50.0f));
    }
}
