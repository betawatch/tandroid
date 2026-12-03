// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class a98 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = ol.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final bm i;

    public a98(int i, int i2, int i3, long j2) {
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
        bm bmVar = new bm(ol.M(14.0f), null);
        this.i = bmVar;
        bmVar.j(j2, false);
    }

    public static a98 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = wtb.r8;
            return new a98(wtb.w0(null, iArr[i2], false), wtb.w0(null, iArr[i2], false), wtb.w0(null, iArr[i2], false));
        }
        pg7 pg7Var = yg7.s1(i).F3;
        return b(pg7Var != null ? pg7Var.d(i2) : null, false);
    }

    public static a98 b(og7 og7Var, boolean z) {
        if (og7Var == null) {
            return new a98(0, 0, 0);
        }
        return new a98(og7Var.f(), (!z || og7Var.o(wtb.I.o())) ? og7Var.g() : og7Var.f(), z ? og7Var.f() : og7Var.i());
    }

    public static a98 c(int i, int i2) {
        pg7 pg7Var = yg7.s1(i).G3;
        return b(pg7Var == null ? null : pg7Var.d(i2), true);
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
            RectF rectF = ol.P;
            rectF.set(this.a - ol.M(3.66f), this.a - ol.M(3.66f), this.a + ol.M(3.66f), this.a + ol.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, ol.M(2.33f), ol.M(2.33f), this.f);
        }
        canvas.restore();
        bm bmVar = this.i;
        if (bmVar != null) {
            int M = ol.M(14.0f) / 2;
            bmVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            bmVar.draw(canvas);
        }
    }

    public final void e(View view) {
        bm bmVar = this.i;
        if (view != null) {
            if (bmVar != null) {
                bmVar.l(view);
            }
            view.addOnAttachStateChangeListener(new ed(this, (byte) 13));
        } else if (bmVar != null) {
            bmVar.b();
            bmVar.l(null);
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

    public a98(int i, int i2, int i3) {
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
