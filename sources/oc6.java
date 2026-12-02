// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final class oc6 extends LinearLayout {
    public x4b a;
    final Path b;
    public final Paint c;
    public long d;
    public final lm e;
    public final /* synthetic */ rc6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc6(rc6 rc6Var, Context context) {
        super(context);
        this.f = rc6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new lm(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = gl.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, gl.M(13.0f), gl.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        rc6 rc6Var = this.f;
        tc6 tc6Var = rc6Var.f;
        if (tc6Var != null) {
            int b = dj5.b(tc6Var.a, tc6Var.b(), 3);
            tc6 tc6Var2 = rc6Var.f;
            int b2 = dj5.b(tc6Var2.a, tc6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            tc6 tc6Var3 = rc6Var.f;
            long j2 = tc6Var3.b;
            lm lmVar = this.e;
            if (j != j2) {
                lmVar.e(true, tc6Var3.a());
            }
            float e = lmVar.e(false, rc6Var.f.a());
            this.d = rc6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(or7.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        x4b x4bVar = this.a;
        if (x4bVar == null) {
            x4bVar = new x4b(1, or7.Y3);
            this.a = x4bVar;
        }
        x4bVar.f(0, 0, getWidth(), getHeight());
        x4b x4bVar2 = this.a;
        x4bVar2.h = 30.0f;
        x4bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
