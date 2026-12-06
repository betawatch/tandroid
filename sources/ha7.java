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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class ha7 extends Drawable {
    public final /* synthetic */ byte a;
    public boolean b;
    public Object c;
    public Object d;
    public Object e;

    public ha7(byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.c = new Paint(1);
                Paint paint = new Paint(1);
                this.d = paint;
                this.e = new Matrix();
                paint.setStyle(Paint.Style.STROKE);
                paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(28.0f), new int[]{1308622847, 0, 452984831}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP));
                break;
        }
    }

    public final void b(int i, int i2) {
        ((Paint) this.c).setShader(new LinearGradient(0.0f, 0.0f, 0.0f, ul.M(28.0f), new int[]{i, i2}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
                d99 d99Var = (d99) this.d;
                d99 d99Var2 = (d99) this.c;
                Rect rect = ul.Q;
                rect.set(getBounds().centerX() - ul.M(12.0f), getBounds().centerY() - ul.M(12.0f), ul.M(12.0f) + getBounds().centerX(), ul.M(12.0f) + getBounds().centerY());
                if (((d99) this.e).w()) {
                    d99 d99Var3 = (d99) this.e;
                    boolean z = this.b;
                    if (d99Var3 != (z ? d99Var2 : d99Var)) {
                        if (z) {
                            d99Var = d99Var2;
                        }
                        this.e = d99Var;
                        d99Var.I(d99Var.e[0] - 1);
                    }
                }
                ((d99) this.e).setBounds(rect);
                ((d99) this.e).draw(canvas);
                break;
            default:
                Paint paint = (Paint) this.d;
                float M = ul.M(10.0f);
                RectF rectF = ul.P;
                rectF.set(getBounds());
                Matrix matrix = (Matrix) this.e;
                matrix.reset();
                matrix.postTranslate(rectF.left, rectF.top);
                canvas.drawRoundRect(rectF, M, M, (Paint) this.c);
                if (this.b) {
                    float M2 = ul.M(1.0f);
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
                return ul.M(24.0f);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 0:
                return ul.M(24.0f);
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
                ((d99) this.c).setAlpha(i);
                ((d99) this.d).setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                ((d99) this.c).setColorFilter(colorFilter);
                ((d99) this.d).setColorFilter(colorFilter);
                break;
        }
    }

    private final void a(int i) {
    }

    private final void c(ColorFilter colorFilter) {
    }
}
