// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class g52 extends View implements ypd {
    public final g4b a;
    public final Paint b;
    public float c;
    public a8b d;
    public final bqd e;

    public g52(Context context, bqd bqdVar) {
        super(context);
        g4b g4bVar = new g4b(new tz1((byte) 3), new tz1((byte) 4));
        g4bVar.c = 100.0f;
        this.a = g4bVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = bqdVar;
        paint.setColor(fqd.u0(fqd.xi, bqdVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(an.M(2.0f));
        paint.setStrokeCap(Paint.Cap.ROUND);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.c > 0.0f) {
            float height = getHeight();
            Paint paint = this.b;
            float strokeWidth = height - (paint.getStrokeWidth() / 2.0f);
            canvas.drawLine(0.0f, strokeWidth, getWidth() * this.c, strokeWidth, paint);
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a8b a8bVar = new a8b(this, this.a);
        b8b b8bVar = new b8b();
        b8bVar.b(400.0f);
        b8bVar.a(1.0f);
        a8bVar.m = b8bVar;
        this.d = a8bVar;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.d.d();
        this.d = null;
    }

    public void setLoadProgress(float f) {
        this.c = f;
        invalidate();
    }

    public void setLoadProgressAnimated(float f) {
        a8b a8bVar = this.d;
        if (a8bVar == null) {
            setLoadProgress(f);
            return;
        }
        a8bVar.m.i = f * 100.0f;
        a8bVar.h();
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.b.setColor(fqd.u0(fqd.xi, this.e));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
