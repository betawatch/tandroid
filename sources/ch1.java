// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ch1 extends Drawable {
    public final /* synthetic */ byte a;
    public float b;
    public final Drawable c;
    public final Object d;

    public ch1(Context context, int i) {
        this.a = (byte) 2;
        this.b = 0.75f;
        this.c = w50.e(context, R.drawable.filled_stream_crown);
        eod eodVar = new eod(String.valueOf(i), 8.0f, an.r1("fonts/num.otf"));
        this.d = eodVar;
        eodVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Drawable drawable = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                dh1 dh1Var = (dh1) obj;
                int i = dh1Var.e;
                Matrix matrix = dh1Var.i;
                dh1Var.f = getBounds().width();
                RectF rectF = an.P;
                rectF.set(getBounds());
                dh1Var.a(this.b, canvas, rectF, null);
                j0c j0cVar = (j0c) drawable;
                if (j0cVar != null) {
                    j0cVar.c = dh1Var.a;
                    int i2 = dh1Var.f;
                    float f = (((i << 1) + i2) * dh1Var.g) - i;
                    int i3 = (int) (i2 * 0.5f);
                    int width = getBounds().width();
                    float f2 = width / j0cVar.d;
                    float height = getBounds().height() / j0cVar.e;
                    float max = j0cVar.r ? Math.max(f2, height) : Math.min(f2, height);
                    matrix.reset();
                    matrix.setScale(1.0f / max, 0.0f, i / 2.0f, 0.0f);
                    matrix.setTranslate((f - j0cVar.getBounds().left) - (i / max), 0.0f);
                    dh1Var.b.setLocalMatrix(matrix);
                    int i4 = i3 / 2;
                    j0cVar.setBounds(getBounds().centerX() - i4, getBounds().centerY() - i4, getBounds().centerX() + i4, getBounds().centerY() + i4);
                    j0cVar.draw(canvas);
                }
                dh1Var.o.invalidate();
                break;
            case 1:
                float f3 = getBounds().left;
                float f4 = getBounds().top;
                float f5 = getBounds().right;
                float f6 = getBounds().bottom;
                float f7 = this.b;
                canvas.drawRoundRect(f3, f4, f5, f6, f7, f7, (Paint) obj);
                sx3.e(this.c, getBounds().exactCenterX(), getBounds().exactCenterY(), an.M(36.0f), an.M(36.0f), 17);
                drawable.draw(canvas);
                break;
            default:
                Rect bounds = getBounds();
                canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, e38.d4, 31);
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                ((eod) obj).c(bounds.centerX() - (((eod) obj).c / 2.0f), an.M(0.15f) + bounds.centerY(), drawable.getAlpha() / 255.0f, -1, canvas);
                canvas.restore();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        switch (this.a) {
            case 2:
                return this.c.getAlpha();
            default:
                return super.getAlpha();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        switch (this.a) {
            case 2:
                return (int) (this.c.getIntrinsicHeight() * this.b);
            default:
                return super.getIntrinsicHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        switch (this.a) {
            case 2:
                return (int) (this.c.getIntrinsicWidth() * this.b);
            default:
                return super.getIntrinsicWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.a) {
            case 0:
            case 1:
                return -3;
            default:
                return -2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        switch (this.a) {
            case 0:
                dh1 dh1Var = (dh1) this.d;
                dh1Var.a.setAlpha(i);
                dh1Var.c.setAlpha(i);
                break;
            case 1:
                break;
            default:
                this.c.setAlpha(i);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        switch (this.a) {
            case 0:
            case 1:
                break;
            default:
                this.c.setColorFilter(colorFilter);
                break;
        }
    }

    private final void a(int i) {
    }

    private final void b(ColorFilter colorFilter) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    public ch1(dh1 dh1Var, j0c j0cVar) {
        this.a = (byte) 0;
        this.d = dh1Var;
        this.c = j0cVar;
    }

    public ch1(Context context, float f) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.d = paint;
        this.c = context.getResources().getDrawable(R.drawable.msg_filled_menu_groups);
        paint.setColor(ord.q1(0.1552f, -16777216));
        this.b = f;
    }
}
