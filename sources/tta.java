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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class tta extends View implements za4 {
    public final on0 E;
    public int F;
    public int G;
    public int H;
    public final qta a;
    public final int b;
    public final sta c;
    public final rta d;
    public final Drawable e;
    public final bk2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final on0 x;
    public final on0 y;

    public tta(Context context, qta qtaVar, int i, String str, sta staVar, rta rtaVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        r63 r63Var = r63.h;
        this.x = new on0(0, this, r63Var, 380L, true);
        this.y = new on0(1, this, r63Var, 250L, false);
        this.E = new on0(2, this, r63Var, 380L, true);
        this.a = qtaVar;
        this.b = i;
        this.c = staVar;
        this.d = rtaVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        bk2 bk2Var = new bk2(am.M(18.0f), am.M(2.0f), -1);
        this.f = bk2Var;
        bk2Var.setCallback(this);
        textPaint.setTypeface(am.o());
        textPaint.setTextSize(am.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new opa(this, (byte) 3));
    }

    public final void a(boolean z, boolean z2) {
        ab4 ab4Var;
        on0 on0Var = this.x;
        if (on0Var.f == z && (z2 || (ab4Var = on0Var.h) == null || !ab4Var.h)) {
            return;
        }
        qta qtaVar = this.a;
        on0Var.a(z, z2 && qtaVar.N());
        q(0, on0Var.e, 0.0f, null);
        qtaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        ab4 ab4Var;
        on0 on0Var = this.E;
        if (on0Var.f == z && (z2 || (ab4Var = on0Var.h) == null || !ab4Var.h)) {
            return;
        }
        qta qtaVar = this.a;
        on0Var.a(z, z2 && qtaVar.N());
        q(2, on0Var.e, 0.0f, null);
        qtaVar.requestLayout();
    }

    public final void d() {
        qta qtaVar = this.a;
        ewb ewbVar = qtaVar.a;
        this.F = jwb.w0(jwb.Di, ewbVar);
        this.G = vo2.f(0.5f, jwb.w0(jwb.a7, ewbVar), this.F);
        int w0 = jwb.w0(jwb.Hi, ewbVar);
        this.H = w0;
        int i = qtaVar.r0;
        sta staVar = this.c;
        sta staVar2 = sta.b;
        if (staVar != staVar2) {
            w0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(w0, PorterDuff.Mode.SRC_IN));
        this.f.b(w0);
        this.h.setColor(w0);
        setBackground(jwb.Y(staVar == staVar2 ? jwb.r1(0.2f, this.H) : qtaVar.t0, am.M(23.0f), am.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == rta.a || TextUtils.isEmpty(this.s)) {
            return am.M(46.0f);
        }
        return xz6.e(32.0f, (int) Math.ceil(this.w), am.M(46.0f));
    }

    public rta getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.E.e;
    }

    public sta getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.E.f) {
            return (this.c == sta.b || this.x.f) ? 1.0f : 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        return this.E.e * (this.c == sta.b ? 1.0f : this.x.e);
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
        if (this.c == sta.b) {
            int f2 = vo2.f(this.x.e, this.G, this.F);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float U1 = am.U1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(U1, U1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == rta.a || TextUtils.isEmpty(this.s)) {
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
            float U12 = am.U1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(U12, U12, width / 2.0f, height / 2.0f);
            bk2 bk2Var = this.f;
            bk2Var.setBounds(0, 0, (int) width, (int) height);
            bk2Var.setAlpha((int) (f4 * 255.0f));
            bk2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), am.M(46.0f));
    }

    @Override // za4
    public final void q(int i, float f, float f2, ab4 ab4Var) {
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

    @Override // za4
    public final void I(float f, int i) {
    }
}
