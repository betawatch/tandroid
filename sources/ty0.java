// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ty0 {
    public final xy0 a;
    public final RectF b = new RectF();
    public final float[] c = new float[8];
    private final Path d = new Path();
    public final Paint e = new Paint(1);

    public ty0(xy0 xy0Var) {
        this.a = xy0Var;
    }

    public final void a(Canvas canvas, boolean z, boolean z2, int i, float f) {
        xy0 xy0Var = this.a;
        int i2 = (int) ((z2 ? 0 : (int) xy0Var.H) * f);
        int M = pl.M(10.0f) * Math.min(1, i2 / pl.M(60.0f));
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
        float y = (xy0Var.getY() + xy0Var.getHeight()) - i2;
        RectF rectF = this.b;
        rectF.set(0.0f, 0.0f, i, y);
        this.d.addRoundRect(rectF, fArr, Path.Direction.CW);
        Paint paint = this.e;
        paint.setAlpha(0);
        if (z) {
            paint.setShadowLayer(pl.M(2.0f), 0.0f, pl.M(1.0f), TLObject.FLAG_28);
            canvas.drawPath(this.d, paint);
        }
        canvas.clipPath(this.d);
    }
}
