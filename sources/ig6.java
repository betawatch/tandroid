// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class ig6 extends LinearLayout {
    public w9b a;
    final Path b;
    public final Paint c;
    public long d;
    public final sn e;
    public final /* synthetic */ lg6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ig6(lg6 lg6Var, Context context) {
        super(context);
        this.f = lg6Var;
        this.b = new Path();
        this.c = new Paint(1);
        this.d = 0L;
        this.e = new sn(this, 0L, 1000L, new LinearInterpolator());
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        this.b.rewind();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, getWidth(), getHeight());
        this.b.addRoundRect(rectF, nm.M(13.0f), nm.M(13.0f), Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.b);
        lg6 lg6Var = this.f;
        ng6 ng6Var = lg6Var.f;
        if (ng6Var != null) {
            int b = tm5.b(ng6Var.a, ng6Var.b(), 3);
            ng6 ng6Var2 = lg6Var.f;
            int b2 = tm5.b(ng6Var2.a, ng6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            ng6 ng6Var3 = lg6Var.f;
            long j2 = ng6Var3.b;
            sn snVar = this.e;
            if (j != j2) {
                snVar.f(true, ng6Var3.a());
            }
            float f = snVar.f(false, lg6Var.f.a());
            this.d = lg6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(ex7.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        w9b w9bVar = this.a;
        if (w9bVar == null) {
            w9bVar = new w9b(1, ex7.Y3);
            this.a = w9bVar;
        }
        w9bVar.f(0, 0, getWidth(), getHeight());
        w9b w9bVar2 = this.a;
        w9bVar2.h = 30.0f;
        w9bVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
