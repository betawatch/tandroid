// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class o18 implements p99 {
    public um0 a;
    private final Path b = new Path();
    public final /* synthetic */ um0 c;
    public final /* synthetic */ Paint d;
    public final /* synthetic */ b28 e;

    public o18(b28 b28Var, um0 um0Var, Paint paint) {
        this.e = b28Var;
        this.c = um0Var;
        this.d = paint;
    }

    @Override // p99
    public final void k(View view, ea9 ea9Var, boolean z, boolean z2) {
        b28 b28Var = this.e;
        b99 b99Var = b28Var.U1;
        if (b99Var == null) {
            return;
        }
        b99Var.s(ea9Var, true);
        b28Var.P0(false);
    }

    @Override // p99
    public final boolean l() {
        return true;
    }

    @Override // p99
    public final boolean m() {
        return false;
    }

    @Override // p99
    public final void p(Canvas canvas, RectF rectF, float f, float f2, float f3, int i, boolean z) {
        Paint paint;
        qm0 qm0Var;
        um0 um0Var = this.c;
        Paint paint2 = this.d;
        b28 b28Var = this.e;
        if (!z && (qm0Var = b28Var.Y1) != null && qm0Var.c()) {
            if (z) {
                um0Var = this.a;
            }
            this.b.rewind();
            this.b.addRoundRect(rectF, f, f, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.b);
            um0Var.b(canvas, true);
            paint2.setAlpha((int) (i * 0.4f));
            canvas.drawPaint(paint2);
            canvas.restore();
            return;
        }
        if (z) {
            um0 um0Var2 = this.a;
            if (um0Var2 == null) {
                um0Var2 = new um0(b28Var.Y1, b28Var.T1.getReactionsWindow().c, 0, false);
                this.a = um0Var2;
            }
            float f4 = -f2;
            float f5 = -f3;
            um0Var2.e(f4, f5, b28Var.getMeasuredWidth() + f4, b28Var.getMeasuredHeight() + f5);
            paint = this.a.h;
        } else {
            float f6 = -f2;
            float f7 = -f3;
            um0Var.e(f6, f7, b28Var.getMeasuredWidth() + f6, b28Var.getMeasuredHeight() + f7);
            paint = um0Var.h;
        }
        paint.setAlpha(i);
        paint2.setAlpha((int) (i * 0.4f));
        canvas.drawRoundRect(rectF, f, f, paint);
        canvas.drawRoundRect(rectF, f, f, paint2);
    }

    @Override // p99
    public final boolean u() {
        return true;
    }

    @Override // p99
    public final void r() {
    }
}
