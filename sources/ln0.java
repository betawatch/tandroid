// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class ln0 extends boc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ p7a e0;
    public final /* synthetic */ atb f0;
    public final /* synthetic */ lo0 g0;
    public final /* synthetic */ on0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln0(on0 on0Var, Context context, p7a p7aVar, atb atbVar, lo0 lo0Var) {
        super(context, null);
        this.h0 = on0Var;
        this.e0 = p7aVar;
        this.f0 = atbVar;
        this.g0 = lo0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = gl.P1();
    }

    @Override // boc
    public final boolean c(MotionEvent motionEvent) {
        return this.h0.h1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        on0 on0Var = this.h0;
        ln0 ln0Var = on0Var.h1;
        int v0 = etb.v0(etb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(v0);
        if (!this.b0) {
            if (this.d0 || on0Var.j1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -gl.M(16.0f);
        lo0 lo0Var = this.g0;
        int M = gl.M(10.0f) + Math.max(i, lo0Var.j2 - (lo0Var.k1.getVisibility() == 0 ? gl.M(16.0f) + gl.m : 0));
        p7a p7aVar = this.e0;
        int max = Math.max(0, p7aVar.k2 - (p7aVar.d2.c == 1.0f ? gl.m : 0));
        float abs = Math.abs(M - max);
        if (ln0Var.getCurrentPosition() == 0) {
            float positionAnimated = ln0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - ln0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = gl.M(14.0f);
        RectF rectF = gl.P;
        rectF.set(0.0f, i2, getWidth(), gl.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.W.rewind();
        this.W.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.W);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // boc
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

    @Override // boc
    public final void t() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override // boc
    public final void v(boolean z) {
        on0 on0Var = this.h0;
        ln0 ln0Var = on0Var.h1;
        float positionAnimated = ln0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (on0Var.d) {
                gl.u1(on0Var.i1.b);
            }
        }
        ln0Var.invalidate();
    }
}
