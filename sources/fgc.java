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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class fgc extends Drawable {
    public final Drawable a;
    public final Drawable b;
    public final TextPaint c;
    public final TextPaint d;
    public final TextPaint e;
    public final Paint f;
    public final RectF g;
    public final u51 h;
    public final tk2 i;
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

    public fgc() {
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.d = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        this.e = textPaint3;
        this.f = new Paint(1);
        this.g = new RectF();
        u51 u51Var = new u51((View) null);
        this.h = u51Var;
        this.i = new tk2(new v59(this, (byte) 18));
        this.s = pl.M(62.33f);
        this.t = pl.M(12.0f);
        this.u = pl.M(30.0f);
        this.v = pl.M(15.0f);
        this.w = pl.M(7.0f);
        this.x = pl.M(12.0f);
        this.y = pl.M(2.0f);
        this.a = a.b.getDrawable(R.drawable.send_plane_26).mutate();
        this.b = a.b.getDrawable(R.drawable.large_unsupported).mutate();
        u51Var.f = new byb(this, (byte) 15);
        textPaint.setTypeface(pl.o());
        textPaint.setTextSize(pl.M(14.0f));
        textPaint2.setTextSize(pl.M(12.0f));
        textPaint3.setTypeface(pl.o());
        textPaint3.setTextSize(pl.M(14.0f));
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
        int M = (((i - this.s) - ((int) ((this.t << 1) + measureText))) - this.x) - pl.M(11.0f);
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
        int w0 = wtb.w0(null, wtb.Zc, false);
        PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
        this.a.setColorFilter(new PorterDuffColorFilter(w0, mode));
        this.b.setColorFilter(new PorterDuffColorFilter(wtb.p1(0.11f, -16777216), mode));
        this.c.setColor(w0);
        this.d.setColor(mo2.o(w0, es7.I2));
        this.e.setColor(w0);
        this.f.setColor(wtb.p1(0.11f, -16777216));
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
        int M = i2 - pl.M(11.0f);
        float f = centerY - (this.u / 2);
        RectF rectF = this.g;
        rectF.set(M - ((int) (width + (i3 << 1))), f, M, r6 + r5);
        float a = this.h.a(0.05f);
        canvas.save();
        canvas.scale(a, a, rectF.centerX(), rectF.centerY());
        wtb.p1(0.18f, -1);
        int i4 = this.v;
        canvas.drawRoundRect(rectF, i4, i4, this.f);
        canvas.save();
        canvas.translate(r3 + i3, ((r5 - this.m.getHeight()) / 2.0f) + f);
        this.m.draw(canvas);
        canvas.restore();
        canvas.restore();
        float M2 = pl.M(29.66f) + i;
        float f2 = centerY + 1;
        Drawable drawable = this.b;
        dt3.d(drawable, M2, f2, 17);
        drawable.draw(canvas);
        float M3 = pl.M(29.66f) + i;
        Drawable drawable2 = this.a;
        dt3.d(drawable2, M3, f2, 17);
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
