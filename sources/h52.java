// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class h52 extends View implements hrd {
    public final f5b a;
    public final Paint b;
    public float c;
    public z8b d;
    public final krd e;

    public h52(Context context, krd krdVar) {
        super(context);
        f5b f5bVar = new f5b(new uz1((byte) 3), new uz1((byte) 4));
        f5bVar.c = 100.0f;
        this.a = f5bVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = krdVar;
        paint.setColor(ord.u0(ord.xi, krdVar));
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
        z8b z8bVar = new z8b(this, this.a);
        a9b a9bVar = new a9b();
        a9bVar.b(400.0f);
        a9bVar.a(1.0f);
        z8bVar.m = a9bVar;
        this.d = z8bVar;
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
        z8b z8bVar = this.d;
        if (z8bVar == null) {
            setLoadProgress(f);
            return;
        }
        z8bVar.m.i = f * 100.0f;
        z8bVar.h();
    }

    @Override // hrd
    public final void updateColors() {
        try {
            this.b.setColor(ord.u0(ord.xi, this.e));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // hrd
    public final void addColorKeys(HashSet hashSet) {
    }
}
