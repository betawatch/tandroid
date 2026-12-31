// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class t87 extends Drawable {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public t87(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = new Paint(1);
                Paint paint = new Paint(1);
                this.d = paint;
                this.e = new Matrix();
                paint.setStyle(Paint.Style.STROKE);
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                break;
        }
    }

    public final void b(int i, int i2) {
        ((Paint) this.c).setShader(new LinearGradient(0.0f, 0.0f, 0.0f, pm.M(28.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                a79 a79Var = (a79) this.d;
                a79 a79Var2 = (a79) this.c;
                Rect rect = pm.Q;
                rect.set(getBounds().centerX() - pm.M(12.0f), getBounds().centerY() - pm.M(12.0f), pm.M(12.0f) + getBounds().centerX(), pm.M(12.0f) + getBounds().centerY());
                if (((a79) this.e).w()) {
                    a79 a79Var3 = (a79) this.e;
                    boolean z = this.b;
                    if (a79Var3 != (z ? a79Var2 : a79Var)) {
                        if (z) {
                            a79Var = a79Var2;
                        }
                        this.e = a79Var;
                        a79Var.I(a79Var.e[0] - 1);
                    }
                }
                ((a79) this.e).setBounds(rect);
                ((a79) this.e).draw(canvas);
                break;
            default:
                Paint paint = (Paint) this.d;
                float M = pm.M(10.0f);
                RectF rectF = pm.P;
                rectF.set(getBounds());
                Matrix matrix = (Matrix) this.e;
                matrix.reset();
                matrix.postTranslate(rectF.left, rectF.top);
                canvas.drawRoundRect(rectF, M, M, (Paint) this.c);
                if (this.b) {
                    float M2 = pm.M(1.0f);
                    paint.setStrokeWidth(M2);
                    matrix.reset();
                    matrix.postTranslate(rectF.left, rectF.top);
                    float f = M2 / 2.0f;
                    rectF.inset(f, f);
                    canvas.drawRoundRect(rectF, M, M, paint);
                    break;
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 0:
                return pm.M(24.0f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return pm.M(24.0f);
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        byte b = this.a;
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                ((a79) this.c).setAlpha(i);
                ((a79) this.d).setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                ((a79) this.c).setColorFilter(colorFilter);
                ((a79) this.d).setColorFilter(colorFilter);
                break;
        }
    }

    private final void a(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }
}
