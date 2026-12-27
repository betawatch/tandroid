// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ba extends Drawable {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;

    public ba(byte b) {
        this.a = b;
        switch (b) {
            case 3:
                break;
            default:
                this.b = e38.d4;
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            case 2:
                uo8 uo8Var = (uo8) this.c;
                Drawable drawable = ord.L4;
                Rect bounds = getBounds();
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > 0 && !bounds.isEmpty()) {
                    float f = intrinsicWidth;
                    float min = Math.min(1.0f, ((bounds.width() * 0.4f) * uo8Var.e0) / f) / uo8Var.e0;
                    int i = intrinsicWidth / 2;
                    int centerX = bounds.centerX() - i;
                    int centerY = bounds.centerY() - i;
                    drawable.setBounds(centerX, centerY, centerX + intrinsicWidth, intrinsicWidth + centerY);
                    drawable.setAlpha(this.b);
                    canvas.save();
                    float f2 = f / 2.0f;
                    canvas.scale(min, min, centerX + f2, centerY + f2);
                    drawable.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), Math.min(getBounds().width(), getBounds().height()) / 2.0f, (Paint) this.c);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            default:
                return super.getAlpha();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        switch (this.a) {
            case 0:
                return (ColorFilter) this.c;
            default:
                return super.getColorFilter();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 3:
                return this.b;
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 3:
                return this.b;
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
                return -1;
            case 1:
            case 2:
                return -3;
            default:
                return -2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                this.b = i;
                break;
            case 1:
                if (this.b != i) {
                    this.b = i;
                    ((c00) this.c).run();
                    break;
                }
                break;
            case 2:
                this.b = i;
                break;
            default:
                ((Paint) this.c).setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
                this.c = colorFilter;
                break;
        }
    }

    public ba(uo8 uo8Var) {
        this.a = (byte) 2;
        this.c = uo8Var;
        this.b = e38.d4;
    }

    public ba(c00 c00Var) {
        this.a = (byte) 1;
        this.b = e38.d4;
        this.c = c00Var;
    }

    private final void a(Canvas canvas) {
    }

    private final void b(Canvas canvas) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }

    private final void e(ColorFilter colorFilter) {
    }
}
