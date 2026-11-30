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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class gx3 extends fx3 {
    public Drawable i;
    public Drawable j;
    public StaticLayout k;
    public float l;
    public float m;
    public Paint n;
    public final /* synthetic */ jx3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gx3(jx3 jx3Var, int i, int i2, String str) {
        super(jx3Var);
        this.o = jx3Var;
        this.a = i;
        Drawable mutate = jx3Var.getContext().getResources().getDrawable(i2).mutate();
        this.i = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        String upperCase = str.toUpperCase();
        TextPaint textPaint = jx3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(upperCase, textPaint, hl.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = hl.O(45.6f) + this.l;
        this.c = hl.O(36.0f);
    }

    @Override // fx3
    public final void a(Canvas canvas, float f, float f2) {
        float f3 = this.b + f;
        float f4 = this.c + f2;
        RectF rectF = this.f;
        rectF.set(f, f2, f3, f4);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.drawRoundRect(rectF, hl.M(8.0f), hl.M(8.0f), this.o.a);
        if (this.j != null) {
            canvas.saveLayerAlpha(rectF, lq7.d4, 31);
        }
        Drawable drawable = this.i;
        Drawable drawable2 = drawable;
        if (drawable == null) {
            xv3 f5 = bw3.f(null);
            this.i = f5;
            boolean A = tn8.A(f5);
            drawable2 = f5;
            if (A) {
                f5.a = false;
                drawable2 = f5;
            }
        }
        if (drawable2 != null) {
            float M = hl.M(24.0f) / 2;
            this.i.setBounds((int) ((rectF.left + hl.M(18.0f)) - M), (int) (((this.c / 2.0f) + rectF.top) - M), (int) (rectF.left + hl.M(18.0f) + M), (int) ((this.c / 2.0f) + rectF.top + M));
            this.i.draw(canvas);
        }
        if (this.j != null) {
            RectF rectF2 = hl.P;
            rectF2.set(rectF.left + hl.M(18.55f), ((rectF.top + this.c) - hl.M(5.0f)) - hl.M(12.55f), rectF.left + hl.M(29.45f), rectF.left + hl.M(31.0f));
            canvas.drawRoundRect(rectF2, hl.M(6.0f), hl.M(6.0f), this.n);
            this.j.setBounds((int) (rectF.left + hl.M(18.0f)), (int) (((rectF.top + this.c) - hl.M(5.0f)) - hl.M(12.0f)), (int) (rectF.left + hl.M(30.0f)), (int) ((rectF.top + this.c) - hl.M(5.0f)));
            this.j.draw(canvas);
            canvas.restore();
        }
        jl9.m(this.k.getHeight(), 2.0f, (this.c / 2.0f) + rectF.top, (rectF.left + hl.M(6 + (this.i != null ? 28 : 0))) - this.m, canvas);
        this.k.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gx3(jx3 jx3Var, CharSequence charSequence) {
        super(jx3Var);
        this.o = jx3Var;
        this.a = (byte) 5;
        TextPaint textPaint = jx3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint, hl.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = hl.O(12.0f) + this.l;
        this.c = hl.O(36.0f);
    }
}
