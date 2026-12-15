// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class uc8 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = bm.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final om i;

    public uc8(int i, int i2, int i3, long j2) {
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.g = new Path();
        this.h = new Path();
        this.b = i3 != i;
        paint.setColor(i);
        paint2.setColor(i2);
        paint3.setColor(i3);
        d();
        om omVar = new om(bm.M(14.0f), null);
        this.i = omVar;
        omVar.j(j2, false);
    }

    public static uc8 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = gyb.l8;
            return new uc8(gyb.v0(null, iArr[i2], false), gyb.v0(null, iArr[i2], false), gyb.v0(null, iArr[i2], false));
        }
        ej7 ej7Var = oj7.s1(i).H3;
        return b(ej7Var != null ? ej7Var.d(i2) : null, false);
    }

    public static uc8 b(dj7 dj7Var, boolean z) {
        if (dj7Var == null) {
            return new uc8(0, 0, 0);
        }
        return new uc8(dj7Var.f(), (!z || dj7Var.o(gyb.I.o())) ? dj7Var.g() : dj7Var.f(), z ? dj7Var.f() : dj7Var.i());
    }

    public static uc8 c(int i, int i2) {
        ej7 ej7Var = oj7.s1(i).I3;
        return b(ej7Var == null ? null : ej7Var.d(i2), true);
    }

    public final void d() {
        this.h.rewind();
        Path path = this.h;
        float f = this.a;
        path.addCircle(f, f, f, Path.Direction.CW);
        this.g.rewind();
        this.g.moveTo(this.a * 2.0f, 0.0f);
        Path path2 = this.g;
        float f2 = this.a;
        path2.lineTo(f2 * 2.0f, f2 * 2.0f);
        this.g.lineTo(0.0f, this.a * 2.0f);
        this.g.close();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        canvas.save();
        canvas.translate(getBounds().centerX() - this.a, getBounds().centerY() - this.a);
        Paint paint = this.c;
        if (paint != null) {
            float f = this.a;
            canvas.drawCircle(f, f, f, paint);
        }
        canvas.clipPath(this.h);
        canvas.drawPaint(this.d);
        canvas.drawPath(this.g, this.e);
        if (this.b) {
            RectF rectF = bm.P;
            rectF.set(this.a - bm.M(3.66f), this.a - bm.M(3.66f), this.a + bm.M(3.66f), this.a + bm.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, bm.M(2.33f), bm.M(2.33f), this.f);
        }
        canvas.restore();
        om omVar = this.i;
        if (omVar != null) {
            int M = bm.M(14.0f) / 2;
            omVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            omVar.draw(canvas);
        }
    }

    public final void e(View view) {
        om omVar = this.i;
        if (view != null) {
            if (omVar != null) {
                omVar.l(view);
            }
            view.addOnAttachStateChangeListener(new id(this, (byte) 13));
        } else if (omVar != null) {
            omVar.b();
            omVar.l(null);
        }
    }

    public final void f(float f, int i) {
        if (this.c == null) {
            Paint paint = new Paint(1);
            this.c = paint;
            paint.setStyle(Paint.Style.STROKE);
        }
        this.c.setStrokeWidth(f);
        this.c.setColor(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) (this.a * 2.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (int) (this.a * 2.0f);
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

    public uc8(int i, int i2, int i3) {
        Paint paint = new Paint(1);
        this.d = paint;
        Paint paint2 = new Paint(1);
        this.e = paint2;
        Paint paint3 = new Paint(1);
        this.f = paint3;
        this.g = new Path();
        this.h = new Path();
        this.b = i3 != i;
        paint.setColor(i);
        paint2.setColor(i2);
        paint3.setColor(i3);
        this.i = null;
        d();
    }
}
