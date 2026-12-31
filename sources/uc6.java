// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class uc6 extends LinearLayout {
    public y2b a;
    final Path b;
    public final Paint c;
    public long d;
    public final un e;
    public final /* synthetic */ xc6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc6(xc6 xc6Var, Context context) {
        super(context);
        this.f = xc6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new un(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, pm.M(13.0f), pm.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        xc6 xc6Var = this.f;
        zc6 zc6Var = xc6Var.f;
        if (zc6Var != null) {
            int b = pj5.b(zc6Var.a, zc6Var.b(), 3);
            zc6 zc6Var2 = xc6Var.f;
            int b2 = pj5.b(zc6Var2.a, zc6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            zc6 zc6Var3 = xc6Var.f;
            long j2 = zc6Var3.b;
            un unVar = this.e;
            if (j != j2) {
                unVar.f(true, zc6Var3.a());
            }
            float f = unVar.f(false, xc6Var.f.a());
            this.d = xc6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(ws7.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        y2b y2bVar = this.a;
        if (y2bVar == null) {
            y2bVar = new y2b(1, ws7.Y3);
            this.a = y2bVar;
        }
        y2bVar.f(0, 0, getWidth(), getHeight());
        y2b y2bVar2 = this.a;
        y2bVar2.h = 30.0f;
        y2bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
