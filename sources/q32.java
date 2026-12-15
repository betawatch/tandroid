// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class q32 extends View implements vxb {
    public final sva a;
    public final Paint b;
    public float c;
    public mza d;
    public final yxb e;

    public q32(Context context, yxb yxbVar) {
        super(context);
        sva svaVar = new sva(new p32((byte) 0), new p32((byte) 1));
        svaVar.c = 100.0f;
        this.a = svaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = yxbVar;
        paint.setColor(cyb.u0(cyb.xi, yxbVar));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(bm.M(2.0f));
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
        mza mzaVar = new mza(this, this.a);
        nza nzaVar = new nza();
        nzaVar.b(400.0f);
        nzaVar.a(1.0f);
        mzaVar.m = nzaVar;
        this.d = mzaVar;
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
        mza mzaVar = this.d;
        if (mzaVar == null) {
            setLoadProgress(f);
            return;
        }
        mzaVar.m.i = f * 100.0f;
        mzaVar.h();
    }

    @Override // vxb
    public final void updateColors() {
        try {
            this.b.setColor(cyb.u0(cyb.xi, this.e));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
