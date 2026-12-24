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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lp0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final jp e;
    public final TextPaint f;
    public final int h;

    public lp0(eg2 eg2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        jp jpVar = new jp(false, false, true);
        this.e = jpVar;
        jpVar.n(0.3f, 250L, m93.h);
        jpVar.setCallback(eg2Var);
        jpVar.w(cn.M(11.5f));
        jpVar.x(cn.o());
        jpVar.t("", true, true);
        jpVar.b = 17;
        Drawable mutate = eg2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = eg2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        jpVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(eg2 eg2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        lp0 lp0Var = new lp0(eg2Var, textPaint, i);
        spannableString.setSpan(lp0Var, 0, 1, 33);
        return new Pair(spannableString, lp0Var);
    }

    public final int b() {
        return (int) (this.e.e() + cn.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        jp jpVar = this.e;
        TextPaint textPaint2 = jpVar.a;
        TextPaint textPaint3 = jpVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            jpVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : cn.M(8.0f)), -cn.M(0.2f));
        if (this.h == 1) {
            canvas.translate(cn.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(cn.M(16.0f), 0.0f);
        Rect rect = cn.Q;
        rect.set(0, 0, (int) jpVar.c(), (int) jpVar.e);
        jpVar.setBounds(rect);
        jpVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
