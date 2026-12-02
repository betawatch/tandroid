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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class in0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final tn e;
    public final TextPaint f;
    public final int h;

    public in0(ld2 ld2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        tn tnVar = new tn(false, false, true);
        this.e = tnVar;
        tnVar.n(0.3f, 250L, j63.h);
        tnVar.setCallback(ld2Var);
        tnVar.w(ol.M(11.5f));
        tnVar.x(ol.o());
        tnVar.t("", true, true);
        tnVar.b = 17;
        Drawable mutate = ld2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = ld2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        tnVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(ld2 ld2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        in0 in0Var = new in0(ld2Var, textPaint, i);
        spannableString.setSpan(in0Var, 0, 1, 33);
        return new Pair(spannableString, in0Var);
    }

    public final int b() {
        return (int) (this.e.e() + ol.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        tn tnVar = this.e;
        TextPaint textPaint2 = tnVar.a;
        TextPaint textPaint3 = tnVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            tnVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : ol.M(8.0f)), -ol.M(0.2f));
        if (this.h == 1) {
            canvas.translate(ol.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(ol.M(16.0f), 0.0f);
        Rect rect = ol.Q;
        rect.set(0, 0, (int) tnVar.c(), (int) tnVar.e);
        tnVar.setBounds(rect);
        tnVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
