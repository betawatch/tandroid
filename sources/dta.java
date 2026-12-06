// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dta extends View implements wa4 {
    public final in0 E;
    public int F;
    public int G;
    public int H;
    public final ata a;
    public final int b;
    public final cta c;
    public final bta d;
    public final Drawable e;
    public final xj2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final in0 x;
    public final in0 y;

    public dta(Context context, ata ataVar, int i, String str, cta ctaVar, bta btaVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        n63 n63Var = n63.h;
        this.x = new in0(0, this, n63Var, 380L, true);
        this.y = new in0(1, this, n63Var, 250L, false);
        this.E = new in0(2, this, n63Var, 380L, true);
        this.a = ataVar;
        this.b = i;
        this.c = ctaVar;
        this.d = btaVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        xj2 xj2Var = new xj2(ul.M(18.0f), ul.M(2.0f), -1);
        this.f = xj2Var;
        xj2Var.setCallback(this);
        textPaint.setTypeface(ul.o());
        textPaint.setTextSize(ul.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new gu8(this, (byte) 29));
    }

    public final void a(boolean z, boolean z2) {
        xa4 xa4Var;
        in0 in0Var = this.x;
        if (in0Var.f == z && (z2 || (xa4Var = in0Var.h) == null || !xa4Var.h)) {
            return;
        }
        ata ataVar = this.a;
        in0Var.a(z, z2 && ataVar.N());
        q(0, in0Var.e, 0.0f, null);
        ataVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        xa4 xa4Var;
        in0 in0Var = this.E;
        if (in0Var.f == z && (z2 || (xa4Var = in0Var.h) == null || !xa4Var.h)) {
            return;
        }
        ata ataVar = this.a;
        in0Var.a(z, z2 && ataVar.N());
        q(2, in0Var.e, 0.0f, null);
        ataVar.requestLayout();
    }

    public final void d() {
        ata ataVar = this.a;
        nvb nvbVar = ataVar.a;
        this.F = svb.w0(svb.Di, nvbVar);
        this.G = qo2.f(0.5f, svb.w0(svb.a7, nvbVar), this.F);
        int w0 = svb.w0(svb.Hi, nvbVar);
        this.H = w0;
        int i = ataVar.r0;
        cta ctaVar = this.c;
        cta ctaVar2 = cta.b;
        if (ctaVar != ctaVar2) {
            w0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        this.f.b(w0);
        this.h.setColor(w0);
        setBackground(svb.Y(ctaVar == ctaVar2 ? svb.r1(0.2f, this.H) : ataVar.t0, ul.M(23.0f), ul.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == bta.a || TextUtils.isEmpty(this.s)) {
            return ul.M(46.0f);
        }
        return ez6.e(32.0f, (int) Math.ceil(this.w), ul.M(46.0f));
    }

    public bta getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.E.e;
    }

    public cta getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.E.f) {
            return (this.c == cta.b || this.x.f) ? 1.0f : 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        return this.E.e * (this.c == cta.b ? 1.0f : this.x.e);
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.E.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == cta.b) {
            int f2 = qo2.f(this.x.e, this.G, this.F);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float T1 = ul.T1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(T1, T1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == bta.a || TextUtils.isEmpty(this.s)) {
                f = 0.0f;
                Drawable drawable = this.e;
                float intrinsicWidth = drawable.getIntrinsicWidth();
                float intrinsicHeight = drawable.getIntrinsicHeight();
                drawable.setBounds((int) ((width - intrinsicWidth) / 2.0f), (int) ((height - intrinsicHeight) / 2.0f), (int) ((intrinsicWidth + width) / 2.0f), (int) ((intrinsicHeight + height) / 2.0f));
                drawable.setAlpha(i);
                drawable.draw(canvas);
            } else {
                TextPaint textPaint = this.h;
                int alpha = textPaint.getAlpha();
                textPaint.setAlpha((int) (alpha * f5));
                float descent = ((height - textPaint.descent()) - textPaint.ascent()) / 2.0f;
                CharSequence charSequence = this.s;
                f = 0.0f;
                canvas.drawText(charSequence, 0, charSequence.length(), (width - this.w) / 2.0f, descent, textPaint);
                textPaint.setAlpha(alpha);
            }
            canvas.restore();
        } else {
            f = 0.0f;
        }
        if (f4 > f) {
            float T12 = ul.T1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(T12, T12, width / 2.0f, height / 2.0f);
            xj2 xj2Var = this.f;
            xj2Var.setBounds(0, 0, (int) width, (int) height);
            xj2Var.setAlpha((int) (f4 * 255.0f));
            xj2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), ul.M(46.0f));
    }

    @Override // wa4
    public final void q(int i, float f, float f2, xa4 xa4Var) {
        if (i == 0 || i == 2) {
            this.a.s();
        }
        invalidate();
    }

    public void setText(CharSequence charSequence) {
        float f;
        if (TextUtils.equals(this.s, charSequence)) {
            return;
        }
        this.s = charSequence;
        setContentDescription(charSequence);
        CharSequence charSequence2 = this.s;
        if (charSequence2 != null) {
            f = this.h.measureText(charSequence2, 0, charSequence2.length());
        } else {
            f = 0.0f;
        }
        this.w = f;
        requestLayout();
        this.a.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        this.a.invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f || super.verifyDrawable(drawable);
    }

    @Override // wa4
    public final void J(float f, int i) {
    }
}
