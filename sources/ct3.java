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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ct3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public hf3 h;
    public boolean n;
    public final zm r;

    public ct3(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        zm zmVar = new zm(this);
        this.r = zmVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(ul.M(6.0f)));
        textPaint.setTextSize(ul.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(fg6.N0("StoryDraftSaved"), textPaint, r1.x, TextUtils.TruncateAt.END), textPaint, ul.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        this.d = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        zmVar.e(true, 0.0f);
    }

    public final void a(boolean z) {
        hf3 hf3Var;
        if (!z && (hf3Var = this.h) != null) {
            ul.r(hf3Var);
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
        canvas.translate(0.0f, (this.n ? n63.k.getInterpolation(d) : 1.0f) * ul.M(12.0f));
        float interpolation = n63.h.getInterpolation(d);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = ul.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(ul.M(135.0f), 0.35f * measuredWidth);
        float w = iq1.w(M, 2.0f, min, ul.M(8.0f));
        this.f.rewind();
        this.f.moveTo(w, 0.0f);
        float f = M + w;
        this.f.lineTo(f, 0.0f);
        this.f.lineTo(f, measuredHeight - ul.M(18.0f));
        this.f.lineTo(ul.M(7.0f) + min, measuredHeight - ul.M(18.0f));
        this.f.lineTo(ul.M(1.0f) + min, measuredHeight - ul.M(12.0f));
        this.f.lineTo(min - ul.M(1.0f), measuredHeight - ul.M(12.0f));
        this.f.lineTo(min - ul.M(7.0f), measuredHeight - ul.M(18.0f));
        this.f.lineTo(w, measuredHeight - ul.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((w + ul.M(11.0f)) - this.e, ((measuredHeight - ul.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), ul.M(50.0f));
    }
}
