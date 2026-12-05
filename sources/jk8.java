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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class jk8 extends y21 {
    public final LinearLayout a;
    public final TextView b;
    public final x89 c;
    public final RectF d;
    private final Path e;
    public final yl0 f;
    public ValueAnimator h;
    public float n;
    public float r;
    public float s;
    public float w;
    public boolean x;

    public jk8(Context context, hvb hvbVar, Drawable drawable, SpannableStringBuilder spannableStringBuilder) {
        super(context, hvbVar);
        this.d = new RectF();
        this.e = new Path();
        this.n = 1.0f;
        this.r = 1.0f;
        this.s = 1.0f;
        this.w = 1.0f;
        setPadding(pl.M(4.0f), pl.M(4.0f), pl.M(4.0f), pl.M(4.0f));
        setBackground(TLObject.FLAG_31, 24);
        LinearLayout linearLayout = new LinearLayout(context);
        this.a = linearLayout;
        linearLayout.setGravity(16);
        linearLayout.setPadding(pl.M(16.0f), 0, pl.M(16.0f), 0);
        x89 x89Var = new x89(context);
        this.c = x89Var;
        x89Var.setImageDrawable(drawable);
        x89Var.setColorFilter(-1);
        linearLayout.addView(x89Var, j0f.o(24, 24));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextColor(-1);
        textView.setTextSize(1, 15.0f);
        textView.setGravity(16);
        textView.setMaxLines(2);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setText(spannableStringBuilder);
        linearLayout.addView(textView, j0f.m(1.0f, 0, -1, 12, 0, 0));
        addView(linearLayout, j0f.e(-1, 48, 17));
        this.f = new yl0(new r58((Object) this, (byte) 7));
    }

    public static float h(float f) {
        return Math.max(0.0f, Math.min(1.0f, f));
    }

    @Override // y21
    public final x21 createTransition() {
        return new yi4((Object) this, (byte) 29);
    }

    @Override // y21, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float width = (getWidth() - pl.M(8.0f)) * this.n;
        float M = pl.M(48.0f) * this.r;
        RectF rectF = this.d;
        rectF.set((getWidth() - width) / 2.0f, (getHeight() - M) / 2.0f, (getWidth() + width) / 2.0f, (getHeight() + M) / 2.0f);
        this.background.setBounds(Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
        this.background.setAlpha(Math.round(this.w * 255.0f));
        this.background.draw(canvas);
        this.background.setAlpha(rt7.d4);
        if (this.s > 0.0f) {
            canvas.save();
            this.e.rewind();
            float f = M / 2.0f;
            this.e.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.clipPath(this.e);
            float f2 = this.s;
            yl0 yl0Var = this.f;
            if (f2 < 1.0f && yl0Var.c == null) {
                yl0Var.b(getWidth(), getHeight(), 2.0f, pl.M(3.0f));
            }
            yl0Var.setBounds(0, 0, getWidth(), getHeight());
            yl0Var.i = Math.round(this.s * 255.0f);
            yl0Var.draw(canvas);
            canvas.restore();
        }
    }

    public final void g(final boolean z, Runnable runnable, Runnable runnable2, final lv2 lv2Var) {
        ValueAnimator valueAnimator = this.h;
        byte b = 0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.h.cancel();
            this.transitionRunningEnter = false;
        }
        this.f.a();
        y21.IN_OUT_OFFSET_Y.b(this, 0.0f);
        runnable.run();
        final boolean z2 = z && this.x;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, z2 ? 220.0f : z ? 320.0f : 180.0f);
        this.h = ofFloat;
        ofFloat.setDuration(z2 ? 220L : z ? 320L : 180L);
        this.h.setInterpolator(null);
        this.h.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: hk8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                jk8.this.i(z2, lv2Var, z, valueAnimator2);
            }
        });
        this.h.addListener(new ik8(this, runnable2, b));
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

    @Override // y21
    public CharSequence getAccessibilityText() {
        return this.b.getText();
    }

    public final /* synthetic */ void i(boolean z, lv2 lv2Var, boolean z2, ValueAnimator valueAnimator) {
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
            lv2Var.accept(valueOf);
            invalidate();
            return;
        }
        if (z2) {
            if (floatValue <= 200.0f) {
                float h = 1.0f - h(floatValue / 200.0f);
                this.n = (1.0f - (h * h)) * 1.027027f;
            } else {
                float h2 = 1.0f - h((floatValue - 200.0f) / 120.0f);
                this.n = a10.x(h2, 0.027027028f, h2, 1.0f);
            }
            this.r = floatValue < 160.0f ? 1.0f - ((float) Math.pow(1.0f - (floatValue / 160.0f), 3.0d)) : (((float) Math.sin(h((floatValue - 160.0f) / 160.0f) * 3.141592653589793d)) / 48.0f) + 1.0f;
            this.s = h((floatValue - 130.0f) / 70.0f);
            this.w = h(floatValue / 160.0f);
        } else {
            this.s = 1.0f - h(floatValue / 60.0f);
            float h3 = h(floatValue / 150.0f);
            this.n = 1.0f - (((float) Math.pow(h3, 0.7d)) * 0.8783784f);
            this.r = cq1.g(h3, 0.625f, h3, 1.0f);
            this.w = (1.0f - h((floatValue - 150.0f) / 30.0f)) * (1.0f - (h3 * 0.15f));
        }
        if (Build.VERSION.SDK_INT >= 31) {
            float h4 = z2 ? (1.0f - h(floatValue / 160.0f)) * pl.M(6.0f) : (h(floatValue / 180.0f) + 1.0f) * pl.M(3.0f);
            if (h4 > 0.01f) {
                tileMode = Shader.TileMode.DECAL;
                renderEffect = RenderEffect.createBlurEffect(h4, h4, tileMode);
            } else {
                renderEffect = null;
            }
            setRenderEffect(renderEffect);
        }
        lv2Var.accept(valueOf);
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
        int min = Math.min(pl.M(304.0f), Math.max(0, View.MeasureSpec.getSize(i) - pl.M(24.0f)));
        if (this.x) {
            TextView textView = this.b;
            int ceil = (int) Math.ceil(Layout.getDesiredWidth(textView.getText(), textView.getPaint()));
            int paddingRight = getPaddingRight() + getPaddingLeft();
            LinearLayout linearLayout = this.a;
            min = Math.min(min, pl.M(24.0f) + linearLayout.getPaddingRight() + linearLayout.getPaddingLeft() + paddingRight + ((LinearLayout.LayoutParams) textView.getLayoutParams()).leftMargin + ceil);
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(56.0f), TLObject.FLAG_30));
    }

    @Override // y21
    public final void onShow() {
        super.onShow();
        this.c.d();
    }
}
