// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t61 extends ReplacementSpan {
    public final ule a;
    public final mie c;
    public final Runnable d;
    public m61 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public t61(String str, Runnable runnable, ule uleVar) {
        this.a = uleVar;
        this.d = runnable;
        this.c = new mie(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, ule uleVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        t61 t61Var = new t61(str, runnable, uleVar);
        spannableString.setSpan(t61Var, 0, spannableString.length(), 33);
        t61Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + nm.M(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float O = nm.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = nm.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        m61 m61Var = this.e;
        float a = m61Var == null ? 1.0f : m61Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : yle.u0(yle.xi, this.a);
        int q1 = yle.q1(this.h, intValue);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + nm.M(7.0f), f2, 1.0f, intValue, canvas);
        canvas.restore();
    }

    @Override // android.text.style.ReplacementSpan
    public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
        if (fontMetricsInt != null) {
            paint.getFontMetricsInt(fontMetricsInt);
        }
        return a() + this.n;
    }
}
