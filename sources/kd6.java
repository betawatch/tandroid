// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class kd6 extends LinearLayout {
    public q5b a;
    final Path b;
    public final Paint c;
    public long d;
    public final um e;
    public final /* synthetic */ nd6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kd6(nd6 nd6Var, Context context) {
        super(context);
        this.f = nd6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new um(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = pl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, pl.M(13.0f), pl.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        nd6 nd6Var = this.f;
        pd6 pd6Var = nd6Var.f;
        if (pd6Var != null) {
            int b = zj5.b(pd6Var.a, pd6Var.b(), 3);
            pd6 pd6Var2 = nd6Var.f;
            int b2 = zj5.b(pd6Var2.a, pd6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            pd6 pd6Var3 = nd6Var.f;
            long j2 = pd6Var3.b;
            um umVar = this.e;
            if (j != j2) {
                umVar.e(true, pd6Var3.a());
            }
            float e = umVar.e(false, nd6Var.f.a());
            this.d = nd6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(es7.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        q5b q5bVar = this.a;
        if (q5bVar == null) {
            q5bVar = new q5b(1, es7.Y3);
            this.a = q5bVar;
        }
        q5bVar.f(0, 0, getWidth(), getHeight());
        q5b q5bVar2 = this.a;
        q5bVar2.h = 30.0f;
        q5bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
