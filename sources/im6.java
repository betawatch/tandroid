// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class im6 extends LinearLayout {
    public iib a;
    final Path b;
    public final Paint c;
    public long d;
    public final go e;
    public final /* synthetic */ lm6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public im6(lm6 lm6Var, Context context) {
        super(context);
        this.f = lm6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new go(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = an.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, an.M(13.0f), an.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        lm6 lm6Var = this.f;
        nm6 nm6Var = lm6Var.f;
        if (nm6Var != null) {
            int b = es5.b(nm6Var.a, nm6Var.b(), 3);
            nm6 nm6Var2 = lm6Var.f;
            int b2 = es5.b(nm6Var2.a, nm6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            nm6 nm6Var3 = lm6Var.f;
            long j2 = nm6Var3.b;
            go goVar = this.e;
            if (j != j2) {
                goVar.f(true, nm6Var3.a());
            }
            float f = goVar.f(false, lm6Var.f.a());
            this.d = lm6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(q28.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        iib iibVar = this.a;
        if (iibVar == null) {
            iibVar = new iib(1, q28.Y3);
            this.a = iibVar;
        }
        iibVar.f(0, 0, getWidth(), getHeight());
        iib iibVar2 = this.a;
        iibVar2.h = 30.0f;
        iibVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
