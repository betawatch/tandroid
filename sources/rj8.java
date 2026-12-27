// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rj8 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = an.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final nn i;

    public rj8(int i, int i2, int i3, long j2) {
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
        nn nnVar = new nn(an.M(14.0f), null);
        this.i = nnVar;
        nnVar.j(j2, false);
    }

    public static rj8 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = fqd.l8;
            return new rj8(fqd.v0(null, iArr[i2], false), fqd.v0(null, iArr[i2], false), fqd.v0(null, iArr[i2], false));
        }
        np7 np7Var = wp7.w1(i).K3;
        return b(np7Var != null ? np7Var.d(i2) : null, false);
    }

    public static rj8 b(mp7 mp7Var, boolean z) {
        if (mp7Var == null) {
            return new rj8(0, 0, 0);
        }
        return new rj8(mp7Var.f(), (!z || mp7Var.o(fqd.I.o())) ? mp7Var.g() : mp7Var.f(), z ? mp7Var.f() : mp7Var.i());
    }

    public static rj8 c(int i, int i2) {
        np7 np7Var = wp7.w1(i).L3;
        return b(np7Var == null ? null : np7Var.d(i2), true);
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
            RectF rectF = an.P;
            rectF.set(this.a - an.M(3.66f), this.a - an.M(3.66f), this.a + an.M(3.66f), this.a + an.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, an.M(2.33f), an.M(2.33f), this.f);
        }
        canvas.restore();
        nn nnVar = this.i;
        if (nnVar != null) {
            int M = an.M(14.0f) / 2;
            nnVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            nnVar.draw(canvas);
        }
    }

    public final void e(View view) {
        nn nnVar = this.i;
        if (view != null) {
            if (nnVar != null) {
                nnVar.l(view);
            }
            view.addOnAttachStateChangeListener(new ke(this, (byte) 13));
        } else if (nnVar != null) {
            nnVar.b();
            nnVar.l(null);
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

    public rj8(int i, int i2, int i3) {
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
