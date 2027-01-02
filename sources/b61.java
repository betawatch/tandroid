// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.style.ReplacementSpan;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class b61 extends ReplacementSpan {
    public final ave a;
    public final tre c;
    public final Runnable d;
    public u51 e;
    public Integer f;
    public int n;
    public final Paint b = new Paint(1);
    public float h = 0.15f;

    public b61(String str, Runnable runnable, ave aveVar) {
        this.a = aveVar;
        this.d = runnable;
        this.c = new tre(str, 12.0f, null);
    }

    public static SpannableString b(String str, Runnable runnable, ave aveVar, Integer num) {
        SpannableString spannableString = new SpannableString("btn");
        b61 b61Var = new b61(str, runnable, aveVar);
        spannableString.setSpan(b61Var, 0, spannableString.length(), 33);
        b61Var.f = num;
        return spannableString;
    }

    public final int a() {
        return (int) (this.c.c + pm.M(14.0f));
    }

    @Override // android.text.style.ReplacementSpan
    public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
        float O = pm.O(17.0f);
        float f2 = (i3 + i5) / 2.0f;
        float f3 = f + this.n;
        RectF rectF = pm.P;
        float f4 = O / 2.0f;
        rectF.set(f3, f2 - f4, a() + f3, f2 + f4);
        u51 u51Var = this.e;
        float a = u51Var == null ? 1.0f : u51Var.a(0.025f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        Integer num = this.f;
        int intValue = num != null ? num.intValue() : eve.u0(eve.xi, this.a);
        int q1 = eve.q1(this.h, intValue);
        Paint paint2 = this.b;
        paint2.setColor(q1);
        canvas.drawRoundRect(rectF, f4, f4, paint2);
        this.c.c(f3 + pm.M(7.0f), f2, 1.0f, intValue, canvas);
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
