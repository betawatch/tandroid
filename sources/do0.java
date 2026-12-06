// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class do0 extends tqc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ w9a e0;
    public final /* synthetic */ nvb f0;
    public final /* synthetic */ dp0 g0;
    public final /* synthetic */ go0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public do0(go0 go0Var, Context context, w9a w9aVar, nvb nvbVar, dp0 dp0Var) {
        super(context, null);
        this.h0 = go0Var;
        this.e0 = w9aVar;
        this.f0 = nvbVar;
        this.g0 = dp0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = ul.Q1();
    }

    @Override // tqc
    public final boolean c(MotionEvent motionEvent) {
        return this.h0.h1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        go0 go0Var = this.h0;
        do0 do0Var = go0Var.h1;
        int w0 = svb.w0(svb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(w0);
        if (!this.b0) {
            if (this.d0 || go0Var.j1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -ul.M(16.0f);
        dp0 dp0Var = this.g0;
        int M = ul.M(10.0f) + Math.max(i, dp0Var.j2 - (dp0Var.k1.getVisibility() == 0 ? ul.M(16.0f) + ul.m : 0));
        w9a w9aVar = this.e0;
        int max = Math.max(0, w9aVar.k2 - (w9aVar.d2.c == 1.0f ? ul.m : 0));
        float abs = Math.abs(M - max);
        if (do0Var.getCurrentPosition() == 0) {
            float positionAnimated = do0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - do0Var.getPositionAnimated()) * abs;
            f = max < M ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float M2 = ul.M(14.0f);
        RectF rectF = ul.P;
        rectF.set(0.0f, i2, getWidth(), ul.M(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, M2, M2, paint);
        canvas.save();
        this.W.rewind();
        this.W.addRoundRect(rectF, M2, M2, Path.Direction.CW);
        canvas.clipPath(this.W);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // tqc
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

    @Override // tqc
    public final void t() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override // tqc
    public final void w(boolean z) {
        go0 go0Var = this.h0;
        do0 do0Var = go0Var.h1;
        float positionAnimated = do0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (go0Var.d) {
                ul.v1(go0Var.i1.b);
            }
        }
        do0Var.invalidate();
    }
}
