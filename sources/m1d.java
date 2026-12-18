// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class m1d extends View implements gs4 {
    public Paint a;
    public Paint b;
    public jo c;
    public boolean d;
    public hn e;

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
            this.e.e(true, z ? 1.0f : 0.0f);
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Paint paint = this.b;
        jo joVar = this.c;
        super.onDraw(canvas);
        float e = this.e.e(false, this.d ? 1.0f : 0.0f);
        float M = cm.M(12.66f) * e;
        float c = joVar.c() + M;
        RectF rectF = cm.P;
        rectF.set(((getWidth() - c) / 2.0f) - cm.M(8.0f), cm.M(18.0f), ((getWidth() + c) / 2.0f) + cm.M(8.0f), cm.M(40.0f));
        canvas.drawRoundRect(rectF, cm.M(18.0f), cm.M(18.0f), this.a);
        if (e > 0.0f) {
            paint.setAlpha((int) (Utilities.i((((float) Math.sin(((System.currentTimeMillis() % 2000) / 1000.0f) * 3.141592653589793d)) / 4.0f) + 0.75f, 1.0f, 0.0f) * 255.0f));
            invalidate();
            canvas.drawCircle(rectF.left + cm.M(10.66f), rectF.centerY(), cm.M(4.0f) * e, paint);
        }
        joVar.setBounds((int) (rectF.left + M), ((int) rectF.top) - cm.M(1.0f), (int) rectF.right, (int) rectF.bottom);
        joVar.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(45.0f), TLObject.FLAG_30));
    }

    @Override // gs4
    public void setInvert(float f) {
        this.a.setColor(lq2.f(f, 1056964608, TLObject.FLAG_28));
        this.c.u(lq2.f(f, -1, -16777216));
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}
