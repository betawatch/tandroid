// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.animation.LinearInterpolator;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class sa6 extends LinearLayout {
    public zxa a;
    final Path b;
    public final Paint c;
    public long d;
    public final un e;
    public final /* synthetic */ va6 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sa6(va6 va6Var, Context context) {
        super(context);
        this.f = va6Var;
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
        va6 va6Var = this.f;
        xa6 xa6Var = va6Var.f;
        if (xa6Var != null) {
            int b = czh.b(xa6Var.a, xa6Var.b(), 3);
            xa6 xa6Var2 = va6Var.f;
            int b2 = czh.b(xa6Var2.a, xa6Var2.b(), 5);
            canvas.drawColor(b);
            long j = this.d;
            xa6 xa6Var3 = va6Var.f;
            long j2 = xa6Var3.b;
            un unVar = this.e;
            if (j != j2) {
                unVar.f(true, xa6Var3.a());
            }
            float f = unVar.f(false, va6Var.f.a());
            this.d = va6Var.f.b;
            Paint paint = this.c;
            paint.setColor(b2);
            paint.setAlpha(jq7.K1);
            canvas2 = canvas;
            canvas2.drawRect(getWidth() * f, 0.0f, getWidth(), getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        zxa zxaVar = this.a;
        if (zxaVar == null) {
            zxaVar = new zxa(1, jq7.Y3);
            this.a = zxaVar;
        }
        zxaVar.f(0, 0, getWidth(), getHeight());
        zxa zxaVar2 = this.a;
        zxaVar2.h = 30.0f;
        zxaVar2.d();
        this.a.b(canvas2, -1, 0.85f);
        invalidate();
        canvas2.restore();
        super.dispatchDraw(canvas2);
    }
}
