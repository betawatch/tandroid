// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class jeb extends ku2 {
    public final f81 c;
    public final Paint d;
    private final Path e;
    public final long f;
    public float h;

    public jeb(f81 f81Var, int i) {
        super(f81Var);
        Paint paint = new Paint(1);
        this.d = paint;
        Path path = new Path();
        this.e = path;
        this.f = System.currentTimeMillis();
        this.h = 1.0f;
        this.c = f81Var;
        ((Paint) this.b).setColor(-1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(i);
        path.rewind();
        path.moveTo(-cn.O(2.91f), cn.O(1.08f));
        path.lineTo(0.0f, -cn.O(1.08f));
        path.lineTo(cn.O(2.91f), cn.O(1.08f));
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
        paint2.setStrokeWidth(cn.O(1.33f));
        canvas.save();
        dg9.n(ds1.e(1.166f, 2.0f, cn.O(2.16f) * 3.0f), 2.0f, getBounds().centerY(), getBounds().centerX(), canvas);
        int i = 0;
        while (i < 4) {
            float f = i == 0 ? 1.0f - currentTimeMillis : i == 3 ? currentTimeMillis : 1.0f;
            paint2.setAlpha((int) (f * 255.0f * this.h));
            canvas.save();
            float V1 = cn.V1(0.5f, 1.0f, f);
            canvas.scale(V1, V1);
            canvas.drawPath(this.e, paint2);
            canvas.restore();
            canvas.translate(0.0f, cn.O(3.3260002f) * f);
            i++;
        }
        canvas.restore();
        paint2.setAlpha(alpha);
        f81 f81Var = this.c;
        if (f81Var != null) {
            f81Var.invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return cn.M(18.0f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return cn.M(18.0f);
    }

    @Override // ku2, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.h = i / 255.0f;
    }
}
