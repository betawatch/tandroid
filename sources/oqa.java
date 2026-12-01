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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class oqa extends View implements y94 {
    public int E;
    public int F;
    public int G;
    public final lqa a;
    public final byte b;
    public final nqa c;
    public final mqa d;
    public final Drawable e;
    public final fj2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final qm0 x;
    public final qm0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public oqa(Context context, lqa lqaVar, int i, String str, nqa nqaVar, mqa mqaVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        q53 q53Var = q53.h;
        this.x = new qm0(0, this, q53Var, 380L, true);
        this.y = new qm0(1, this, q53Var, 250L, false);
        this.a = lqaVar;
        this.b = i;
        this.c = nqaVar;
        this.d = mqaVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        fj2 fj2Var = new fj2(gl.M(18.0f), gl.M(2.0f), -1);
        this.f = fj2Var;
        fj2Var.setCallback(this);
        textPaint.setTypeface(gl.o());
        textPaint.setTextSize(gl.M(15.0f));
        c();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new is8(this, (byte) 28));
    }

    public final void a(boolean z, boolean z2) {
        z94 z94Var;
        qm0 qm0Var = this.x;
        if (qm0Var.f == z && (z2 || (z94Var = qm0Var.h) == null || !z94Var.h)) {
            return;
        }
        lqa lqaVar = this.a;
        qm0Var.a(z, z2 && lqaVar.O());
        v(0, qm0Var.e, 0.0f, null);
        lqaVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.O());
        invalidate();
    }

    public final void c() {
        lqa lqaVar = this.a;
        atb atbVar = lqaVar.a;
        this.E = etb.v0(etb.Fi, atbVar);
        this.F = yn2.f(0.5f, etb.v0(etb.a7, atbVar), this.E);
        int v0 = etb.v0(etb.Ji, atbVar);
        this.G = v0;
        int i = lqaVar.r0;
        nqa nqaVar = this.c;
        nqa nqaVar2 = nqa.b;
        if (nqaVar != nqaVar2) {
            v0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        this.f.b(v0);
        this.h.setColor(v0);
        setBackground(etb.Y(nqaVar == nqaVar2 ? etb.p1(0.2f, this.G) : lqaVar.t0, gl.M(23.0f), gl.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == mqa.a || TextUtils.isEmpty(this.s)) {
            return gl.M(46.0f);
        }
        return rw6.e(32.0f, (int) Math.ceil(this.w), gl.M(46.0f));
    }

    public mqa getShape() {
        return this.d;
    }

    public nqa getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        return (this.c == nqa.b || this.x.f) ? 1.0f : 0.0f;
    }

    public float getVisibleFactor() {
        if (this.c == nqa.b) {
            return 1.0f;
        }
        return this.x.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == nqa.b) {
            int f2 = yn2.f(this.x.e, this.F, this.E);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float S1 = gl.S1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(S1, S1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == mqa.a || TextUtils.isEmpty(this.s)) {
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
            float S12 = gl.S1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(S12, S12, width / 2.0f, height / 2.0f);
            fj2 fj2Var = this.f;
            fj2Var.setBounds(0, 0, (int) width, (int) height);
            fj2Var.setAlpha((int) (f4 * 255.0f));
            fj2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), gl.M(46.0f));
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

    @Override // y94
    public final void v(int i, float f, float f2, z94 z94Var) {
        if (i == 0) {
            this.a.r();
        }
        invalidate();
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.f || super.verifyDrawable(drawable);
    }

    @Override // y94
    public final void D(float f, int i) {
    }
}
