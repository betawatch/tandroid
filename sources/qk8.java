// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qk8 extends d31 {
    public final LinearLayout a;
    public final TextView b;
    public final g99 c;
    public final RectF d;
    private final Path e;
    public final cm0 f;
    public ValueAnimator h;
    public float n;
    public float r;
    public float s;
    public float w;
    public boolean x;

    public qk8(Context context, nvb nvbVar, Drawable drawable, SpannableStringBuilder spannableStringBuilder) {
        super(context, nvbVar);
        this.d = new RectF();
        this.e = new Path();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.w = 1.0f;
        setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
        setBackground(TLObject.FLAG_31, 24);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setGravity(16);
        linearLayout.setPadding(ul.M(16.0f), 0, ul.M(16.0f), 0);
        g99 g99Var = new g99(context);
        this.c = g99Var;
        g99Var.setImageDrawable(drawable);
        g99Var.setColorFilter(-1);
        linearLayout.addView(g99Var, n0f.o(24, 24));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(16);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(spannableStringBuilder);
        linearLayout.addView(textView, n0f.m(1.0f, 0, -1, 12, 0, 0));
        addView(linearLayout, n0f.e(-1, 48, 17));
        this.f = new cm0(new z58((Object) this, (byte) 7));
    }

    public static float h(float f) {
        return Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override // d31
    public final c31 createTransition() {
        return new kt4((Object) this, (byte) 25);
    }

    @Override // d31, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = (getWidth() - ul.M(8.0f)) * this.n;
        float M = ul.M(48.0f) * this.r;
        RectF rectF = this.d;
        rectF.set((getWidth() - width) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + width) / 2.0f, (getHeight() + M) / 2.0f);
        this.background.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        this.background.setAlpha(Math.round(this.w * 255.0f));
        this.background.draw(canvas);
        this.background.setAlpha(yt7.d4);
        if (this.s > 0.0f) {
            canvas.save();
            this.e.rewind();
            float f = M / 2.0f;
            this.e.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.e);
            float f2 = this.s;
            cm0 cm0Var = this.f;
            if (f2 < 1.0f && cm0Var.c == null) {
                cm0Var.b(getWidth(), getHeight(), 2.0f, ul.M(3.0f));
            }
            cm0Var.setBounds(0, 0, getWidth(), getHeight());
            cm0Var.i = Math.round(this.s * 255.0f);
            cm0Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void g(final boolean z, Runnable runnable, Runnable runnable2, final pv2 pv2Var) {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h.cancel();
            this.transitionRunningEnter = false;
        }
        this.f.a();
        d31.IN_OUT_OFFSET_Y.b(this, 0.0f);
        runnable.run();
        byte b = 1;
        final boolean z2 = z && this.x;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, z2 ? 220.0f : z ? 320.0f : 180.0f);
        this.h = ofFloat;
        ofFloat.setDuration(z2 ? 220L : z ? 320L : 180L);
        this.h.setInterpolator(null);
        this.h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: pk8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                qk8.this.i(z2, pv2Var, z, valueAnimator2);
            }
        });
        this.h.addListener(new li8(this, runnable2, b));
        if (z2) {
            this.w = 1.0f;
            this.s = 1.0f;
            this.r = 1.0f;
            this.n = 1.0f;
            setAlpha(0.0f);
            setScaleX(0.92f);
            setScaleY(0.92f);
            if (Build.VERSION.SDK_INT >= 31) {
                setRenderEffect(null);
            }
        } else if (z) {
            this.w = 0.0f;
            this.s = 0.0f;
            this.r = 0.0f;
            this.n = 0.0f;
        } else {
            setAlpha(1.0f);
            setScaleX(1.0f);
            setScaleY(1.0f);
        }
        this.h.start();
    }

    @Override // d31
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final /* synthetic */ void i(boolean z, pv2 pv2Var, boolean z2, ValueAnimator valueAnimator) {
        RenderEffect renderEffect;
        Shader.TileMode tileMode;
        Float valueOf = Float.valueOf(0.0f);
        float floatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        if (z) {
            float pow = 1.0f - ((float) Math.pow(1.0f - h(floatValue / 220.0f), 3.0d));
            this.s = 1.0f;
            this.r = 1.0f;
            this.n = 1.0f;
            this.w = 1.0f;
            setAlpha(pow);
            float f = (pow * 0.08f) + 0.92f;
            setScaleX(f);
            setScaleY(f);
            pv2Var.accept(valueOf);
            invalidate();
            return;
        }
        if (z2) {
            if (floatValue <= 200.0f) {
                float h = 1.0f - h(floatValue / 200.0f);
                this.n = (1.0f - (h * h)) * 1.027027f;
            } else {
                float h2 = 1.0f - h((floatValue - 200.0f) / 120.0f);
                this.n = f10.x(h2, 0.027027028f, h2, 1.0f);
            }
            this.r = floatValue < 160.0f ? 1.0f - ((float) Math.pow(1.0f - (floatValue / 160.0f), 3.0d)) : (((float) Math.sin(h((floatValue - 160.0f) / 160.0f) * 3.141592653589793d)) / 48.0f) + 1.0f;
            this.s = h((floatValue - 130.0f) / 70.0f);
            this.w = h(floatValue / 160.0f);
        } else {
            this.s = 1.0f - h(floatValue / 60.0f);
            float h3 = h(floatValue / 150.0f);
            this.n = 1.0f - (((float) Math.pow(h3, 0.7d)) * 0.8783784f);
            this.r = iq1.h(h3, 0.625f, h3, 1.0f);
            this.w = (1.0f - h((floatValue - 150.0f) / 30.0f)) * (1.0f - (h3 * 0.15f));
        }
        if (Build.VERSION.SDK_INT >= 31) {
            float h4 = z2 ? (1.0f - h(floatValue / 160.0f)) * ul.M(6.0f) : (h(floatValue / 180.0f) + 1.0f) * ul.M(3.0f);
            if (h4 > 0.01f) {
                tileMode = Shader.TileMode.DECAL;
                renderEffect = RenderEffect.createBlurEffect(h4, h4, tileMode);
            } else {
                renderEffect = null;
            }
            setRenderEffect(renderEffect);
        }
        pv2Var.accept(valueOf);
        invalidate();
    }

    public final /* synthetic */ void j(Canvas canvas, int i) {
        int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), i);
        drawChild(canvas, this.a, getDrawingTime());
        canvas.restoreToCount(saveLayerAlpha);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h.cancel();
            this.h = null;
        }
        this.f.a();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int min = Math.min(ul.M(304.0f), Math.max(0, View.MeasureSpec.getSize(i) - ul.M(24.0f)));
        if (this.x) {
            TextView textView = this.b;
            int ceil = (int) Math.ceil(Layout.getDesiredWidth(textView.getText(), textView.getPaint()));
            int paddingRight = getPaddingRight() + getPaddingLeft();
            LinearLayout linearLayout = this.a;
            min = Math.min(min, ul.M(24.0f) + linearLayout.getPaddingRight() + linearLayout.getPaddingLeft() + paddingRight + ((LinearLayout.LayoutParams) textView.getLayoutParams()).leftMargin + ceil);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(56.0f), TLObject.FLAG_30));
    }

    @Override // d31
    public final void onShow() {
        super.onShow();
        this.c.d();
    }
}
