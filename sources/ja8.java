// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ja8 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = pl.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final cm i;

    public ja8(int i, int i2, int i3, long j2) {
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
        cm cmVar = new cm(pl.M(14.0f), null);
        this.i = cmVar;
        cmVar.j(j2, false);
    }

    public static ja8 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = lvb.r8;
            return new ja8(lvb.w0(null, iArr[i2], false), lvb.w0(null, iArr[i2], false), lvb.w0(null, iArr[i2], false));
        }
        bh7 bh7Var = kh7.s1(i).H3;
        return b(bh7Var != null ? bh7Var.d(i2) : null, false);
    }

    public static ja8 b(ah7 ah7Var, boolean z) {
        if (ah7Var == null) {
            return new ja8(0, 0, 0);
        }
        return new ja8(ah7Var.f(), (!z || ah7Var.o(lvb.I.o())) ? ah7Var.g() : ah7Var.f(), z ? ah7Var.f() : ah7Var.i());
    }

    public static ja8 c(int i, int i2) {
        bh7 bh7Var = kh7.s1(i).I3;
        return b(bh7Var == null ? null : bh7Var.d(i2), true);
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
            RectF rectF = pl.P;
            rectF.set(this.a - pl.M(3.66f), this.a - pl.M(3.66f), this.a + pl.M(3.66f), this.a + pl.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, pl.M(2.33f), pl.M(2.33f), this.f);
        }
        canvas.restore();
        cm cmVar = this.i;
        if (cmVar != null) {
            int M = pl.M(14.0f) / 2;
            cmVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            cmVar.draw(canvas);
        }
    }

    public final void e(View view) {
        cm cmVar = this.i;
        if (view != null) {
            if (cmVar != null) {
                cmVar.l(view);
            }
            view.addOnAttachStateChangeListener(new fd(this, (byte) 13));
        } else if (cmVar != null) {
            cmVar.b();
            cmVar.l(null);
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

    public ja8(int i, int i2, int i3) {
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
