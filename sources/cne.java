// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class cne extends View implements ft4 {
    public Paint a;
    public Paint b;
    public hp c;
    public boolean d;
    public go e;

    public final void a(long j, boolean z) {
        long j2 = j % 60;
        long j3 = (j - j2) / 60;
        StringBuilder sb = new StringBuilder(5);
        if (j3 < 10) {
            sb.append('0');
        }
        sb.append(j3);
        sb.append(':');
        if (j2 < 10) {
            sb.append('0');
        }
        sb.append(j2);
        this.c.t(sb, z, true);
    }

    public final void b(boolean z, boolean z2) {
        this.d = z;
        if (!z2) {
            this.e.f(true, z ? 1.0f : 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.b;
        hp hpVar = this.c;
        super.onDraw(canvas);
        float f = this.e.f(false, this.d ? 1.0f : 0.0f);
        float M = an.M(12.66f) * f;
        float c = hpVar.c() + M;
        RectF rectF = an.P;
        rectF.set(((getWidth() - c) / 2.0f) - an.M(8.0f), an.M(18.0f), ((getWidth() + c) / 2.0f) + an.M(8.0f), an.M(40.0f));
        canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), this.a);
        if (f > 0.0f) {
            paint.setAlpha((int) (Utilities.i((((float) Math.sin(((System.currentTimeMillis() % 2000) / 1000.0f) * 3.141592653589793d)) / 4.0f) + 0.75f, 1.0f, 0.0f) * 255.0f));
            invalidate();
            canvas.drawCircle(rectF.left + an.M(10.66f), rectF.centerY(), an.M(4.0f) * f, paint);
        }
        hpVar.setBounds((int) (rectF.left + M), ((int) rectF.top) - an.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        hpVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(45.0f), TLObject.FLAG_30));
    }

    @Override // ft4
    public void setInvert(float f) {
        this.a.setColor(gr2.f(f, 1056964608, TLObject.FLAG_28));
        this.c.u(gr2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
