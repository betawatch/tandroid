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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class on0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final zn e;
    public final TextPaint f;
    public final int h;

    public on0(qd2 qd2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        zn znVar = new zn(false, false, true);
        this.e = znVar;
        znVar.n(0.3f, 250L, n63.h);
        znVar.setCallback(qd2Var);
        znVar.w(ul.M(11.5f));
        znVar.x(ul.o());
        znVar.t("", true, true);
        znVar.b = 17;
        Drawable mutate = qd2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = qd2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        znVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(qd2 qd2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        on0 on0Var = new on0(qd2Var, textPaint, i);
        spannableString.setSpan(on0Var, 0, 1, 33);
        return new Pair(spannableString, on0Var);
    }

    public final int b() {
        return (int) (this.e.e() + ul.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        zn znVar = this.e;
        TextPaint textPaint2 = znVar.a;
        TextPaint textPaint3 = znVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            znVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : ul.M(8.0f)), -ul.M(0.2f));
        if (this.h == 1) {
            canvas.translate(ul.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(ul.M(16.0f), 0.0f);
        Rect rect = ul.Q;
        rect.set(0, 0, (int) znVar.c(), (int) znVar.e);
        znVar.setBounds(rect);
        znVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
