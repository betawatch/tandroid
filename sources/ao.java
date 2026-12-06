// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ao extends View {
    public boolean a;
    public Drawable b;
    public final zn c;
    public int d;
    public int e;
    public CharSequence f;
    public boolean h;
    public boolean n;
    public boolean r;

    public ao(Context context, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        super(context);
        this.n = true;
        this.r = true;
        zn znVar = new zn(z, z2, z3, z4, z5);
        this.c = znVar;
        znVar.setCallback(this);
        znVar.J = new c1(this, (byte) 17);
    }

    public final void a() {
        this.c.a();
    }

    public final void b(float f, long j, n63 n63Var) {
        this.c.n(f, j, n63Var);
    }

    public final void c(CharSequence charSequence, boolean z, boolean z2) {
        boolean z3 = !this.r && z;
        this.r = false;
        zn znVar = this.c;
        if (z3 && !TextUtils.equals(charSequence, znVar.i)) {
            if (znVar.K) {
                ValueAnimator valueAnimator = znVar.t;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    znVar.t = null;
                }
            } else if (znVar.h()) {
                this.f = charSequence;
                this.h = z2;
                return;
            }
        }
        int e = (int) znVar.e();
        znVar.setBounds(getPaddingLeft(), getPaddingTop(), this.d - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        znVar.t(charSequence, z3, z2);
        float f = e;
        if (f < znVar.e() || !(z3 || f == znVar.e())) {
            requestLayout();
        }
    }

    public final int d() {
        return getPaddingRight() + getPaddingLeft() + ((int) Math.ceil(this.c.c()));
    }

    public zn getDrawable() {
        return this.c;
    }

    public TextPaint getPaint() {
        return this.c.a;
    }

    public float getRightPadding() {
        return this.c.O;
    }

    public Drawable getSizeableBackground() {
        return this.b;
    }

    public CharSequence getText() {
        return this.c.i;
    }

    public int getTextColor() {
        return this.c.a.getColor();
    }

    public int getTextHeight() {
        return getPaint().getFontMetricsInt().descent - getPaint().getFontMetricsInt().ascent;
    }

    @Override // android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawable = this.b;
        zn znVar = this.c;
        if (drawable != null && (!this.a || znVar.i() > 0.0f)) {
            int c = (int) (znVar.c() + getPaddingLeft() + getPaddingRight());
            int i = znVar.b & 7;
            int width = i == 5 ? getWidth() - c : i == 1 ? (getWidth() - c) / 2 : 0;
            this.b.setBounds(width, 0, c + width, getHeight());
            this.b.draw(canvas);
        }
        znVar.setBounds(getPaddingLeft(), getPaddingTop(), getMeasuredWidth() - getPaddingRight(), getMeasuredHeight() - getPaddingBottom());
        znVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.TextView");
        accessibilityNodeInfo.setText(getText());
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int i3 = this.e;
        if (i3 > 0) {
            size = Math.min(size, i3);
        }
        int i4 = this.d;
        zn znVar = this.c;
        if (i4 != size && getLayoutParams().width != 0) {
            znVar.setBounds(getPaddingLeft(), getPaddingTop(), size - getPaddingRight(), size2 - getPaddingBottom());
            znVar.t(znVar.i, false, true);
        }
        this.d = size;
        if (this.n && View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            size = getPaddingRight() + getPaddingLeft() + ((int) Math.ceil(znVar.e()));
        }
        setMeasuredDimension(size, size2);
    }

    public void setAllowCancel(boolean z) {
        this.c.K = z;
    }

    public void setEllipsizeByGradient(boolean z) {
        this.c.q(z);
    }

    public void setEmojiCacheType(int i) {
        this.c.p = i;
    }

    public void setEmojiColor(int i) {
        zn znVar = this.c;
        if (znVar.a0 != i) {
            znVar.a0 = i;
            znVar.b0 = new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN);
        }
        invalidate();
    }

    public void setEmojiColorFilter(ColorFilter colorFilter) {
        this.c.b0 = colorFilter;
        invalidate();
    }

    public void setGravity(int i) {
        this.c.b = i;
    }

    public void setHideBackgroundIfEmpty(boolean z) {
        this.a = z;
    }

    public void setIgnoreRTL(boolean z) {
        this.c.L = z;
    }

    public void setIncludeFontPadding(boolean z) {
        this.c.T = z;
    }

    public void setMaxWidth(int i) {
        this.e = i;
    }

    public void setOnWidthUpdatedListener(Runnable runnable) {
        this.c.c0 = runnable;
    }

    public void setRightPadding(float f) {
        zn znVar = this.c;
        znVar.O = f;
        znVar.invalidateSelf();
    }

    public void setScaleProperty(float f) {
        this.c.B = f;
    }

    public void setSizeableBackground(Drawable drawable) {
        this.b = drawable;
        invalidate();
    }

    public void setText(CharSequence charSequence) {
        c(charSequence, true, true);
    }

    public void setTextColor(int i) {
        this.c.u(i);
        invalidate();
    }

    public void setTextSize(float f) {
        this.c.w(f);
    }

    public void setTypeface(Typeface typeface) {
        this.c.x(typeface);
    }

    public ao(Context context, boolean z, boolean z2, boolean z3) {
        this(context, z, z2, z3, false, false);
    }
}
