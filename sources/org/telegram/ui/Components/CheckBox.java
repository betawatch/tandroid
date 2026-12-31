package org.telegram.ui.Components;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class CheckBox extends View {
    public static Paint L;
    public static Paint M;
    public static Paint N;
    public static Paint O;
    public int H;
    public int I;
    public int J;
    public String K;
    public final Drawable a;
    public final TextPaint b;
    public Bitmap c;
    public Bitmap d;
    public Canvas e;
    public Canvas f;
    public boolean h;
    public boolean n;
    public float r;
    public ObjectAnimator s;
    public boolean w;
    public boolean x;
    public boolean y;

    public CheckBox(Context context, int i) {
        super(context);
        this.w = true;
        this.H = 22;
        if (L == null) {
            L = new Paint(1);
            Paint paint = new Paint(1);
            M = paint;
            paint.setColor(0);
            Paint paint2 = M;
            PorterDuff.Mode mode = PorterDuff.Mode.CLEAR;
            paint2.setXfermode(new PorterDuffXfermode(mode));
            Paint paint3 = new Paint(1);
            N = paint3;
            paint3.setColor(0);
            Paint paint4 = N;
            Paint.Style style = Paint.Style.STROKE;
            paint4.setStyle(style);
            N.setXfermode(new PorterDuffXfermode(mode));
            Paint paint5 = new Paint(1);
            O = paint5;
            paint5.setColor(-1);
            O.setStyle(style);
        }
        N.setStrokeWidth(pm.M(28.0f));
        O.setStrokeWidth(pm.M(2.0f));
        TextPaint textPaint = new TextPaint(1);
        this.b = textPaint;
        textPaint.setTextSize(pm.M(18.0f));
        textPaint.setTypeface(pm.o());
        this.a = context.getResources().getDrawable(i).mutate();
    }

    public final void a(boolean z) {
        b(z, false);
    }

    public final void b(boolean z, boolean z2) {
        if (z == this.y) {
            return;
        }
        this.y = z;
        if (!this.x || !z2) {
            ObjectAnimator objectAnimator = this.s;
            if (objectAnimator != null) {
                objectAnimator.cancel();
                this.s = null;
            }
            setProgress(z ? 1.0f : 0.0f);
            return;
        }
        this.w = z;
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(this, "progress", z ? 1.0f : 0.0f);
        this.s = ofFloat;
        ofFloat.addListener(new qf2((Object) this, (byte) 1));
        this.s.setDuration(300L);
        this.s.start();
    }

    public final void c(int i, int i2) {
        this.J = i;
        this.a.setColorFilter(new PorterDuffColorFilter(i2, PorterDuff.Mode.MULTIPLY));
        this.b.setColor(i2);
        invalidate();
    }

    public float getProgress() {
        return this.r;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.x = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.x = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0132  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float M2;
        if (getVisibility() != 0 || this.c == null || this.d == null) {
            return;
        }
        if (this.h || this.r != 0.0f) {
            N.setStrokeWidth(pm.M(this.H + 6));
            this.c.eraseColor(0);
            float measuredWidth = getMeasuredWidth() / 2;
            float f = this.r;
            float f2 = f >= 0.5f ? 1.0f : f / 0.5f;
            float f3 = f < 0.5f ? 0.0f : (f - 0.5f) / 0.5f;
            if (!this.w) {
                f = 1.0f - f;
            }
            if (f >= 0.2f) {
                if (f < 0.4f) {
                    M2 = pm.M(2.0f) - (((f - 0.2f) * pm.M(2.0f)) / 0.2f);
                }
                if (this.h) {
                    L.setColor(1140850688);
                    canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - pm.M(1.0f), L);
                    canvas.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth - pm.M(1.0f), O);
                }
                L.setColor(this.J);
                if (this.n) {
                    measuredWidth -= pm.M(2.0f);
                }
                this.e.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth, L);
                this.e.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, (1.0f - f2) * measuredWidth, M);
                canvas.drawBitmap(this.c, 0.0f, 0.0f, (Paint) null);
                this.d.eraseColor(0);
                if (this.K == null) {
                    this.f.drawText(this.K, (getMeasuredWidth() - ((int) Math.ceil(r2.measureText(r0)))) / 2, pm.M(this.H == 40 ? 28.0f : 21.0f), this.b);
                } else {
                    Drawable drawable = this.a;
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    int measuredWidth2 = (getMeasuredWidth() - intrinsicWidth) / 2;
                    int measuredHeight = (getMeasuredHeight() - intrinsicHeight) / 2;
                    int i = this.I;
                    drawable.setBounds(measuredWidth2, measuredHeight + i, intrinsicWidth + measuredWidth2, measuredHeight + intrinsicHeight + i);
                    drawable.draw(this.f);
                }
                this.f.drawCircle((getMeasuredWidth() / 2) - pm.M(2.5f), pm.M(4.0f) + (getMeasuredHeight() / 2), (1.0f - f3) * ((pm.M(6.0f) + getMeasuredWidth()) / 2), N);
                canvas.drawBitmap(this.d, 0.0f, 0.0f, (Paint) null);
            }
            M2 = (pm.M(2.0f) * f) / 0.2f;
            measuredWidth -= M2;
            if (this.h) {
            }
            L.setColor(this.J);
            if (this.n) {
            }
            this.e.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, measuredWidth, L);
            this.e.drawCircle(getMeasuredWidth() / 2, getMeasuredHeight() / 2, (1.0f - f2) * measuredWidth, M);
            canvas.drawBitmap(this.c, 0.0f, 0.0f, (Paint) null);
            this.d.eraseColor(0);
            if (this.K == null) {
            }
            this.f.drawCircle((getMeasuredWidth() / 2) - pm.M(2.5f), pm.M(4.0f) + (getMeasuredHeight() / 2), (1.0f - f3) * ((pm.M(6.0f) + getMeasuredWidth()) / 2), N);
            canvas.drawBitmap(this.d, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.CheckBox");
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.y);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.J = i;
        invalidate();
    }

    public void setCheckColor(int i) {
        this.a.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.MULTIPLY));
        this.b.setColor(i);
        invalidate();
    }

    public void setCheckOffset(int i) {
        this.I = i;
    }

    public void setDrawBackground(boolean z) {
        this.h = z;
    }

    public void setHasBorder(boolean z) {
        this.n = z;
    }

    public void setNum(int i) {
        if (i >= 0) {
            this.K = String.valueOf(i + 1);
        } else if (this.s == null) {
            this.K = null;
        }
        invalidate();
    }

    public void setProgress(float f) {
        if (this.r == f) {
            return;
        }
        this.r = f;
        invalidate();
    }

    public void setSize(int i) {
        this.H = i;
        if (i == 40) {
            this.b.setTextSize(pm.M(24.0f));
        }
    }

    public void setStrokeWidth(int i) {
        O.setStrokeWidth(i);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0 && this.c == null) {
            try {
                int M2 = pm.M(this.H);
                int M3 = pm.M(this.H);
                Bitmap.Config config = Bitmap.Config.ARGB_4444;
                this.c = Bitmap.createBitmap(M2, M3, config);
                this.e = new Canvas(this.c);
                this.d = Bitmap.createBitmap(pm.M(this.H), pm.M(this.H), config);
                this.f = new Canvas(this.d);
            } catch (Throwable unused) {
            }
        }
    }
}
