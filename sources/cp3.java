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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class cp3 extends FrameLayout {
    public final TextView a;
    public final em b;
    public final Drawable c;
    public final boolean d;
    public final Paint e;
    public final Paint f;
    public long h;

    public cp3(Context context, ao3 ao3Var, int i, int i2, boolean z) {
        super(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.f = new Paint(1);
        this.d = z;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 19.0f);
        textView.setGravity(17);
        addView(textView, sye.d(28, 28.0f, 19, 14.0f, 0.0f, 0.0f, 0.0f));
        long j = ao3Var.b;
        if (j != 0) {
            this.b = em.m(i2, j, null, 2);
        } else if (ao3Var.f != 0) {
            Drawable mutate = context.getResources().getDrawable(ao3Var.f).mutate();
            this.c = mutate;
            mutate.setColorFilter(new PorterDuffColorFilter(wtb.w0(null, wtb.F8, false), PorterDuff.Mode.SRC_IN));
        } else if (ao3Var.d) {
            pc pcVar = new pc(context);
            this.c = pcVar;
            pcVar.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
        }
        TextView textView2 = new TextView(context);
        this.a = textView2;
        textView2.setText(ao3Var.a());
        textView2.setTextSize(1, 16.0f);
        textView2.setTextColor(i);
        textView2.setSingleLine(true);
        textView2.setGravity(16);
        addView(textView2, sye.d(-2, -1.0f, 3, 54.0f, 0.0f, 40.0f, 0.0f));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(pl.O(1.75f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setColor(i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        float height = getHeight() / 2.0f;
        em emVar = this.b;
        if (emVar != null) {
            int M = pl.M(24.0f);
            int M2 = pl.M(16.0f);
            vl vlVar = emVar.k;
            if (vlVar != null && vlVar.C() && this.h == 0) {
                this.h = SystemClock.uptimeMillis();
            }
            float min = this.h == 0 ? 0.0f : Math.min(1.0f, (SystemClock.uptimeMillis() - this.h) / 260.0f);
            if (min < 1.0f) {
                int p1 = wtb.p1((1.0f - min) * 0.08f, this.a.getCurrentTextColor());
                Paint paint = this.f;
                paint.setColor(p1);
                canvas.drawRoundRect(pl.M(1.0f) + M2, height - pl.M(11.0f), (M2 + M) - pl.M(1.0f), height + pl.M(11.0f), pl.M(7.0f), pl.M(7.0f), paint);
                invalidate();
            }
            emVar.setAlpha((int) (min * 255.0f));
            float f = M / 2.0f;
            emVar.setBounds(M2, (int) (height - f), M + M2, (int) (f + height));
            emVar.draw(canvas);
        } else {
            Drawable drawable = this.c;
            if (drawable != null) {
                int M3 = pl.M(24.0f);
                int M4 = pl.M(16.0f);
                float f2 = M3 / 2.0f;
                drawable.setBounds(M4, (int) (height - f2), M3 + M4, (int) (f2 + height));
                drawable.draw(canvas);
            }
        }
        if (this.d) {
            float width = getWidth() - pl.M(26.0f);
            Paint paint2 = this.e;
            canvas.drawLine(width - pl.M(5.0f), height, width - pl.M(1.5f), height + pl.M(3.5f), paint2);
            canvas.drawLine(width - pl.M(1.5f), height + pl.M(3.5f), width + pl.M(5.5f), height - pl.M(4.0f), paint2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        em emVar = this.b;
        if (emVar != null) {
            emVar.b(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        em emVar = this.b;
        if (emVar != null) {
            emVar.o(this);
        }
    }
}
