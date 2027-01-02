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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class nn3 extends FrameLayout {
    public final TextView a;
    public final en b;
    public final Drawable c;
    public final boolean d;
    public final Paint e;
    public final Paint f;
    public long h;

    public nn3(Context context, jm3 jm3Var, int i, int i2, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Paint(1);
        this.d = z;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 19.0f);
        textView.setGravity(17);
        addView(textView, f2i.d(28, 28.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        long j = jm3Var.b;
        if (j != 0) {
            this.b = en.m(i2, j, null, 2);
        } else if (jm3Var.f != 0) {
            Drawable mutate = context.getResources().getDrawable(jm3Var.f).mutate();
            this.c = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(eve.v0(null, eve.z8, false), PorterDuff.Mode.SRC_IN));
        } else if (jm3Var.d) {
            sd sdVar = new sd(context);
            this.c = sdVar;
            sdVar.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        TextView textView2 = new TextView(context);
        this.a = textView2;
        textView2.setText(jm3Var.a());
        textView2.setTextSize(1, 16.0f);
        textView2.setTextColor(i);
        textView2.setSingleLine(true);
        textView2.setGravity(16);
        addView(textView2, f2i.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        op1.r(paint, Paint.Style.STROKE, 1.75f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float height = getHeight() / 2.0f;
        en enVar = this.b;
        if (enVar != null) {
            int M = pm.M(24.0f);
            int M2 = pm.M(16.0f);
            vm vmVar = enVar.k;
            if (vmVar != null && vmVar.B() && this.h == 0) {
                this.h = SystemClock.uptimeMillis();
            }
            float min = this.h == 0 ? 0.0f : Math.min(1.0f, (SystemClock.uptimeMillis() - this.h) / 260.0f);
            if (min < 1.0f) {
                int q1 = eve.q1((1.0f - min) * 0.08f, this.a.getCurrentTextColor());
                Paint paint = this.f;
                paint.setColor(q1);
                canvas.drawRoundRect(pm.M(1.0f) + M2, height - pm.M(11.0f), (M2 + M) - pm.M(1.0f), height + pm.M(11.0f), pm.M(7.0f), pm.M(7.0f), paint);
                invalidate();
            }
            enVar.setAlpha((int) (min * 255.0f));
            float f = M / 2.0f;
            enVar.setBounds(M2, (int) (height - f), M + M2, (int) (f + height));
            enVar.draw(canvas);
        } else {
            Drawable drawable = this.c;
            if (drawable != null) {
                int M3 = pm.M(24.0f);
                int M4 = pm.M(16.0f);
                float f2 = M3 / 2.0f;
                drawable.setBounds(M4, (int) (height - f2), M3 + M4, (int) (f2 + height));
                drawable.draw(canvas);
            }
        }
        if (this.d) {
            float width = getWidth() - pm.M(26.0f);
            Paint paint2 = this.e;
            canvas.drawLine(width - pm.M(5.0f), height, width - pm.M(1.5f), height + pm.M(3.5f), paint2);
            canvas.drawLine(width - pm.M(1.5f), height + pm.M(3.5f), width + pm.M(5.5f), height - pm.M(4.0f), paint2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        en enVar = this.b;
        if (enVar != null) {
            enVar.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        en enVar = this.b;
        if (enVar != null) {
            enVar.o(this);
        }
    }
}
