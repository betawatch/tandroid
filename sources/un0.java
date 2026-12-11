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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class un0 extends ReplacementSpan {
    public final Drawable a;
    public final Drawable b;
    public boolean c;
    public boolean d;
    public final ho e;
    public final TextPaint f;
    public final int h;

    public un0(td2 td2Var, TextPaint textPaint, int i) {
        this.f = textPaint;
        ho hoVar = new ho(false, false, true);
        this.e = hoVar;
        hoVar.n(0.3f, 250L, r63.h);
        hoVar.setCallback(td2Var);
        hoVar.w(am.M(11.5f));
        hoVar.x(am.o());
        hoVar.t("", true, true);
        hoVar.b = 17;
        Drawable mutate = td2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge).mutate();
        this.a = mutate;
        Drawable mutate2 = td2Var.getContext().getDrawable(R.drawable.mini_boost_profile_badge2).mutate();
        this.b = mutate2;
        mutate.setBounds(0, 0, mutate.getIntrinsicWidth(), mutate.getIntrinsicHeight());
        mutate2.setBounds(0, 0, mutate2.getIntrinsicWidth(), mutate2.getIntrinsicHeight());
        this.h = i;
        hoVar.t(i > 1 ? String.valueOf(i) : "", false, true);
    }

    public static Pair a(td2 td2Var, TextPaint textPaint, int i) {
        SpannableString spannableString = new SpannableString("d");
        un0 un0Var = new un0(td2Var, textPaint, i);
        spannableString.setSpan(un0Var, 0, 1, 33);
        return new Pair(spannableString, un0Var);
    }

    public final int b() {
        return (int) (this.e.e() + am.M((this.d ? 8 : 0) + 16));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        TextPaint textPaint = this.f;
        int color = textPaint.getColor();
        ho hoVar = this.e;
        TextPaint textPaint2 = hoVar.a;
        TextPaint textPaint3 = hoVar.a;
        int color2 = textPaint2.getColor();
        Drawable drawable = this.b;
        Drawable drawable2 = this.a;
        if (color != color2) {
            hoVar.u(textPaint.getColor());
            int color3 = textPaint3.getColor();
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            drawable2.setColorFilter(new PorterDuffColorFilter(color3, mode));
            drawable.setColorFilter(new PorterDuffColorFilter(textPaint3.getColor(), mode));
        }
        canvas.save();
        canvas.translate(f + ((!this.d || this.c) ? 0 : am.M(8.0f)), -am.M(0.2f));
        if (this.h == 1) {
            canvas.translate(am.M(1.5f), 0.0f);
            drawable2.draw(canvas);
        } else {
            drawable.draw(canvas);
        }
        canvas.translate(am.M(16.0f), 0.0f);
        Rect rect = am.Q;
        rect.set(0, 0, (int) hoVar.c(), (int) hoVar.e);
        hoVar.setBounds(rect);
        hoVar.draw(canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        return b();
    }
}
