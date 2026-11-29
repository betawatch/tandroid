// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ao0 extends xlc {
    private final Path W;
    public final Paint a0;
    public boolean b0;
    public boolean c0;
    public final boolean d0;
    public final /* synthetic */ l5a e0;
    public final /* synthetic */ wqb f0;
    public final /* synthetic */ ap0 g0;
    public final /* synthetic */ do0 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ao0(do0 do0Var, Context context, l5a l5aVar, wqb wqbVar, ap0 ap0Var) {
        super(context, null);
        this.h0 = do0Var;
        this.e0 = l5aVar;
        this.f0 = wqbVar;
        this.g0 = ap0Var;
        this.W = new Path();
        this.a0 = new Paint(1);
        this.d0 = hm.O1();
    }

    @Override // xlc
    public final boolean c(MotionEvent motionEvent) {
        return this.h0.l1.getCurrentPosition() == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float f;
        do0 do0Var = this.h0;
        ao0 ao0Var = do0Var.l1;
        int v0 = brb.v0(brb.h5, this.f0);
        Paint paint = this.a0;
        paint.setColor(v0);
        if (!this.b0) {
            if (this.d0 || do0Var.n1) {
                canvas.clipRect(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
            super.dispatchDraw(canvas);
            return;
        }
        int i = -hm.L(16.0f);
        ap0 ap0Var = this.g0;
        int L = hm.L(10.0f) + Math.max(i, ap0Var.n2 - (ap0Var.o1.getVisibility() == 0 ? hm.L(16.0f) + hm.m : 0));
        l5a l5aVar = this.e0;
        int max = Math.max(0, l5aVar.o2 - (l5aVar.h2.c == 1.0f ? hm.m : 0));
        float abs = Math.abs(L - max);
        if (ao0Var.getCurrentPosition() == 0) {
            float positionAnimated = ao0Var.getPositionAnimated() * abs;
            f = L < max ? L + positionAnimated : L - positionAnimated;
        } else {
            float positionAnimated2 = (1.0f - ao0Var.getPositionAnimated()) * abs;
            f = max < L ? max + positionAnimated2 : max - positionAnimated2;
        }
        int i2 = (int) f;
        float L2 = hm.L(14.0f);
        RectF rectF = hm.P;
        rectF.set(0.0f, i2, getWidth(), hm.L(8.0f) + getHeight());
        canvas.drawRoundRect(rectF, L2, L2, paint);
        canvas.save();
        this.W.rewind();
        this.W.addRoundRect(rectF, L2, L2, Path.Direction.CW);
        canvas.clipPath(this.W);
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // xlc
    public final float getAvailableTranslationX() {
        return (this.d0 || this.h0.n1) ? getMeasuredWidth() : super.getAvailableTranslationX();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        boolean z2 = this.c0;
        boolean z3 = this.h0.d;
        if (z2 != z3) {
            this.c0 = z3;
            if (z3) {
                this.e0.f1(true);
            }
        }
    }

    @Override // xlc
    public final void v() {
        this.b0 = false;
        this.h0.l1.invalidate();
    }

    @Override // xlc
    public final void x(boolean z) {
        do0 do0Var = this.h0;
        ao0 ao0Var = do0Var.l1;
        float positionAnimated = ao0Var.getPositionAnimated();
        if (positionAnimated <= 0.0f || positionAnimated >= 1.0f) {
            this.b0 = false;
        } else if (!this.b0) {
            this.b0 = true;
            if (do0Var.d) {
                hm.t1(do0Var.m1.b);
            }
        }
        ao0Var.invalidate();
    }
}
