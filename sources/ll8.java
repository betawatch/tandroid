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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ll8 extends View {
    public final Paint a;
    public final uo b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final uo h;
    public String n;
    public boolean r;
    public final sn s;
    public boolean w;
    public int x;

    public ll8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        h63 h63Var = h63.h;
        this.s = new sn(this, 0L, 350L, h63Var);
        paint.setColor(2130706432);
        uo uoVar = new uo(false, true, true);
        this.b = uoVar;
        uoVar.n(0.3f, 320L, h63Var);
        uoVar.u(-1);
        uoVar.w(nm.M(14.0f));
        uoVar.x(nm.o());
        uoVar.setCallback(this);
        uoVar.t("0", true, true);
        Point point = nm.q;
        uoVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(nm.M(14.0f));
        textPaint.setTypeface(nm.o());
        c();
        uo uoVar2 = new uo(false, true, true);
        this.h = uoVar2;
        uoVar2.n(0.3f, 320L, h63Var);
        uoVar2.u(-1);
        uoVar2.w(nm.M(14.0f));
        uoVar2.x(nm.o());
        uoVar2.setCallback(this);
        uoVar2.t("0", true, true);
        uoVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        boolean z2 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (ki6.D0().B != null && !TextUtils.equals(this.n, ki6.D0().B.c)) {
            c();
        }
        this.b.t(String.format("%d", Integer.valueOf(ki6.a0 ? max2 : max)), (!z || this.w || ki6.a0) ? false : true, true);
        if (!ki6.a0) {
            max = max2;
        }
        String format = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !ki6.a0) {
            z2 = true;
        }
        this.h.t(format, z2, true);
        this.w = !z;
    }

    public final void c() {
        this.n = ki6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(ki6.M0(2131747394, null).replace("%1$d", "").replace("%2$d", ""), this.c, nm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
                this.s.f(true, z ? 1.0f : 0.0f);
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
        float f = this.s.f(false, this.r ? 1.0f : 0.0f);
        if (f <= 0.0f) {
            return;
        }
        uo uoVar = this.b;
        float c = uoVar.c() + this.e;
        uo uoVar2 = this.h;
        float c2 = uoVar2.c() + c + nm.M(18.0f);
        float f2 = ((1.0f - f) * (-nm.M(8.0f))) + this.x;
        RectF rectF = nm.P;
        rectF.set((getWidth() - c2) / 2.0f, nm.O(10.0f) + f2, (getWidth() + c2) / 2.0f, nm.O(33.0f) + f2);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, nm.O(12.0f), nm.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + nm.M(9.0f), f2 + nm.M(9.5f));
        uoVar.setBounds(0, 0, (int) uoVar.c(), nm.M(23.0f));
        int i = (int) (f * 255.0f);
        uoVar.C = i;
        uoVar.draw(canvas);
        canvas.translate(uoVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (nm.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        uoVar2.setBounds(0, 0, (int) uoVar2.c(), nm.M(23.0f));
        uoVar2.C = i;
        uoVar2.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + nm.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(43.0f) + this.x, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.h == drawable || super.verifyDrawable(drawable);
    }
}
