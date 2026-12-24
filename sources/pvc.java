// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class pvc extends Drawable {
    public final Drawable a;
    public final Drawable b;
    public final TextPaint c;
    public final TextPaint d;
    public final TextPaint e;
    public final Paint f;
    public final RectF g;
    public final v71 h;
    public final tn2 i;
    public Runnable j;
    public StaticLayout k;
    public StaticLayout l;
    public StaticLayout m;
    public String n;
    public String o;
    public String p;
    public int q;
    public int r;
    public final int s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;

    public pvc() {
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint(1);
        this.g = new RectF();
        v71 v71Var = new v71((View) null);
        this.h = v71Var;
        this.i = new tn2(new eg9(this, (byte) 24));
        this.s = cn.M(62.33f);
        this.t = cn.M(12.0f);
        this.u = cn.M(30.0f);
        this.v = cn.M(15.0f);
        this.w = cn.M(7.0f);
        this.x = cn.M(12.0f);
        this.y = cn.M(2.0f);
        this.a = a.b.getDrawable(R.drawable.send_plane_26).mutate();
        this.b = a.b.getDrawable(R.drawable.large_unsupported).mutate();
        v71Var.f = new bpc(this, (byte) 8);
        textPaint.setTypeface(cn.o());
        textPaint.setTextSize(cn.M(14.0f));
        textPaint2.setTextSize(cn.M(12.0f));
        textPaint3.setTypeface(cn.o());
        textPaint3.setTextSize(cn.M(14.0f));
        b();
    }

    public final int a(int i) {
        this.q = i;
        String str = this.p;
        int length = str.length();
        TextPaint textPaint = this.e;
        float measureText = textPaint.measureText((CharSequence) str, 0, length);
        String str2 = this.p;
        int ceil = (int) Math.ceil(measureText);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        this.m = new StaticLayout(str2, textPaint, ceil, alignment, 1.0f, 0.0f, false);
        int M = (((i - this.s) - ((int) ((this.t << 1) + measureText))) - this.x) - cn.M(11.0f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        TextPaint textPaint2 = this.c;
        this.k = new StaticLayout(TextUtils.ellipsize(this.n, textPaint2, M, truncateAt), textPaint2, M, alignment, 1.0f, 0.0f, false);
        this.l = new StaticLayout(this.o, this.d, M, alignment, 1.0f, 0.0f, false);
        int max = Math.max(this.l.getHeight() + this.k.getHeight() + this.y, this.u) + (this.w << 1);
        this.r = max;
        setBounds(0, 0, this.q, max);
        return this.r;
    }

    public final void b() {
        int v0 = l8c.v0(null, l8c.Tc, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.a.setColorFilter(new PorterDuffColorFilter(v0, mode));
        this.b.setColorFilter(new PorterDuffColorFilter(l8c.q1(0.11f, -16777216), mode));
        this.c.setColor(v0);
        this.d.setColor(or2.p(v0, j38.I2));
        this.e.setColor(v0);
        this.f.setColor(l8c.q1(0.11f, -16777216));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.k == null || this.l == null || this.m == null) {
            return;
        }
        int i = getBounds().left;
        int i2 = getBounds().right;
        int centerY = getBounds().centerY();
        int height = centerY - ((this.l.getHeight() + (this.k.getHeight() + this.y)) / 2);
        canvas.save();
        canvas.translate(this.s + i, height);
        this.k.draw(canvas);
        canvas.translate(0.0f, this.k.getHeight() + r4);
        this.l.draw(canvas);
        canvas.restore();
        float width = this.m.getWidth();
        int i3 = this.t;
        int M = i2 - cn.M(11.0f);
        float f = centerY - (this.u / 2);
        RectF rectF = this.g;
        rectF.set(M - ((int) (width + (i3 << 1))), f, M, r6 + r5);
        float a = this.h.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        l8c.q1(0.18f, -1);
        int i4 = this.v;
        canvas.drawRoundRect(rectF, i4, i4, this.f);
        canvas.save();
        canvas.translate(r3 + i3, ((r5 - this.m.getHeight()) / 2.0f) + f);
        this.m.draw(canvas);
        canvas.restore();
        canvas.restore();
        float M2 = cn.M(29.66f) + i;
        float f2 = centerY + 1;
        Drawable drawable = this.b;
        yx3.d(drawable, M2, f2, 17);
        drawable.draw(canvas);
        float M3 = cn.M(29.66f) + i;
        Drawable drawable2 = this.a;
        yx3.d(drawable2, M3, f2, 17);
        drawable2.draw(canvas);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
