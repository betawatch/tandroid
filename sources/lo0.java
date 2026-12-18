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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class lo0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final jo e;
    public final TextPaint f;
    public final int h;

    public lo0(bf2 bf2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        jo joVar = new jo(false, false, true);
        this.e = joVar;
        joVar.n(0.3f, 250L, i83.h);
        joVar.setCallback(bf2Var);
        joVar.w(cm.M(11.5f));
        joVar.x(cm.o());
        joVar.t("", true, true);
        joVar.b = 17;
        Drawable mutate = bf2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = bf2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        joVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(bf2 bf2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        lo0 lo0Var = new lo0(bf2Var, textPaint, i);
        spannableString.setSpan(lo0Var, 0, 1, 33);
        return new Pair(spannableString, lo0Var);
    }

    public final int b() {
        return (int) (this.e.e() + cm.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        jo joVar = this.e;
        TextPaint textPaint2 = joVar.a;
        TextPaint textPaint3 = joVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            joVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : cm.M(8.0f)), -cm.M(0.2f));
        if (this.h == 1) {
            canvas.translate(cm.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(cm.M(16.0f), 0.0f);
        Rect rect = cm.Q;
        rect.set(0, 0, (int) joVar.c(), (int) joVar.e);
        joVar.setBounds(rect);
        joVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
