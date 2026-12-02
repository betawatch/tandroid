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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class era extends View implements ta4 {
    public int E;
    public int F;
    public int G;
    public final bra a;
    public final byte b;
    public final dra c;
    public final cra d;
    public final Drawable e;
    public final sj2 f;
    public final TextPaint h;
    public final Paint n;
    public final RectF r;
    public CharSequence s;
    public float w;
    public final cn0 x;
    public final cn0 y;

    /* JADX WARN: Multi-variable type inference failed */
    public era(Context context, bra braVar, int i, String str, dra draVar, cra craVar) {
        super(context);
        TextPaint textPaint = new TextPaint(1);
        this.h = textPaint;
        this.n = new Paint(1);
        this.r = new RectF();
        j63 j63Var = j63.h;
        this.x = new cn0(0, this, j63Var, 380L, true);
        this.y = new cn0(1, this, j63Var, 250L, false);
        this.a = braVar;
        this.b = i;
        this.c = draVar;
        this.d = craVar;
        this.s = str;
        this.e = context.getDrawable(R.drawable.ic_ab_done).mutate();
        sj2 sj2Var = new sj2(ol.M(18.0f), ol.M(2.0f), -1);
        this.f = sj2Var;
        sj2Var.setCallback(this);
        textPaint.setTypeface(ol.o());
        textPaint.setTextSize(ol.M(15.0f));
        c();
        CharSequence charSequence = this.s;
        this.w = charSequence != null ? textPaint.measureText(charSequence, 0, charSequence.length()) : 0.0f;
        setContentDescription(str);
        setOnClickListener(new xs8(this, (byte) 28));
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        if (i == 0) {
            this.a.r();
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        ua4 ua4Var;
        cn0 cn0Var = this.x;
        if (cn0Var.f == z && (z2 || (ua4Var = cn0Var.h) == null || !ua4Var.h)) {
            return;
        }
        bra braVar = this.a;
        cn0Var.a(z, z2 && braVar.O());
        D(0, cn0Var.e, 0.0f, null);
        braVar.requestLayout();
    }

    public final void b(boolean z) {
        this.y.a(z, this.a.O());
        invalidate();
    }

    public final void c() {
        bra braVar = this.a;
        stb stbVar = braVar.a;
        this.E = xtb.v0(xtb.Fi, stbVar);
        this.F = lo2.f(0.5f, xtb.v0(xtb.a7, stbVar), this.E);
        int v0 = xtb.v0(xtb.Ji, stbVar);
        this.G = v0;
        int i = braVar.r0;
        dra draVar = this.c;
        dra draVar2 = dra.b;
        if (draVar != draVar2) {
            v0 = i;
        }
        this.e.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
        this.f.b(v0);
        this.h.setColor(v0);
        setBackground(xtb.Y(draVar == draVar2 ? xtb.p1(0.2f, this.G) : braVar.t0, ol.M(23.0f), ol.M(23.0f)));
        invalidate();
    }

    public int getButtonId() {
        return this.b;
    }

    public int getButtonWidth() {
        if (this.d == cra.a || TextUtils.isEmpty(this.s)) {
            return ol.M(46.0f);
        }
        return ny6.e(32.0f, (int) Math.ceil(this.w), ol.M(46.0f));
    }

    public cra getShape() {
        return this.d;
    }

    public dra getStyle() {
        return this.c;
    }

    public float getTargetVisibleFactor() {
        return (this.c == dra.b || this.x.f) ? 1.0f : 0.0f;
    }

    public float getVisibleFactor() {
        if (this.c == dra.b) {
            return 1.0f;
        }
        return this.x.e;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float width = getWidth();
        float height = getHeight();
        if (this.c == dra.b) {
            int f2 = lo2.f(this.x.e, this.F, this.E);
            Paint paint = this.n;
            paint.setColor(f2);
            RectF rectF = this.r;
            rectF.set(0.0f, 0.0f, width, height);
            float f3 = height / 2.0f;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f4 = this.y.e;
        if (f4 < 1.0f) {
            float S1 = ol.S1(1.0f, 0.6f, f4);
            canvas.save();
            canvas.scale(S1, S1, width / 2.0f, height / 2.0f);
            float f5 = 1.0f - f4;
            int i = (int) (f5 * 255.0f);
            if (this.d == cra.a || TextUtils.isEmpty(this.s)) {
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
            float S12 = ol.S1(0.6f, 1.0f, f4);
            canvas.save();
            canvas.scale(S12, S12, width / 2.0f, height / 2.0f);
            sj2 sj2Var = this.f;
            sj2Var.setBounds(0, 0, (int) width, (int) height);
            sj2Var.setAlpha((int) (f4 * 255.0f));
            sj2Var.draw(canvas);
            canvas.restore();
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(getButtonWidth(), ol.M(46.0f));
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

    @Override // ta4
    public final void G(float f, int i) {
    }
}
