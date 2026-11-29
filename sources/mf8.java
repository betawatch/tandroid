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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class mf8 extends View {
    public final Paint a;
    public final io b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final io h;
    public String n;
    public boolean r;
    public final mn s;
    public boolean w;
    public int x;

    public mf8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        r53 r53Var = r53.h;
        this.s = new mn(this, 0L, 350L, r53Var);
        paint.setColor(2130706432);
        io ioVar = new io(false, true, true);
        this.b = ioVar;
        ioVar.n(0.3f, 320L, r53Var);
        ioVar.u(-1);
        ioVar.w(hm.L(14.0f));
        ioVar.x(hm.o());
        ioVar.setCallback(this);
        ioVar.t("0", true, true);
        Point point = hm.q;
        ioVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(hm.L(14.0f));
        textPaint.setTypeface(hm.o());
        c();
        io ioVar2 = new io(false, true, true);
        this.h = ioVar2;
        ioVar2.n(0.3f, 320L, r53Var);
        ioVar2.u(-1);
        ioVar2.w(hm.L(14.0f));
        ioVar2.x(hm.o());
        ioVar2.setCallback(this);
        ioVar2.t("0", true, true);
        ioVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        boolean z2 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (nd6.D0().B != null && !TextUtils.equals(this.n, nd6.D0().B.c)) {
            c();
        }
        this.b.t(String.format("%d", Integer.valueOf(nd6.a0 ? max2 : max)), (!z || this.w || nd6.a0) ? false : true, true);
        if (!nd6.a0) {
            max = max2;
        }
        String format = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !nd6.a0) {
            z2 = true;
        }
        this.h.t(format, z2, true);
        this.w = !z;
    }

    public final void c() {
        this.n = nd6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(nd6.M0(2131747524, null).replace("%1$d", "").replace("%2$d", ""), this.c, hm.L(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        io ioVar = this.b;
        float c = ioVar.c() + this.e;
        io ioVar2 = this.h;
        float c2 = ioVar2.c() + c + hm.L(18.0f);
        float f = ((1.0f - e) * (-hm.L(8.0f))) + this.x;
        RectF rectF = hm.P;
        rectF.set((getWidth() - c2) / 2.0f, hm.N(10.0f) + f, (getWidth() + c2) / 2.0f, hm.N(33.0f) + f);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * e));
        canvas.drawRoundRect(rectF, hm.N(12.0f), hm.N(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + hm.L(9.0f), f + hm.L(9.5f));
        ioVar.setBounds(0, 0, (int) ioVar.c(), hm.L(23.0f));
        int i = (int) (e * 255.0f);
        ioVar.C = i;
        ioVar.draw(canvas);
        canvas.translate(ioVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (hm.L(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        ioVar2.setBounds(0, 0, (int) ioVar2.c(), hm.L(23.0f));
        ioVar2.C = i;
        ioVar2.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + hm.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), um8.E(43.0f, this.x, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.h == drawable || super.verifyDrawable(drawable);
    }
}
