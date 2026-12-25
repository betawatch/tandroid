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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class at8 extends View {
    public final Paint a;
    public final jp b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final jp h;
    public String n;
    public boolean r;
    public final io s;
    public boolean w;
    public int x;

    public at8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        k93 k93Var = k93.h;
        this.s = new io(this, 0L, 350L, k93Var);
        paint.setColor(2130706432);
        jp jpVar = new jp(false, true, true);
        this.b = jpVar;
        jpVar.n(0.3f, 320L, k93Var);
        jpVar.u(-1);
        jpVar.w(cn.M(14.0f));
        jpVar.x(cn.o());
        jpVar.setCallback(this);
        jpVar.t("0", true, true);
        Point point = cn.q;
        jpVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(cn.M(14.0f));
        textPaint.setTypeface(cn.o());
        c();
        jp jpVar2 = new jp(false, true, true);
        this.h = jpVar2;
        jpVar2.n(0.3f, 320L, k93Var);
        jpVar2.u(-1);
        jpVar2.w(cn.M(14.0f));
        jpVar2.x(cn.o());
        jpVar2.setCallback(this);
        jpVar2.t("0", true, true);
        jpVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        boolean z2 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (uo6.D0().B != null && !TextUtils.equals(this.n, uo6.D0().B.c)) {
            c();
        }
        this.b.t(String.format("%d", Integer.valueOf(uo6.a0 ? max2 : max)), (!z || this.w || uo6.a0) ? false : true, true);
        if (!uo6.a0) {
            max = max2;
        }
        String format = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !uo6.a0) {
            z2 = true;
        }
        this.h.t(format, z2, true);
        this.w = !z;
    }

    public final void c() {
        this.n = uo6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(uo6.M0(2131747394, null).replace("%1$d", "").replace("%2$d", ""), this.c, cn.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        jp jpVar = this.b;
        float c = jpVar.c() + this.e;
        jp jpVar2 = this.h;
        float c2 = jpVar2.c() + c + cn.M(18.0f);
        float f2 = ((1.0f - f) * (-cn.M(8.0f))) + this.x;
        RectF rectF = cn.P;
        rectF.set((getWidth() - c2) / 2.0f, cn.O(10.0f) + f2, (getWidth() + c2) / 2.0f, cn.O(33.0f) + f2);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, cn.O(12.0f), cn.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + cn.M(9.0f), f2 + cn.M(9.5f));
        jpVar.setBounds(0, 0, (int) jpVar.c(), cn.M(23.0f));
        int i = (int) (f * 255.0f);
        jpVar.C = i;
        jpVar.draw(canvas);
        canvas.translate(jpVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (cn.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        jpVar2.setBounds(0, 0, (int) jpVar2.c(), cn.M(23.0f));
        jpVar2.C = i;
        jpVar2.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + cn.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(43.0f) + this.x, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.h == drawable || super.verifyDrawable(drawable);
    }
}
