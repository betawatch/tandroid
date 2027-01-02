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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class co0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final wo e;
    public final TextPaint f;
    public final int h;

    public co0(nb2 nb2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        wo woVar = new wo(false, false, true);
        this.e = woVar;
        woVar.n(0.3f, 250L, q33.h);
        woVar.setCallback(nb2Var);
        woVar.w(pm.M(11.5f));
        woVar.x(pm.o());
        woVar.t("", true, true);
        woVar.b = 17;
        Drawable mutate = nb2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = nb2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        woVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(nb2 nb2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        co0 co0Var = new co0(nb2Var, textPaint, i);
        spannableString.setSpan(co0Var, 0, 1, 33);
        return new Pair(spannableString, co0Var);
    }

    public final int b() {
        return (int) (this.e.e() + pm.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        wo woVar = this.e;
        TextPaint textPaint2 = woVar.a;
        TextPaint textPaint3 = woVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            woVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : pm.M(8.0f)), -pm.M(0.2f));
        if (this.h == 1) {
            canvas.translate(pm.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(pm.M(16.0f), 0.0f);
        Rect rect = pm.Q;
        rect.set(0, 0, (int) woVar.c(), (int) woVar.e);
        woVar.setBounds(rect);
        woVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
