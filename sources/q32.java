// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import java.util.HashSet;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class q32 extends View implements xxb {
    public final tva a;
    public final Paint b;
    public float c;
    public nza d;
    public final ayb e;

    public q32(Context context, ayb aybVar) {
        super(context);
        tva tvaVar = new tva(new p32((byte) 0), new p32((byte) 1));
        tvaVar.c = 100.0f;
        this.a = tvaVar;
        Paint paint = new Paint(1);
        this.b = paint;
        this.e = aybVar;
        paint.setColor(eyb.u0(eyb.xi, aybVar));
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
        nza nzaVar = new nza(this, this.a);
        oza ozaVar = new oza();
        ozaVar.b(400.0f);
        ozaVar.a(1.0f);
        nzaVar.m = ozaVar;
        this.d = nzaVar;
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
        nza nzaVar = this.d;
        if (nzaVar == null) {
            setLoadProgress(f);
            return;
        }
        nzaVar.m.i = f * 100.0f;
        nzaVar.h();
    }

    @Override // xxb
    public final void updateColors() {
        try {
            this.b.setColor(eyb.u0(eyb.xi, this.e));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}
