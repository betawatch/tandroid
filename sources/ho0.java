// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ho0 extends owc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ pda e0;
    public final /* synthetic */ k0c f0;
    public final /* synthetic */ hp0 g0;
    public final /* synthetic */ ko0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ho0(ko0 ko0Var, Context context, pda pdaVar, k0c k0cVar, hp0 hp0Var) {
        super(context, null);
        this.h0 = ko0Var;
        this.e0 = pdaVar;
        this.f0 = k0cVar;
        this.g0 = hp0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = bm.S1();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        ko0 ko0Var = this.h0;
        ho0 ho0Var = ko0Var.h1;
        int u0 = p0c.u0(p0c.b5, this.f0);
        Paint paint = this.a0;
        paint.setColor(u0);
        if (!this.b0) {
            if (this.d0 || ko0Var.j1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -bm.M(16.0f);
        hp0 hp0Var = this.g0;
        int M = bm.M(10.0f) + Math.max(i, hp0Var.j2 - (hp0Var.k1.getVisibility() == 0 ? bm.M(16.0f) + bm.m : 0));
        pda pdaVar = this.e0;
        int max = Math.max(0, pdaVar.k2 - (pdaVar.d2.c == 1.0f ? bm.m : 0));
        float abs = Math.abs(M - max);
        if (ho0Var.getCurrentPosition() == 0) {
            float positionAnimated = ho0Var.getPositionAnimated() * abs;
            f = M < max ? M + positionAnimated : M - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - ho0Var.getPositionAnimated()) * abs;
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

    @Override // owc
    public final boolean g(MotionEvent motionEvent) {
        return this.h0.h1.getCurrentPosition() == 1;
    }

    @Override // owc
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
                this.e0.a1(true);
            }
        }
    }

    @Override // owc
    public final void u() {
        this.b0 = false;
        this.h0.h1.invalidate();
    }

    @Override // owc
    public final void w(boolean z) {
        ko0 ko0Var = this.h0;
        ho0 ho0Var = ko0Var.h1;
        float positionAnimated = ho0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (ko0Var.d) {
                bm.x1(ko0Var.i1.b);
            }
        }
        ho0Var.invalidate();
    }
}
