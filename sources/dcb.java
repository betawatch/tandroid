// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class dcb extends Drawable {
    public final Paint a;
    public final LinearGradient[] b;
    public final Matrix c;
    public final io d;
    private final Path e;
    public final pib f;
    public int g;
    public int h;

    public dcb() {
        Paint paint = new Paint(1);
        Paint paint2 = new Paint(1);
        this.a = new Paint(1);
        this.b = new LinearGradient[2];
        this.c = new Matrix();
        this.d = new io(1.0f, new gab((Object) this, (byte) 3), 0L, 420L, k93.h);
        this.e = new Path();
        this.f = new pib(1, 45);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint.setColor(117440511);
        paint.setStrokeWidth(cn.O(1.0f));
        paint2.setStyle(style);
        paint2.setColor(301989887);
        paint2.setStrokeWidth(cn.O(0.6666667f));
    }

    public final void a(int i, int i2) {
        if (this.g == i && this.h == i2) {
            return;
        }
        LinearGradient[] linearGradientArr = this.b;
        linearGradientArr[0] = linearGradientArr[1];
        this.g = i;
        this.h = i2;
        linearGradientArr[1] = new LinearGradient(0.0f, 0.0f, 100.0f, 0.0f, new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.d.f(true, 0.0f);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        cn.P.set(getBounds());
        float M = cn.M(24.0f);
        int i = 0;
        float f = this.d.f(false, 1.0f);
        while (true) {
            LinearGradient[] linearGradientArr = this.b;
            if (i >= linearGradientArr.length) {
                this.e.rewind();
                Path path = this.e;
                RectF rectF = cn.P;
                path.addRoundRect(rectF, M, M, Path.Direction.CW);
                canvas.save();
                canvas.clipPath(this.e);
                pib pibVar = this.f;
                pibVar.g(rectF);
                pibVar.h = 30.0f;
                pibVar.d();
                pibVar.a(canvas, d7c.q1(0.6f, -1));
                invalidateSelf();
                canvas.restore();
                cn.Q(canvas, rectF, M);
                return;
            }
            if (linearGradientArr[i] != null) {
                float pow = (float) Math.pow(1.0f - Math.abs(i - f), 0.5d);
                if (pow > 0.0f) {
                    Matrix matrix = this.c;
                    matrix.reset();
                    RectF rectF2 = cn.P;
                    matrix.postScale(rectF2.width() / 100.0f, 1.0f);
                    linearGradientArr[i].setLocalMatrix(matrix);
                    LinearGradient linearGradient = linearGradientArr[i];
                    Paint paint = this.a;
                    paint.setShader(linearGradient);
                    paint.setAlpha((int) (pow * 255.0f));
                    canvas.drawRoundRect(rectF2, M, M, paint);
                }
            }
            i++;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
