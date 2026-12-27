// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class s34 extends r34 {
    public Drawable i;
    public Drawable j;
    public StaticLayout k;
    public float l;
    public float m;
    public Paint n;
    public final /* synthetic */ v34 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public s34(v34 v34Var, int i, int i2, String str) {
        super(v34Var);
        this.o = v34Var;
        this.a = i;
        Drawable mutate = v34Var.getContext().getResources().getDrawable(i2).mutate();
        this.i = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        String upperCase = str.toUpperCase();
        TextPaint textPaint = v34Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(upperCase, textPaint, an.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = an.O(45.6f) + this.l;
        this.c = an.O(36.0f);
    }

    @Override // r34
    public final void a(Canvas canvas, float f, float f2) {
        float f3 = this.b + f;
        float f4 = this.c + f2;
        RectF rectF = this.f;
        rectF.set(f, f2, f3, f4);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), this.o.a);
        if (this.j != null) {
            canvas.saveLayerAlpha(rectF, q28.d4, 31);
        }
        Drawable drawable = this.i;
        Drawable drawable2 = drawable;
        if (drawable == null) {
            k24 f5 = o24.f(null);
            this.i = f5;
            boolean B = g09.B(f5);
            drawable2 = f5;
            if (B) {
                f5.a = false;
                drawable2 = f5;
            }
        }
        if (drawable2 != null) {
            float M = an.M(24.0f) / 2;
            this.i.setBounds((int) ((rectF.left + an.M(18.0f)) - M), (int) (((this.c / 2.0f) + rectF.top) - M), (int) (rectF.left + an.M(18.0f) + M), (int) ((this.c / 2.0f) + rectF.top + M));
            this.i.draw(canvas);
        }
        if (this.j != null) {
            RectF rectF2 = an.P;
            rectF2.set(rectF.left + an.M(18.55f), ((rectF.top + this.c) - an.M(5.0f)) - an.M(12.55f), rectF.left + an.M(29.45f), rectF.left + an.M(31.0f));
            canvas.drawRoundRect(rectF2, an.M(6.0f), an.M(6.0f), this.n);
            this.j.setBounds((int) (rectF.left + an.M(18.0f)), (int) (((rectF.top + this.c) - an.M(5.0f)) - an.M(12.0f)), (int) (rectF.left + an.M(30.0f)), (int) ((rectF.top + this.c) - an.M(5.0f)));
            this.j.draw(canvas);
            canvas.restore();
        }
        dd9.m(this.k.getHeight(), 2.0f, (this.c / 2.0f) + rectF.top, (rectF.left + an.M(6 + (this.i != null ? 28 : 0))) - this.m, canvas);
        this.k.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s34(v34 v34Var, CharSequence charSequence) {
        super(v34Var);
        this.o = v34Var;
        this.a = (byte) 5;
        TextPaint textPaint = v34Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint, an.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = an.O(12.0f) + this.l;
        this.c = an.O(36.0f);
    }
}
