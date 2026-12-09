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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class pf1 extends Drawable {
    public final /* synthetic */ byte a;
    public float b;
    public final Drawable c;
    public final Object d;

    public pf1(Context context, int i) {
        this.a = (byte) 2;
        this.b = 0.75f;
        this.c = k10.e(context, R.drawable.filled_stream_crown);
        dtb dtbVar = new dtb(String.valueOf(i), 8.0f, bm.q1("fonts/num.otf"));
        this.d = dtbVar;
        dtbVar.a.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        byte b = this.a;
        Drawable drawable = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                qf1 qf1Var = (qf1) obj;
                int i = qf1Var.e;
                Matrix matrix = qf1Var.i;
                qf1Var.f = getBounds().width();
                RectF rectF = bm.P;
                rectF.set(getBounds());
                qf1Var.a(this.b, canvas, rectF, null);
                tob tobVar = (tob) drawable;
                if (tobVar != null) {
                    tobVar.c = qf1Var.a;
                    int i2 = qf1Var.f;
                    float f = (((i << 1) + i2) * qf1Var.g) - i;
                    int i3 = (int) (i2 * 0.5f);
                    int width = getBounds().width();
                    float f2 = width / tobVar.e;
                    float height = getBounds().height() / tobVar.f;
                    float max = tobVar.s ? Math.max(f2, height) : Math.min(f2, height);
                    matrix.reset();
                    matrix.setScale(1.0f / max, 0.0f, i / 2.0f, 0.0f);
                    matrix.setTranslate((f - tobVar.getBounds().left) - (i / max), 0.0f);
                    qf1Var.b.setLocalMatrix(matrix);
                    int i4 = i3 / 2;
                    tobVar.setBounds(getBounds().centerX() - i4, getBounds().centerY() - i4, getBounds().centerX() + i4, getBounds().centerY() + i4);
                    tobVar.draw(canvas);
                }
                qf1Var.o.invalidate();
                break;
            case 1:
                float f3 = getBounds().left;
                float f4 = getBounds().top;
                float f5 = getBounds().right;
                float f6 = getBounds().bottom;
                float f7 = this.b;
                canvas.drawRoundRect(f3, f4, f5, f6, f7, f7, (Paint) obj);
                mt3.e(this.c, getBounds().exactCenterX(), getBounds().exactCenterY(), bm.M(36.0f), bm.M(36.0f), 17);
                drawable.draw(canvas);
                break;
            default:
                Rect bounds = getBounds();
                canvas.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, dv7.d4, 31);
                drawable.setBounds(bounds);
                drawable.draw(canvas);
                ((dtb) obj).c(bounds.centerX() - (((dtb) obj).c / 2.0f), bm.M(0.15f) + bounds.centerY(), drawable.getAlpha() / 255.0f, -1, canvas);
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
                qf1 qf1Var = (qf1) this.d;
                qf1Var.a.setAlpha(i);
                qf1Var.c.setAlpha(i);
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

    public pf1(qf1 qf1Var, tob tobVar) {
        this.a = (byte) 0;
        this.d = qf1Var;
        this.c = tobVar;
    }

    public pf1(Context context, float f) {
        this.a = (byte) 1;
        Paint paint = new Paint(1);
        this.d = paint;
        this.c = context.getResources().getDrawable(R.drawable.msg_filled_menu_groups);
        paint.setColor(nwb.r1(0.1552f, -16777216));
        this.b = f;
    }
}
