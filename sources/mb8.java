// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class mb8 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = am.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final nm i;

    public mb8(int i, int i2, int i3, long j2) {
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
        nm nmVar = new nm(am.M(14.0f), null);
        this.i = nmVar;
        nmVar.j(j2, false);
    }

    public static mb8 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = jwb.r8;
            return new mb8(jwb.x0(null, iArr[i2], false), jwb.x0(null, iArr[i2], false), jwb.x0(null, iArr[i2], false));
        }
        bi7 bi7Var = li7.s1(i).H3;
        return b(bi7Var != null ? bi7Var.d(i2) : null, false);
    }

    public static mb8 b(ai7 ai7Var, boolean z) {
        if (ai7Var == null) {
            return new mb8(0, 0, 0);
        }
        return new mb8(ai7Var.f(), (!z || ai7Var.o(jwb.I.o())) ? ai7Var.g() : ai7Var.f(), z ? ai7Var.f() : ai7Var.i());
    }

    public static mb8 c(int i, int i2) {
        bi7 bi7Var = li7.s1(i).I3;
        return b(bi7Var == null ? null : bi7Var.d(i2), true);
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
            RectF rectF = am.P;
            rectF.set(this.a - am.M(3.66f), this.a - am.M(3.66f), this.a + am.M(3.66f), this.a + am.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, am.M(2.33f), am.M(2.33f), this.f);
        }
        canvas.restore();
        nm nmVar = this.i;
        if (nmVar != null) {
            int M = am.M(14.0f) / 2;
            nmVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            nmVar.draw(canvas);
        }
    }

    public final void e(View view) {
        nm nmVar = this.i;
        if (view != null) {
            if (nmVar != null) {
                nmVar.l(view);
            }
            view.addOnAttachStateChangeListener(new hd(this, (byte) 13));
        } else if (nmVar != null) {
            nmVar.b();
            nmVar.l(null);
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

    public mb8(int i, int i2, int i3) {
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
