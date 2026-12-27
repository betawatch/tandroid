// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class gc8 implements vk9 {
    public to0 a;
    private final Path b = new Path();
    public final /* synthetic */ to0 c;
    public final /* synthetic */ Paint d;
    public final /* synthetic */ sc8 e;

    public gc8(sc8 sc8Var, to0 to0Var, Paint paint) {
        this.e = sc8Var;
        this.c = to0Var;
        this.d = paint;
    }

    @Override // vk9
    public final boolean E0() {
        return true;
    }

    @Override // vk9
    public final boolean S() {
        return false;
    }

    @Override // vk9
    public final void o(View view, kl9 kl9Var, boolean z, boolean z2) {
        sc8 sc8Var = this.e;
        ik9 ik9Var = sc8Var.G1;
        if (ik9Var == null) {
            return;
        }
        ik9Var.s(kl9Var, true);
        sc8Var.I0(false);
    }

    @Override // vk9
    public final void r0(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        po0 po0Var;
        to0 to0Var = this.c;
        Paint paint2 = this.d;
        sc8 sc8Var = this.e;
        if (!z && (po0Var = sc8Var.K1) != null && po0Var.c()) {
            if (z) {
                to0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            to0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            to0 to0Var2 = this.a;
            if (to0Var2 == null) {
                to0Var2 = new to0(sc8Var.K1, sc8Var.F1.getReactionsWindow().c, 0, false);
                this.a = to0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            to0Var2.e(f4, f5, sc8Var.getMeasuredWidth() + f4, sc8Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            to0Var.e(f6, f7, sc8Var.getMeasuredWidth() + f6, sc8Var.getMeasuredHeight() + f7);
            paint = to0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override // vk9
    public final boolean v() {
        return true;
    }

    @Override // vk9
    public final void w0() {
    }
}
