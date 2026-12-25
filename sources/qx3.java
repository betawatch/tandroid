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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class qx3 extends View {
    public final Paint a;
    public final TextPaint b;
    public final StaticLayout c;
    public final float d;
    public final float e;
    private final Path f;
    public hg3 h;
    public boolean n;
    public final io r;

    public qx3(Context context) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        this.f = new Path();
        io ioVar = new io(this);
        this.r = ioVar;
        paint.setColor(-869783512);
        paint.setPathEffect(new CornerPathEffect(cn.M(6.0f)));
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setColor(-1);
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(uo6.N0("StoryDraftSaved"), textPaint, r1.x, TextUtils.TruncateAt.END), textPaint, cn.q.x, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.c = staticLayout;
        this.d = staticLayout.getLineCount() > 0 ? staticLayout.getLineWidth(0) : 0.0f;
        this.e = staticLayout.getLineCount() > 0 ? staticLayout.getLineLeft(0) : 0.0f;
        ioVar.f(true, 0.0f);
    }

    public final void a(boolean z) {
        hg3 hg3Var;
        if (!z && (hg3Var = this.h) != null) {
            cn.r(hg3Var);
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
        canvas.translate(0.0f, (this.n ? k93.k.getInterpolation(e) : 1.0f) * cn.M(12.0f));
        float interpolation = k93.h.getInterpolation(e);
        float measuredWidth = getMeasuredWidth();
        float measuredHeight = getMeasuredHeight();
        float M = cn.M(22.0f) + this.d;
        float min = (measuredWidth / 2.0f) - Math.min(cn.M(135.0f), 0.35f * measuredWidth);
        float v = bs1.v(M, 2.0f, min, cn.M(8.0f));
        this.f.rewind();
        this.f.moveTo(v, 0.0f);
        float f = M + v;
        this.f.lineTo(f, 0.0f);
        this.f.lineTo(f, measuredHeight - cn.M(18.0f));
        this.f.lineTo(cn.M(7.0f) + min, measuredHeight - cn.M(18.0f));
        this.f.lineTo(cn.M(1.0f) + min, measuredHeight - cn.M(12.0f));
        this.f.lineTo(min - cn.M(1.0f), measuredHeight - cn.M(12.0f));
        this.f.lineTo(min - cn.M(7.0f), measuredHeight - cn.M(18.0f));
        this.f.lineTo(v, measuredHeight - cn.M(18.0f));
        this.f.close();
        Paint paint = this.a;
        paint.setAlpha((int) (204.0f * interpolation));
        canvas.drawPath(this.f, paint);
        canvas.save();
        StaticLayout staticLayout = this.c;
        canvas.translate((v + cn.M(11.0f)) - this.e, ((measuredHeight - cn.M(18.0f)) - staticLayout.getHeight()) / 2.0f);
        this.b.setAlpha((int) (interpolation * 255.0f));
        staticLayout.draw(canvas);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.MeasureSpec.getSize(i), cn.M(50.0f));
    }
}
