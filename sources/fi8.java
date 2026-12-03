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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class fi8 extends View {
    public final Paint a;
    public final un b;
    public final TextPaint c;
    public StaticLayout d;
    public float e;
    public float f;
    public final un h;
    public String n;
    public boolean r;
    public final um s;
    public boolean w;
    public int x;

    public fi8(Activity activity) {
        super(activity);
        Paint paint = new Paint(1);
        this.a = paint;
        TextPaint textPaint = new TextPaint(1);
        this.c = textPaint;
        this.r = false;
        k63 k63Var = k63.h;
        this.s = new um(this, 0L, 350L, k63Var);
        paint.setColor(2130706432);
        un unVar = new un(false, true, true);
        this.b = unVar;
        unVar.n(0.3f, 320L, k63Var);
        unVar.u(-1);
        unVar.w(pl.M(14.0f));
        unVar.x(pl.o());
        unVar.setCallback(this);
        unVar.t("0", true, true);
        Point point = pl.q;
        unVar.N = point.x;
        textPaint.setColor(-1);
        textPaint.setTextSize(pl.M(14.0f));
        textPaint.setTypeface(pl.o());
        c();
        un unVar2 = new un(false, true, true);
        this.h = unVar2;
        unVar2.n(0.3f, 320L, k63Var);
        unVar2.u(-1);
        unVar2.w(pl.M(14.0f));
        unVar2.x(pl.o());
        unVar2.setCallback(this);
        unVar2.t("0", true, true);
        unVar2.N = point.x;
    }

    public final void a(int i, int i2) {
        b(i, i2, true);
    }

    public final void b(int i, int i2, boolean z) {
        boolean z2 = false;
        int max = Math.max(0, i);
        int max2 = Math.max(max, i2);
        if (qf6.D0().B != null && !TextUtils.equals(this.n, qf6.D0().B.c)) {
            c();
        }
        this.b.t(String.format("%d", Integer.valueOf(qf6.a0 ? max2 : max)), (!z || this.w || qf6.a0) ? false : true, true);
        if (!qf6.a0) {
            max = max2;
        }
        String format = String.format("%d", Integer.valueOf(max));
        if (z && !this.w && !qf6.a0) {
            z2 = true;
        }
        this.h.t(format, z2, true);
        this.w = !z;
    }

    public final void c() {
        this.n = qf6.D0().B.c;
        StaticLayout staticLayout = new StaticLayout(qf6.M0(2131747543, null).replace("%1$d", "").replace("%2$d", ""), this.c, pl.M(200.0f), Layout.Alignment.ALIGN_CENTER, 1.0f, 0.0f, false);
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
        un unVar = this.b;
        float c = unVar.c() + this.e;
        un unVar2 = this.h;
        float c2 = unVar2.c() + c + pl.M(18.0f);
        float f = ((1.0f - e) * (-pl.M(8.0f))) + this.x;
        RectF rectF = pl.P;
        rectF.set((getWidth() - c2) / 2.0f, pl.O(10.0f) + f, (getWidth() + c2) / 2.0f, pl.O(33.0f) + f);
        Paint paint = this.a;
        int alpha = paint.getAlpha();
        paint.setAlpha((int) (alpha * e));
        canvas.drawRoundRect(rectF, pl.O(12.0f), pl.O(12.0f), paint);
        paint.setAlpha(alpha);
        canvas.save();
        canvas.translate(((getWidth() - c2) / 2.0f) + pl.M(9.0f), f + pl.M(9.5f));
        unVar.setBounds(0, 0, (int) unVar.c(), pl.M(23.0f));
        int i = (int) (e * 255.0f);
        unVar.C = i;
        unVar.draw(canvas);
        canvas.translate(unVar.c(), 0.0f);
        canvas.save();
        canvas.translate((-(this.d.getWidth() - this.e)) / 2.0f, ((this.f / 2.0f) + (pl.M(23.0f) - this.d.getHeight())) / 2.0f);
        this.c.setAlpha(i);
        this.d.draw(canvas);
        canvas.restore();
        canvas.translate(this.e, 0.0f);
        unVar2.setBounds(0, 0, (int) unVar2.c(), pl.M(23.0f));
        unVar2.C = i;
        unVar2.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        this.x = a.getCurrentActionBarHeight() + pl.m;
        this.b.N = size;
        this.h.N = size;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), op8.E(43.0f, this.x, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.h == drawable || super.verifyDrawable(drawable);
    }
}
