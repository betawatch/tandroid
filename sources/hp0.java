// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ReplacementSpan;
import android.util.Pair;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class hp0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final hp e;
    public final TextPaint f;
    public final int h;

    public hp0(wf2 wf2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        hp hpVar = new hp(false, false, true);
        this.e = hpVar;
        hpVar.n(0.3f, 250L, d93.h);
        hpVar.setCallback(wf2Var);
        hpVar.w(an.M(11.5f));
        hpVar.x(an.o());
        hpVar.t("", true, true);
        hpVar.b = 17;
        Drawable mutate = wf2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = wf2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        hpVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(wf2 wf2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        hp0 hp0Var = new hp0(wf2Var, textPaint, i);
        spannableString.setSpan(hp0Var, 0, 1, 33);
        return new Pair(spannableString, hp0Var);
    }

    public final int b() {
        return (int) (this.e.e() + an.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        hp hpVar = this.e;
        TextPaint textPaint2 = hpVar.a;
        TextPaint textPaint3 = hpVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            hpVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : an.M(8.0f)), -an.M(0.2f));
        if (this.h == 1) {
            canvas.translate(an.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(an.M(16.0f), 0.0f);
        Rect rect = an.Q;
        rect.set(0, 0, (int) hpVar.c(), (int) hpVar.e);
        hpVar.setBounds(rect);
        hpVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
