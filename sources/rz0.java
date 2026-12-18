// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rz0 {
    public final vz0 a;
    public final RectF b = new RectF();
    public final float[] c = new float[8];
    private final Path d = new Path();
    public final Paint e = new Paint(1);

    public rz0(vz0 vz0Var) {
        this.a = vz0Var;
    }

    public final void a(Canvas canvas, boolean z, boolean z2, int i, float f) {
        vz0 vz0Var = this.a;
        int i2 = (int) ((z2 ? 0 : (int) vz0Var.K) * f);
        int M = cm.M(10.0f) * Math.min(1, i2 / cm.M(60.0f));
        if (i2 <= 0) {
            return;
        }
        float[] fArr = this.c;
        fArr[3] = 0.0f;
        fArr[2] = 0.0f;
        fArr[1] = 0.0f;
        fArr[0] = 0.0f;
        float f2 = M;
        fArr[7] = f2;
        fArr[6] = f2;
        fArr[5] = f2;
        fArr[4] = f2;
        this.d.rewind();
        float y = (vz0Var.getY() + vz0Var.getHeight()) - i2;
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, i, y);
        this.d.addRoundRect(rectF, fArr, Path.Direction.CW);
        Paint paint = this.e;
        paint.setAlpha(0);
        if (z) {
            paint.setShadowLayer(cm.M(2.0f), 0.0f, cm.M(1.0f), TLObject.FLAG_28);
            canvas.drawPath(this.d, paint);
        }
        canvas.clipPath(this.d);
    }
}
