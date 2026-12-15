// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class jo0 extends dtc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ rba e0;
    public final /* synthetic */ yxb f0;
    public final /* synthetic */ jp0 g0;
    public final /* synthetic */ mo0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jo0(mo0 mo0Var, Context context, rba rbaVar, yxb yxbVar, jp0 jp0Var) {
        super(context, null);
        this.h0 = mo0Var;
        this.e0 = rbaVar;
        this.f0 = yxbVar;
        this.g0 = jp0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = bm.R1();
    }

    @Override // dtc
    public final boolean d(MotionEvent motionEvent) {
        return this.h0.h1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        mo0 mo0Var = this.h0;
        jo0 jo0Var = mo0Var.h1;
        int u0 = cyb.u0(cyb.b5, this.f0);
        Paint paint = this.a0;
        paint.setColor(u0);
        if (!this.b0) {
            if (this.d0 || mo0Var.j1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -bm.M(16.0f);
        jp0 jp0Var = this.g0;
        int M = bm.M(10.0f) + Math.max(i, jp0Var.j2 - (jp0Var.k1.getVisibility() == 0 ? bm.M(16.0f) + bm.m : 0));
        rba rbaVar = this.e0;
        int max = Math.max(0, rbaVar.k2 - (rbaVar.d2.c == 1.0f ? bm.m : 0));
        float abs = Math.abs(M - max);
        if (jo0Var.getCurrentPosition() == 0) {
            float positionAnimated = jo0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - jo0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = bm.M(14.0f);
        RectF rectF = bm.P;
        rectF.set(0.0f, i2, getWidth(), bm.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.W.rewind();
        this.W.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.W);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // dtc
    public final float getAvailableTranslationX() {
        return (this.d0 || this.h0.j1) ? getMeasuredWidth() : super.getAvailableTranslationX();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.c0;
        boolean z3 = this.h0.d;
        if (z2 != z3) {
            this.c0 = z3;
            if (z3) {
                this.e0.Z0(true);
            }
        }
    }

    @Override // dtc
    public final void t() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override // dtc
    public final void w(boolean z) {
        mo0 mo0Var = this.h0;
        jo0 jo0Var = mo0Var.h1;
        float positionAnimated = jo0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (mo0Var.d) {
                bm.w1(mo0Var.i1.b);
            }
        }
        jo0Var.invalidate();
    }
}
