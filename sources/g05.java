// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class g05 extends Drawable {
    public final int a;
    public final RectF b;
    public final Path c;
    public final Paint d;
    public final zxa e;
    public boolean f;
    public sh4 g;
    public ik3 h;
    public boolean i;

    public g05(int i, int i2, boolean z) {
        this.b = new RectF();
        this.c = new Path();
        Paint paint = new Paint(1);
        this.d = paint;
        this.a = i;
        paint.setColor(i2);
        if (!z || Build.VERSION.SDK_INT < 29) {
            this.e = null;
        } else {
            this.e = new zxa(1, 25);
        }
    }

    public final void a() {
        boolean z = this.e != null && this.i && a3i.e(131072);
        if (this.f == z) {
            return;
        }
        this.f = z;
        if (z) {
            wg2 e = wg2.e();
            sh4 sh4Var = new sh4(this, (byte) 27);
            this.g = sh4Var;
            e.a(15, sh4Var);
        } else {
            wg2.e().h(this.g);
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.drawPath(this.c, this.d);
        zxa zxaVar = this.e;
        if (zxaVar != null) {
            if (this.f || !this.i) {
                canvas.save();
                canvas.clipPath(this.c);
                if (this.g == null) {
                    zxaVar.d();
                }
                zxaVar.a(canvas, this.a);
                canvas.restore();
                if (this.g == null) {
                    invalidateSelf();
                }
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        float min = Math.min(rect.width(), rect.height()) / 2.0f;
        RectF rectF = this.b;
        rectF.set(rect);
        this.c.rewind();
        this.c.addRoundRect(rectF, min, min, Path.Direction.CW);
        zxa zxaVar = this.e;
        if (zxaVar != null) {
            zxaVar.g(rectF);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.d.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.d.setColorFilter(colorFilter);
    }

    public g05(int i) {
        this(im2.p(i, 128), i, true);
    }
}
