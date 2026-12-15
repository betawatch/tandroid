// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class l61 extends ReplacementSpan {
    public final yxb a;
    public final tub c;
    public final Runnable d;
    public e61 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public l61(String str, Runnable runnable, yxb yxbVar) {
        this.a = yxbVar;
        this.d = runnable;
        this.c = new tub(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, yxb yxbVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        l61 l61Var = new l61(str, runnable, yxbVar);
        spannableString.setSpan(l61Var, 0, spannableString.length(), 33);
        l61Var.f = num;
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
        e61 e61Var = this.e;
        float a = e61Var == null ? 1.0f : e61Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : cyb.u0(cyb.xi, this.a);
        int p1 = cyb.p1(this.h, intValue);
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
