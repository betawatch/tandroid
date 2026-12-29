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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class jva extends View implements lc4 {
    public final fo0 H;
    public int I;
    public int J;
    public int K;
    public final gva a;
    public final int b;
    public final iva c;
    public final hva d;
    public final Drawable e;
    public final yj2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final fo0 x;
    public final fo0 y;

    public jva(Context context, gva gvaVar, int i, String str, iva ivaVar, hva hvaVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        i63 i63Var = i63.h;
        this.x = new fo0(0, this, i63Var, 380L, true);
        this.y = new fo0(1, this, i63Var, 250L, false);
        this.H = new fo0(2, this, i63Var, 380L, true);
        this.a = gvaVar;
        this.b = i;
        this.c = ivaVar;
        this.d = hvaVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        yj2 yj2Var = new yj2(nm.M(18.0f), nm.M(2.0f), -1);
        this.f = yj2Var;
        yj2Var.setCallback(this);
        textPaint.setTypeface(nm.o());
        textPaint.setTextSize(nm.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new yka(this, (byte) 6));
    }

    @Override // lc4
    public final void G(int i, float f, float f2, mc4 mc4Var) {
        if (i == 0 || i == 2) {
            this.a.t();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        mc4 mc4Var;
        fo0 fo0Var = this.x;
        if (fo0Var.f == z && (z2 || (mc4Var = fo0Var.h) == null || !mc4Var.h)) {
            return;
        }
        gva gvaVar = this.a;
        fo0Var.a(z, z2 && gvaVar.O());
        G(0, fo0Var.e, 0.0f, null);
        gvaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.O());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        mc4 mc4Var;
        fo0 fo0Var = this.H;
        if (fo0Var.f == z && (z2 || (mc4Var = fo0Var.h) == null || !mc4Var.h)) {
            return;
        }
        gva gvaVar = this.a;
        fo0Var.a(z, z2 && gvaVar.O());
        G(2, fo0Var.e, 0.0f, null);
        gvaVar.requestLayout();
    }

    public final void d() {
        gva gvaVar = this.a;
        ule uleVar = gvaVar.a;
        this.I = yle.u0(yle.xi, uleVar);
        this.J = so2.f(0.5f, yle.u0(yle.U6, uleVar), this.I);
        int u0 = yle.u0(yle.Bi, uleVar);
        this.K = u0;
        int i = gvaVar.u0;
        iva ivaVar = this.c;
        iva ivaVar2 = iva.b;
        if (ivaVar != ivaVar2) {
            u0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        setBackground(yle.W(ivaVar == ivaVar2 ? yle.q1(0.2f, this.K) : gvaVar.w0, nm.M(23.0f), nm.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == hva.a || TextUtils.isEmpty(this.s)) {
            return nm.M(46.0f);
        }
        return zt6.e(32.0f, (int) Math.ceil(this.w), nm.M(46.0f));
    }

    public hva getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public iva getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            return (this.c == iva.b || this.x.f) ? 1.0f : 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        return this.H.e * (this.c == iva.b ? 1.0f : this.x.e);
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.H.f;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == iva.b) {
            int f2 = so2.f(this.x.e, this.J, this.I);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float V1 = nm.V1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(V1, V1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == hva.a || TextUtils.isEmpty(this.s)) {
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
            float V12 = nm.V1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(V12, V12, width / 2.0f, height / 2.0f);
            yj2 yj2Var = this.f;
            yj2Var.setBounds(0, 0, (int) width, (int) height);
            yj2Var.setAlpha((int) (f4 * 255.0f));
            yj2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), nm.M(46.0f));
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

    @Override // lc4
    public final void V(float f, int i) {
    }
}
