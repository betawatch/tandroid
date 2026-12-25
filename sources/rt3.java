// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rt3 extends FrameLayout {
    public final TextView a;
    public final rn b;
    public final Drawable c;
    public final boolean d;
    public final Paint e;
    public final Paint f;
    public long h;

    public rt3(Context context, ls3 ls3Var, int i, int i2, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Paint(1);
        this.d = z;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 19.0f);
        textView.setGravity(17);
        addView(textView, eff.d(28, 28.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        long j = ls3Var.b;
        if (j != 0) {
            this.b = rn.m(i2, j, null, 2);
        } else if (ls3Var.f != 0) {
            Drawable mutate = context.getResources().getDrawable(ls3Var.f).mutate();
            this.c = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(d7c.v0(null, d7c.z8, false), PorterDuff.Mode.SRC_IN));
        } else if (ls3Var.d) {
            ud udVar = new ud(context);
            this.c = udVar;
            udVar.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        TextView textView2 = new TextView(context);
        this.a = textView2;
        textView2.setText(ls3Var.a());
        textView2.setTextSize(1, 16.0f);
        textView2.setTextColor(i);
        textView2.setSingleLine(true);
        textView2.setGravity(16);
        addView(textView2, eff.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        bs1.r(paint, Paint.Style.STROKE, 1.75f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float height = getHeight() / 2.0f;
        rn rnVar = this.b;
        if (rnVar != null) {
            int M = cn.M(24.0f);
            int M2 = cn.M(16.0f);
            in inVar = rnVar.k;
            if (inVar != null && inVar.B() && this.h == 0) {
                this.h = SystemClock.uptimeMillis();
            }
            float min = this.h == 0 ? 0.0f : Math.min(1.0f, (SystemClock.uptimeMillis() - this.h) / 260.0f);
            if (min < 1.0f) {
                int q1 = d7c.q1((1.0f - min) * 0.08f, this.a.getCurrentTextColor());
                Paint paint = this.f;
                paint.setColor(q1);
                canvas.drawRoundRect(cn.M(1.0f) + M2, height - cn.M(11.0f), (M2 + M) - cn.M(1.0f), height + cn.M(11.0f), cn.M(7.0f), cn.M(7.0f), paint);
                invalidate();
            }
            rnVar.setAlpha((int) (min * 255.0f));
            float f = M / 2.0f;
            rnVar.setBounds(M2, (int) (height - f), M + M2, (int) (f + height));
            rnVar.draw(canvas);
        } else {
            Drawable drawable = this.c;
            if (drawable != null) {
                int M3 = cn.M(24.0f);
                int M4 = cn.M(16.0f);
                float f2 = M3 / 2.0f;
                drawable.setBounds(M4, (int) (height - f2), M3 + M4, (int) (f2 + height));
                drawable.draw(canvas);
            }
        }
        if (this.d) {
            float width = getWidth() - cn.M(26.0f);
            Paint paint2 = this.e;
            canvas.drawLine(width - cn.M(5.0f), height, width - cn.M(1.5f), height + cn.M(3.5f), paint2);
            canvas.drawLine(width - cn.M(1.5f), height + cn.M(3.5f), width + cn.M(5.5f), height - cn.M(4.0f), paint2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rn rnVar = this.b;
        if (rnVar != null) {
            rnVar.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rn rnVar = this.b;
        if (rnVar != null) {
            rnVar.o(this);
        }
    }
}
