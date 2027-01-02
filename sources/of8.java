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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class of8 extends View {
    public final Paint a;
    public final wo b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final wo h;
    public String n;
    public boolean r;
    public final un s;
    public boolean w;
    public int x;

    public of8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        q33 q33Var = q33.h;
        this.s = new un(this, 0L, 350L, q33Var);
        paint.setColor(2130706432);
        wo woVar = new wo(false, true, true);
        this.b = woVar;
        woVar.n(0.3f, 320L, q33Var);
        woVar.u(-1);
        woVar.w(pm.M(14.0f));
        woVar.x(pm.o());
        woVar.setCallback(this);
        woVar.t("0", true, true);
        Point point = pm.q;
        woVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(pm.M(14.0f));
        textPaint.setTypeface(pm.o());
        c();
        wo woVar2 = new wo(false, true, true);
        this.h = woVar2;
        woVar2.n(0.3f, 320L, q33Var);
        woVar2.u(-1);
        woVar2.w(pm.M(14.0f));
        woVar2.x(pm.o());
        woVar2.setCallback(this);
        woVar2.t("0", true, true);
        woVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        boolean z2 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (md6.D0().B != null && !TextUtils.equals(this.n, md6.D0().B.c)) {
            c();
        }
        this.b.t(String.format("%d", Integer.valueOf(md6.a0 ? max2 : max)), (!z || this.w || md6.a0) ? false : true, true);
        if (!md6.a0) {
            max = max2;
        }
        String format = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !md6.a0) {
            z2 = true;
        }
        this.h.t(format, z2, true);
        this.w = !z;
    }

    public final void c() {
        this.n = md6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(md6.M0(2131747361, null).replace("%1$d", "").replace("%2$d", ""), this.c, pm.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        wo woVar = this.b;
        float c = woVar.c() + this.e;
        wo woVar2 = this.h;
        float c2 = woVar2.c() + c + pm.M(18.0f);
        float f2 = ((1.0f - f) * (-pm.M(8.0f))) + this.x;
        RectF rectF = pm.P;
        rectF.set((getWidth() - c2) / 2.0f, pm.O(10.0f) + f2, (getWidth() + c2) / 2.0f, pm.O(33.0f) + f2);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * f));
        canvas.drawRoundRect(rectF, pm.O(12.0f), pm.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + pm.M(9.0f), f2 + pm.M(9.5f));
        woVar.setBounds(0, 0, (int) woVar.c(), pm.M(23.0f));
        int i = (int) (f * 255.0f);
        woVar.C = i;
        woVar.draw(canvas);
        canvas.translate(woVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (pm.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        woVar2.setBounds(0, 0, (int) woVar2.c(), pm.M(23.0f));
        woVar2.C = i;
        woVar2.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + pm.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(43.0f) + this.x, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.h == drawable || super.verifyDrawable(drawable);
    }
}
