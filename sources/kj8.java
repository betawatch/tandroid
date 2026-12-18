// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class kj8 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = cm.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final pm i;

    public kj8(int i, int i2, int i3, long j2) {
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
        pm pmVar = new pm(cm.M(14.0f), null);
        this.i = pmVar;
        pmVar.j(j2, false);
    }

    public static kj8 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = j6c.l8;
            return new kj8(j6c.v0(null, iArr[i2], false), j6c.v0(null, iArr[i2], false), j6c.v0(null, iArr[i2], false));
        }
        vo7 vo7Var = ep7.s1(i).K3;
        return b(vo7Var != null ? vo7Var.d(i2) : null, false);
    }

    public static kj8 b(uo7 uo7Var, boolean z) {
        if (uo7Var == null) {
            return new kj8(0, 0, 0);
        }
        return new kj8(uo7Var.f(), (!z || uo7Var.o(j6c.I.o())) ? uo7Var.g() : uo7Var.f(), z ? uo7Var.f() : uo7Var.i());
    }

    public static kj8 c(int i, int i2) {
        vo7 vo7Var = ep7.s1(i).L3;
        return b(vo7Var == null ? null : vo7Var.d(i2), true);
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
            RectF rectF = cm.P;
            rectF.set(this.a - cm.M(3.66f), this.a - cm.M(3.66f), this.a + cm.M(3.66f), this.a + cm.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, cm.M(2.33f), cm.M(2.33f), this.f);
        }
        canvas.restore();
        pm pmVar = this.i;
        if (pmVar != null) {
            int M = cm.M(14.0f) / 2;
            pmVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            pmVar.draw(canvas);
        }
    }

    public final void e(View view) {
        pm pmVar = this.i;
        if (view != null) {
            if (pmVar != null) {
                pmVar.l(view);
            }
            view.addOnAttachStateChangeListener(new jd(this, (byte) 13));
        } else if (pmVar != null) {
            pmVar.b();
            pmVar.l(null);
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

    public kj8(int i, int i2, int i3) {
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
