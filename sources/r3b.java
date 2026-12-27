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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r3b extends View implements zf4 {
    public final bp0 H;
    public int I;
    public int J;
    public int K;
    public final o3b a;
    public final int b;
    public final q3b c;
    public final p3b d;
    public final Drawable e;
    public final km2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final bp0 x;
    public final bp0 y;

    public r3b(Context context, o3b o3bVar, int i, String str, q3b q3bVar, p3b p3bVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        c93 c93Var = c93.h;
        this.x = new bp0(0, this, c93Var, 380L, true);
        this.y = new bp0(1, this, c93Var, 250L, false);
        this.H = new bp0(2, this, c93Var, 380L, true);
        this.a = o3bVar;
        this.b = i;
        this.c = q3bVar;
        this.d = p3bVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        km2 km2Var = new km2(an.M(18.0f), an.M(2.0f), -1);
        this.f = km2Var;
        km2Var.setCallback(this);
        textPaint.setTypeface(an.o());
        textPaint.setTextSize(an.M(15.0f));
        d();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new nsa(this, (byte) 6));
    }

    @Override // zf4
    public final void P(int i, float f, float f2, ag4 ag4Var) {
        if (i == 0 || i == 2) {
            this.a.t();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        ag4 ag4Var;
        bp0 bp0Var = this.x;
        if (bp0Var.f == z && (z2 || (ag4Var = bp0Var.h) == null || !ag4Var.h)) {
            return;
        }
        o3b o3bVar = this.a;
        bp0Var.a(z, z2 && o3bVar.N());
        P(0, bp0Var.e, 0.0f, null);
        o3bVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.N());
        invalidate();
    }

    public final void c(boolean z, boolean z2) {
        ag4 ag4Var;
        bp0 bp0Var = this.H;
        if (bp0Var.f == z && (z2 || (ag4Var = bp0Var.h) == null || !ag4Var.h)) {
            return;
        }
        o3b o3bVar = this.a;
        bp0Var.a(z, z2 && o3bVar.N());
        P(2, bp0Var.e, 0.0f, null);
        o3bVar.requestLayout();
    }

    public final void d() {
        o3b o3bVar = this.a;
        bqd bqdVar = o3bVar.a;
        this.I = fqd.u0(fqd.xi, bqdVar);
        this.J = fr2.f(0.5f, fqd.u0(fqd.U6, bqdVar), this.I);
        int u0 = fqd.u0(fqd.Bi, bqdVar);
        this.K = u0;
        int i = o3bVar.u0;
        q3b q3bVar = this.c;
        q3b q3bVar2 = q3b.b;
        if (q3bVar != q3bVar2) {
            u0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
        this.f.b(u0);
        this.h.setColor(u0);
        setBackground(fqd.W(q3bVar == q3bVar2 ? fqd.q1(0.2f, this.K) : o3bVar.w0, an.M(23.0f), an.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == p3b.a || TextUtils.isEmpty(this.s)) {
            return an.M(46.0f);
        }
        return cz6.d(32.0f, (int) Math.ceil(this.w), an.M(46.0f));
    }

    public p3b getShape() {
        return this.d;
    }

    public float getShownFactor() {
        return this.H.e;
    }

    public q3b getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        if (this.H.f) {
            return (this.c == q3b.b || this.x.f) ? 1.0f : 0.0f;
        }
        return 0.0f;
    }

    public float getVisibleFactor() {
        return this.H.e * (this.c == q3b.b ? 1.0f : this.x.e);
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
        if (this.c == q3b.b) {
            int f2 = fr2.f(this.x.e, this.J, this.I);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float V1 = an.V1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(V1, V1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == p3b.a || TextUtils.isEmpty(this.s)) {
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
            float V12 = an.V1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(V12, V12, width / 2.0f, height / 2.0f);
            km2 km2Var = this.f;
            km2Var.setBounds(0, 0, (int) width, (int) height);
            km2Var.setAlpha((int) (f4 * 255.0f));
            km2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), an.M(46.0f));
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

    @Override // zf4
    public final void e0(float f, int i) {
    }
}
