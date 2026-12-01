// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.View;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class l88 extends Drawable {
    public static final /* synthetic */ int j = 0;
    public float a = gl.O(10.6665f);
    public final boolean b;
    public Paint c;
    public final Paint d;
    public final Paint e;
    public final Paint f;
    private final Path g;
    private final Path h;
    public final tl i;

    public l88(int i, int i2, int i3, long j2) {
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
        tl tlVar = new tl(gl.M(14.0f), null);
        this.i = tlVar;
        tlVar.j(j2, false);
    }

    public static l88 a(int i, int i2) {
        if (i2 < 7) {
            int[] iArr = etb.r8;
            return new l88(etb.w0(null, iArr[i2], false), etb.w0(null, iArr[i2], false), etb.w0(null, iArr[i2], false));
        }
        wf7 wf7Var = fg7.s1(i).F3;
        return b(wf7Var != null ? wf7Var.d(i2) : null, false);
    }

    public static l88 b(vf7 vf7Var, boolean z) {
        if (vf7Var == null) {
            return new l88(0, 0, 0);
        }
        return new l88(vf7Var.f(), (!z || vf7Var.o(etb.I.o())) ? vf7Var.g() : vf7Var.f(), z ? vf7Var.f() : vf7Var.i());
    }

    public static l88 c(int i, int i2) {
        wf7 wf7Var = fg7.s1(i).G3;
        return b(wf7Var == null ? null : wf7Var.d(i2), true);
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
            RectF rectF = gl.P;
            rectF.set(this.a - gl.M(3.66f), this.a - gl.M(3.66f), this.a + gl.M(3.66f), this.a + gl.M(3.66f));
            float f2 = this.a;
            canvas.rotate(45.0f, f2, f2);
            canvas.drawRoundRect(rectF, gl.M(2.33f), gl.M(2.33f), this.f);
        }
        canvas.restore();
        tl tlVar = this.i;
        if (tlVar != null) {
            int M = gl.M(14.0f) / 2;
            tlVar.setBounds(getBounds().centerX() - M, getBounds().centerY() - M, getBounds().centerX() + M, getBounds().centerY() + M);
            tlVar.draw(canvas);
        }
    }

    public final void e(View view) {
        tl tlVar = this.i;
        if (view != null) {
            if (tlVar != null) {
                tlVar.l(view);
            }
            view.addOnAttachStateChangeListener(new wc(this, (byte) 13));
        } else if (tlVar != null) {
            tlVar.b();
            tlVar.l(null);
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

    public l88(int i, int i2, int i3) {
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
