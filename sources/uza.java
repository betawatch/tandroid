// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class uza extends uq2 {
    public final o51 c;
    public final Paint d;
    private final Path e;
    public final long f;
    public float h;

    public uza(o51 o51Var, int i) {
        super(o51Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.e = path;
        this.f = System.currentTimeMillis();
        this.h = 1.0f;
        this.c = o51Var;
        ((Paint) this.b).setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(i);
        path.rewind();
        path.moveTo(-gl.O(2.91f), gl.O(1.08f));
        path.lineTo(0.0f, -gl.O(1.08f));
        path.lineTo(gl.O(2.91f), gl.O(1.08f));
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = (Paint) this.b;
        paint.setAlpha((int) (this.h * 255.0f));
        canvas.drawCircle(getBounds().centerX(), getBounds().centerY(), getBounds().width() / 2.0f, paint);
        float currentTimeMillis = ((System.currentTimeMillis() - this.f) % 400) / 400.0f;
        Paint paint2 = this.d;
        int alpha = paint2.getAlpha();
        paint2.setAlpha((int) (alpha * this.h));
        paint2.setStrokeWidth(gl.O(1.33f));
        canvas.save();
        nm9.m(pp1.e(1.166f, 2.0f, gl.O(2.16f) * 3.0f), 2.0f, getBounds().centerY(), getBounds().centerX(), canvas);
        int i = 0;
        while (i < 4) {
            float f = i == 0 ? 1.0f - currentTimeMillis : i == 3 ? currentTimeMillis : 1.0f;
            paint2.setAlpha((int) (f * 255.0f * this.h));
            canvas.save();
            float S1 = gl.S1(0.5f, 1.0f, f);
            canvas.scale(S1, S1);
            canvas.drawPath(this.e, paint2);
            canvas.restore();
            canvas.translate(0.0f, gl.O(3.3260002f) * f);
            i++;
        }
        canvas.restore();
        paint2.setAlpha(alpha);
        o51 o51Var = this.c;
        if (o51Var != null) {
            o51Var.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return gl.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return gl.M(18.0f);
    }

    @Override // uq2, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h = i / 255.0f;
    }
}
