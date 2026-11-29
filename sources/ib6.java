// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class ib6 extends LinearLayout {
    public s2b a;
    final Path b;
    public final Paint c;
    public long d;
    public final mn e;
    public final /* synthetic */ lb6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib6(lb6 lb6Var, Context context) {
        super(context);
        this.f = lb6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new mn(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = hm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, hm.L(13.0f), hm.L(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        lb6 lb6Var = this.f;
        nb6 nb6Var = lb6Var.f;
        if (nb6Var != null) {
            int b = xh5.b(nb6Var.a, nb6Var.b(), 3);
            nb6 nb6Var2 = lb6Var.f;
            int b2 = xh5.b(nb6Var2.a, nb6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            nb6 nb6Var3 = lb6Var.f;
            long j2 = nb6Var3.b;
            mn mnVar = this.e;
            if (j != j2) {
                mnVar.e(true, nb6Var3.a());
            }
            float e = mnVar.e(false, lb6Var.f.a());
            this.d = lb6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(op7.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        s2b s2bVar = this.a;
        if (s2bVar == null) {
            s2bVar = new s2b(1, op7.Y3);
            this.a = s2bVar;
        }
        s2bVar.f(0, 0, getWidth(), getHeight());
        s2b s2bVar2 = this.a;
        s2bVar2.h = 30.0f;
        s2bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
