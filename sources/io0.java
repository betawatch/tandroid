// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class io0 extends mrc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ raa e0;
    public final /* synthetic */ iwb f0;
    public final /* synthetic */ ip0 g0;
    public final /* synthetic */ lo0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public io0(lo0 lo0Var, Context context, raa raaVar, iwb iwbVar, ip0 ip0Var) {
        super(context, null);
        this.h0 = lo0Var;
        this.e0 = raaVar;
        this.f0 = iwbVar;
        this.g0 = ip0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = bm.R1();
    }

    @Override // mrc
    public final boolean c(MotionEvent motionEvent) {
        return this.h0.h1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        lo0 lo0Var = this.h0;
        io0 io0Var = lo0Var.h1;
        int w0 = nwb.w0(nwb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(w0);
        if (!this.b0) {
            if (this.d0 || lo0Var.j1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -bm.M(16.0f);
        ip0 ip0Var = this.g0;
        int M = bm.M(10.0f) + Math.max(i, ip0Var.j2 - (ip0Var.k1.getVisibility() == 0 ? bm.M(16.0f) + bm.m : 0));
        raa raaVar = this.e0;
        int max = Math.max(0, raaVar.k2 - (raaVar.d2.c == 1.0f ? bm.m : 0));
        float abs = Math.abs(M - max);
        if (io0Var.getCurrentPosition() == 0) {
            float positionAnimated = io0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - io0Var.getPositionAnimated()) * abs;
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

    @Override // mrc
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

    @Override // mrc
    public final void t() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override // mrc
    public final void v(boolean z) {
        lo0 lo0Var = this.h0;
        io0 io0Var = lo0Var.h1;
        float positionAnimated = io0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (lo0Var.d) {
                bm.w1(lo0Var.i1.b);
            }
        }
        io0Var.invalidate();
    }
}
