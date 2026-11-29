// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class j68 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = hm.N(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final um i;

    public j68(int i, int i2, int i3, long j2) {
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
        um umVar = new um(hm.L(14.0f), null);
        this.i = umVar;
        umVar.j(j2, false);
    }

    public static j68 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = brb.r8;
            return new j68(brb.w0(null, iArr[i2], false), brb.w0(null, iArr[i2], false), brb.w0(null, iArr[i2], false));
        }
        pe7 pe7Var = ye7.t1(i).F3;
        return b(pe7Var != null ? pe7Var.d(i2) : null, false);
    }

    public static j68 b(oe7 oe7Var, boolean z) {
        if (oe7Var == null) {
            return new j68(0, 0, 0);
        }
        return new j68(oe7Var.f(), (!z || oe7Var.o(brb.I.o())) ? oe7Var.g() : oe7Var.f(), z ? oe7Var.f() : oe7Var.i());
    }

    public static j68 c(int i, int i2) {
        pe7 pe7Var = ye7.t1(i).G3;
        return b(pe7Var == null ? null : pe7Var.d(i2), true);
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
            RectF rectF = hm.P;
            rectF.set(this.a - hm.L(3.66f), this.a - hm.L(3.66f), this.a + hm.L(3.66f), this.a + hm.L(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, hm.L(2.33f), hm.L(2.33f), this.f);
        }
        canvas.restore();
        um umVar = this.i;
        if (umVar != null) {
            int L = hm.L(14.0f) / 2;
            umVar.setBounds(getBounds().centerX() - L, getBounds().centerY() - L, getBounds().centerX() + L, getBounds().centerY() + L);
            umVar.draw(canvas);
        }
    }

    public final void e(View view) {
        um umVar = this.i;
        if (view != null) {
            if (umVar != null) {
                umVar.l(view);
            }
            view.addOnAttachStateChangeListener(new xd(this, (byte) 12));
        } else if (umVar != null) {
            umVar.b();
            umVar.l(null);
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

    public j68(int i, int i2, int i3) {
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
