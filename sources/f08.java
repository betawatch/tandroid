// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class f08 implements n59 {
    public on0 a;
    private final Path b = new Path();
    public final /* synthetic */ on0 c;
    public final /* synthetic */ Paint d;
    public final /* synthetic */ q08 e;

    public f08(q08 q08Var, on0 on0Var, Paint paint) {
        this.e = q08Var;
        this.c = on0Var;
        this.d = paint;
    }

    @Override // n59
    public final void R(View view, a69 a69Var, boolean z, boolean z2) {
        q08 q08Var = this.e;
        a59 a59Var = q08Var.G1;
        if (a59Var == null) {
            return;
        }
        a59Var.s(a69Var, true);
        q08Var.I0(false);
    }

    @Override // n59
    public final boolean a0() {
        return true;
    }

    @Override // n59
    public final boolean b0() {
        return false;
    }

    @Override // n59
    public final boolean e1() {
        return true;
    }

    @Override // n59
    public final void z0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        kn0 kn0Var;
        on0 on0Var = this.c;
        Paint paint2 = this.d;
        q08 q08Var = this.e;
        if (!z && (kn0Var = q08Var.K1) != null && kn0Var.c()) {
            if (z) {
                on0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            on0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            on0 on0Var2 = this.a;
            if (on0Var2 == null) {
                on0Var2 = new on0(q08Var.K1, q08Var.F1.getReactionsWindow().c, 0, false);
                this.a = on0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            on0Var2.e(f4, f5, q08Var.getMeasuredWidth() + f4, q08Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            on0Var.e(f6, f7, q08Var.getMeasuredWidth() + f6, q08Var.getMeasuredHeight() + f7);
            paint = on0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override // n59
    public final void D0() {
    }
}
