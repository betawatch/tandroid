// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class il6 extends LinearLayout {
    public qhb a;
    final Path b;
    public final Paint c;
    public long d;
    public final hn e;
    public final /* synthetic */ ll6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public il6(ll6 ll6Var, Context context) {
        super(context);
        this.f = ll6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new hn(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, cm.M(13.0f), cm.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        ll6 ll6Var = this.f;
        nl6 nl6Var = ll6Var.f;
        if (nl6Var != null) {
            int b = ir5.b(nl6Var.a, nl6Var.b(), 3);
            nl6 nl6Var2 = ll6Var.f;
            int b2 = ir5.b(nl6Var2.a, nl6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            nl6 nl6Var3 = ll6Var.f;
            long j2 = nl6Var3.b;
            hn hnVar = this.e;
            if (j != j2) {
                hnVar.e(true, nl6Var3.a());
            }
            float e = hnVar.e(false, ll6Var.f.a());
            this.d = ll6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(v18.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * e, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        qhb qhbVar = this.a;
        if (qhbVar == null) {
            qhbVar = new qhb(1, v18.Y3);
            this.a = qhbVar;
        }
        qhbVar.f(0, 0, getWidth(), getHeight());
        qhb qhbVar2 = this.a;
        qhbVar2.h = 30.0f;
        qhbVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
