// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class so0 extends urf {
    private final Path c0;
    public final Paint d0;
    public boolean e0;
    public boolean f0;
    public final boolean g0;
    public final /* synthetic */ q6a h0;
    public final /* synthetic */ wue i0;
    public final /* synthetic */ rp0 j0;
    public final /* synthetic */ uo0 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public so0(uo0 uo0Var, Context context, q6a q6aVar, wue wueVar, rp0 rp0Var) {
        super(context, null);
        this.k0 = uo0Var;
        this.h0 = q6aVar;
        this.i0 = wueVar;
        this.j0 = rp0Var;
        this.c0 = new Path();
        this.d0 = new Paint(1);
        this.g0 = pm.S1();
    }

    @Override // urf
    public final boolean c(MotionEvent motionEvent) {
        return this.k0.k1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        uo0 uo0Var = this.k0;
        so0 so0Var = uo0Var.k1;
        int u0 = ave.u0(ave.b5, this.i0);
        Paint paint = this.d0;
        paint.setColor(u0);
        if (!this.e0) {
            if (this.g0 || uo0Var.m1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -pm.M(16.0f);
        rp0 rp0Var = this.j0;
        int M = pm.M(10.0f) + Math.max(i, rp0Var.m2 - (rp0Var.n1.getVisibility() == 0 ? pm.M(16.0f) + pm.m : 0));
        q6a q6aVar = this.h0;
        int max = Math.max(0, q6aVar.n2 - (q6aVar.g2.c == 1.0f ? pm.m : 0));
        float abs = Math.abs(M - max);
        if (so0Var.getCurrentPosition() == 0) {
            float positionAnimated = so0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - so0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = pm.M(14.0f);
        RectF rectF = pm.P;
        rectF.set(0.0f, i2, getWidth(), pm.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.c0.rewind();
        this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.c0);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // urf
    public final float getAvailableTranslationX() {
        return (this.g0 || this.k0.m1) ? getMeasuredWidth() : super.getAvailableTranslationX();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.f0;
        boolean z3 = this.k0.d;
        if (z2 != z3) {
            this.f0 = z3;
            if (z3) {
                this.h0.a1(true);
            }
        }
    }

    @Override // urf
    public final void s() {
        this.e0 = false;
        this.k0.k1.invalidate();
    }

    @Override // urf
    public final void u(boolean z) {
        uo0 uo0Var = this.k0;
        so0 so0Var = uo0Var.k1;
        float positionAnimated = so0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.e0 = false;
        } else if (!this.e0) {
            this.e0 = true;
            if (uo0Var.d) {
                pm.x1(uo0Var.l1.b);
            }
        }
        so0Var.invalidate();
    }
}
