// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class m52 extends View implements w6c {
    public final n4b a;
    public final Paint b;
    public float c;
    public h8b d;
    public final z6c e;

    public m52(Context context, z6c z6cVar) {
        super(context);
        n4b n4bVar = new n4b(new zz1((byte) 3), new zz1((byte) 4));
        n4bVar.c = 100.0f;
        this.a = n4bVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = z6cVar;
        paint.setColor(d7c.u0(d7c.xi, z6cVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(cn.M(2.0f));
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
        h8b h8bVar = new h8b(this, this.a);
        i8b i8bVar = new i8b();
        i8bVar.b(400.0f);
        i8bVar.a(1.0f);
        h8bVar.m = i8bVar;
        this.d = h8bVar;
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
        h8b h8bVar = this.d;
        if (h8bVar == null) {
            setLoadProgress(f);
            return;
        }
        h8bVar.m.i = f * 100.0f;
        h8bVar.h();
    }

    @Override // w6c
    public final void updateColors() {
        try {
            this.b.setColor(d7c.u0(d7c.xi, this.e));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
