// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class i61 extends ReplacementSpan {
    public final k0c a;
    public final dxb c;
    public final Runnable d;
    public b61 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public i61(String str, Runnable runnable, k0c k0cVar) {
        this.a = k0cVar;
        this.d = runnable;
        this.c = new dxb(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, k0c k0cVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        i61 i61Var = new i61(str, runnable, k0cVar);
        spannableString.setSpan(i61Var, 0, spannableString.length(), 33);
        i61Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + bm.M(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float O = bm.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = bm.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        b61 b61Var = this.e;
        float a = b61Var == null ? 1.0f : b61Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : p0c.u0(p0c.xi, this.a);
        int p1 = p0c.p1(this.h, intValue);
        Paint paint2 = this.b;
        paint2.setColor(p1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + bm.M(7.0f), f2, 1.0f, intValue, canvas);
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
