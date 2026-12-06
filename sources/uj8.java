// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uj8 extends View {
    public final Paint a;
    public final zn b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final zn h;
    public String n;
    public boolean r;
    public final zm s;
    public boolean w;
    public int x;

    public uj8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        n63 n63Var = n63.h;
        this.s = new zm(this, 0L, 350L, n63Var);
        paint.setColor(2130706432);
        zn znVar = new zn(false, true, true);
        this.b = znVar;
        znVar.n(0.3f, 320L, n63Var);
        znVar.u(-1);
        znVar.w(ul.M(14.0f));
        znVar.x(ul.o());
        znVar.setCallback(this);
        znVar.t("0", true, true);
        Point point = ul.q;
        znVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(ul.M(14.0f));
        textPaint.setTypeface(ul.o());
        c();
        zn znVar2 = new zn(false, true, true);
        this.h = znVar2;
        znVar2.n(0.3f, 320L, n63Var);
        znVar2.u(-1);
        znVar2.w(ul.M(14.0f));
        znVar2.x(ul.o());
        znVar2.setCallback(this);
        znVar2.t("0", true, true);
        znVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        boolean z2 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (fg6.D0().B != null && !TextUtils.equals(this.n, fg6.D0().B.c)) {
            c();
        }
        this.b.t(String.format("%d", Integer.valueOf(fg6.a0 ? max2 : max)), (!z || this.w || fg6.a0) ? false : true, true);
        if (!fg6.a0) {
            max = max2;
        }
        String format = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !fg6.a0) {
            z2 = true;
        }
        this.h.t(format, z2, true);
        this.w = !z;
    }

    public final void c() {
        this.n = fg6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(fg6.M0(2131747504, null).replace("%1$d", "").replace("%2$d", ""), this.c, ul.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
        this.d = staticLayout;
        if (staticLayout.getLineCount() >= 1) {
            this.e = this.d.getLineWidth(0);
            this.f = this.d.getLineDescent(0);
        } else {
            this.e = 0.0f;
            this.f = 0.0f;
        }
    }

    public final void d(boolean z, boolean z2) {
        if (this.r != z) {
            this.r = z;
            if (!z) {
                this.w = true;
            }
            if (!z2) {
                this.s.e(true, z ? 1.0f : 0.0f);
            }
            invalidate();
        }
    }

    @Override // android.view.View
    public final boolean isShown() {
        return this.r;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.s.e(false, this.r ? 1.0f : 0.0f);
        if (e <= 0.0f) {
            return;
        }
        zn znVar = this.b;
        float c = znVar.c() + this.e;
        zn znVar2 = this.h;
        float c2 = znVar2.c() + c + ul.M(18.0f);
        float f = ((1.0f - e) * (-ul.M(8.0f))) + this.x;
        RectF rectF = ul.P;
        rectF.set((getWidth() - c2) / 2.0f, ul.O(10.0f) + f, (getWidth() + c2) / 2.0f, ul.O(33.0f) + f);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * e));
        canvas.drawRoundRect(rectF, ul.O(12.0f), ul.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + ul.M(9.0f), f + ul.M(9.5f));
        znVar.setBounds(0, 0, (int) znVar.c(), ul.M(23.0f));
        int i = (int) (e * 255.0f);
        znVar.C = i;
        znVar.draw(canvas);
        canvas.translate(znVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (ul.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        znVar2.setBounds(0, 0, (int) znVar2.c(), ul.M(23.0f));
        znVar2.C = i;
        znVar2.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + ul.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), er8.B(43.0f, this.x, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.h == drawable || super.verifyDrawable(drawable);
    }
}
