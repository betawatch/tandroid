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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ay3 extends zx3 {
    public Drawable i;
    public Drawable j;
    public StaticLayout k;
    public float l;
    public float m;
    public Paint n;
    public final /* synthetic */ dy3 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ay3(dy3 dy3Var, int i, int i2, String str) {
        super(dy3Var);
        this.o = dy3Var;
        this.a = i;
        Drawable mutate = dy3Var.getContext().getResources().getDrawable(i2).mutate();
        this.i = mutate;
        mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        String upperCase = str.toUpperCase();
        TextPaint textPaint = dy3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(upperCase, textPaint, hm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = hm.N(45.6f) + this.l;
        this.c = hm.N(36.0f);
    }

    @Override // zx3
    public final void a(Canvas canvas, float f, float f2) {
        float f3 = this.b + f;
        float f4 = this.c + f2;
        RectF rectF = this.f;
        rectF.set(f, f2, f3, f4);
        float a = this.g.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        canvas.drawRoundRect(rectF, hm.L(8.0f), hm.L(8.0f), this.o.a);
        if (this.j != null) {
            canvas.saveLayerAlpha(rectF, op7.d4, 31);
        }
        Drawable drawable = this.i;
        Drawable drawable2 = drawable;
        if (drawable == null) {
            qw3 f5 = uw3.f(null);
            this.i = f5;
            boolean A = um8.A(f5);
            drawable2 = f5;
            if (A) {
                f5.a = false;
                drawable2 = f5;
            }
        }
        if (drawable2 != null) {
            float L = hm.L(24.0f) / 2;
            this.i.setBounds((int) ((rectF.left + hm.L(18.0f)) - L), (int) (((this.c / 2.0f) + rectF.top) - L), (int) (rectF.left + hm.L(18.0f) + L), (int) ((this.c / 2.0f) + rectF.top + L));
            this.i.draw(canvas);
        }
        if (this.j != null) {
            RectF rectF2 = hm.P;
            rectF2.set(rectF.left + hm.L(18.55f), ((rectF.top + this.c) - hm.L(5.0f)) - hm.L(12.55f), rectF.left + hm.L(29.45f), rectF.left + hm.L(31.0f));
            canvas.drawRoundRect(rectF2, hm.L(6.0f), hm.L(6.0f), this.n);
            this.j.setBounds((int) (rectF.left + hm.L(18.0f)), (int) (((rectF.top + this.c) - hm.L(5.0f)) - hm.L(12.0f)), (int) (rectF.left + hm.L(30.0f)), (int) ((rectF.top + this.c) - hm.L(5.0f)));
            this.j.draw(canvas);
            canvas.restore();
        }
        mk9.n(this.k.getHeight(), 2.0f, (this.c / 2.0f) + rectF.top, (rectF.left + hm.L(6 + (this.i != null ? 28 : 0))) - this.m, canvas);
        this.k.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ay3(dy3 dy3Var, CharSequence charSequence) {
        super(dy3Var);
        this.o = dy3Var;
        this.a = (byte) 5;
        TextPaint textPaint = dy3Var.b;
        StaticLayout staticLayout = new StaticLayout(TextUtils.ellipsize(charSequence, textPaint, hm.q.x * 0.8f, TextUtils.TruncateAt.END), textPaint, 99999, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        this.k = staticLayout;
        this.l = staticLayout.getLineCount() > 0 ? this.k.getLineWidth(0) : 0.0f;
        this.m = this.k.getLineCount() > 0 ? this.k.getLineLeft(0) : 0.0f;
        this.b = hm.N(12.0f) + this.l;
        this.c = hm.N(36.0f);
    }
}
