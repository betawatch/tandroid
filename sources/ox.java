// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ox extends mwa implements nz0 {
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final Paint a0;
    public final gn b0;
    public boolean c0;
    private final Path d0;
    public final RectF e0;
    public final RectF f0;
    private Path g0;
    public boolean h0;
    public final /* synthetic */ px i0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ox(px pxVar, Context context) {
        super(context, null);
        this.i0 = pxVar;
        this.U = new Paint(1);
        this.V = new Paint(1);
        this.W = new Paint(1);
        this.a0 = new Paint(1);
        new Paint(1);
        this.b0 = new gn(this, 0L, 420L, f73.h);
        this.d0 = new Path();
        this.e0 = new RectF();
        this.f0 = new RectF();
        this.g0 = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int i;
        float f;
        px pxVar = this.i0;
        o oVar = pxVar.L;
        if (this.c0) {
            return;
        }
        float min = Math.min(pxVar.x, 1.0f - pxVar.y);
        Paint paint = this.U;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - pxVar.J) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = pxVar.y() - bm.M(20.0f);
        boolean z2 = y < a.getCurrentActionBarHeight() + bm.m && min > 0.95f;
        if (pxVar.G != z2) {
            pxVar.G = z2;
            pxVar.u();
        }
        float d = this.b0.d(z2);
        if (pxVar.H != (d >= 0.999f)) {
            pxVar.H = d >= 0.999f;
            pxVar.r();
        }
        int X1 = bm.X1(Utilities.l(d), y, 0);
        float max = Math.max(1.0f - pxVar.x, pxVar.y) * pxVar.w();
        canvas.save();
        canvas.translate(getWidth() * pxVar.J, max);
        float f2 = X1;
        float width = getWidth();
        float M = bm.M(16.0f) + getHeight();
        RectF rectF = this.e0;
        rectF.set(0.0f, f2, width, M);
        float f3 = 1.0f - d;
        float M2 = bm.M(24.0f) * f3;
        if (d < 1.0f) {
            Paint paint2 = this.V;
            paint2.setColor(0);
            i = 0;
            z = z2;
            f = 0.0f;
            paint2.setShadowLayer(bm.M(18.0f), 0.0f, -bm.M(3.0f), cyb.p1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M2, M2, paint2);
        } else {
            z = z2;
            i = 0;
            f = 0.0f;
        }
        if (M2 <= f) {
            canvas.clipRect(rectF);
        } else {
            this.d0.rewind();
            this.d0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.d0);
        }
        int backgroundColor = oVar.v0[1].getBackgroundColor();
        Paint paint3 = this.W;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.v0[i].getBackgroundColor());
        RectF rectF2 = bm.P;
        rectF2.set(rectF);
        rectF2.left = oVar.v0[i].getX();
        canvas.drawRect(rectF2, paint3);
        oVar.i0.t0 = (!z || bm.M(20.0f) + y > bm.m + oVar.K0) ? i : true;
        if (d > 0.0f) {
            canvas.save();
            float X12 = bm.X1(d, bm.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, X12);
            oVar.i0.a(ps9.v(20.0f, y, 1) - X12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!bm.n0 && (!oVar.v0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (d < 1.0f) {
            int f4 = hp2.f(d, cyb.p1(0.15f, bm.B(pxVar.v()) < 0.721f ? -1 : -16777216), -16777216);
            Paint paint4 = this.a0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width2 = getWidth() / 2.0f;
            float M3 = ((bm.M(20.0f) / 2.0f) + f2) - (bm.M(8.0f) * d);
            float X13 = bm.X1(d, bm.M(32.0f), bm.M(48.0f)) / 2.0f;
            rectF.set(width2 - X13, M3 - bm.M(2.0f), width2 + X13, M3 + bm.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            px pxVar = this.i0;
            if (y < (pxVar.G ? 0 : pxVar.y())) {
                pxVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // nz0
    public RectF getRect() {
        px pxVar = this.i0;
        float max = (Math.max(1.0f - pxVar.x, pxVar.y) * pxVar.w()) + (pxVar.G ? 0 : pxVar.y() - bm.M(20.0f));
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.f0;
        rectF.set(0.0f, max, width, height);
        return rectF;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.i0.A();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        px pxVar = this.i0;
        o oVar = pxVar.L;
        if (!oVar.Q0.w()) {
            if (!(oVar.v0[0].b() ? !r2.b.canScrollVertically(-1) : false) || f2 >= -1000.0f) {
                pxVar.m(false, null);
            } else {
                pxVar.a(true);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            fwb fwbVar = oVar.Q0;
            bm.r(fwbVar.f0);
            fwbVar.z = false;
        }
        this.h0 = true;
        return onNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        px pxVar = this.i0;
        o oVar = pxVar.L;
        if (!pxVar.I) {
            pxVar.I = i2 != 0;
        }
        if ((oVar.v0[0].b() ? !r0.b.canScrollVertically(-1) : false) && !oVar.Q0.w()) {
            iArr[1] = Math.min((int) (pxVar.w() * pxVar.y), i2);
            pxVar.y = Utilities.i(pxVar.y - (i2 / pxVar.w()), 1.0f, 0.0f);
            pxVar.A();
            pxVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        fwb fwbVar = oVar.Q0;
        bm.r(fwbVar.f0);
        fwbVar.z = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.h0 = false;
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        px pxVar = this.i0;
        pxVar.I = false;
        if (!this.h0 && !pxVar.L.Q0.w()) {
            if (pxVar.y > 0.25f) {
                pxVar.a(true);
            } else {
                pxVar.m(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override // nz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.c0 != z) {
            this.c0 = z;
            invalidate();
        }
    }

    @Override // nz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        bm.Y1(f, rectF2, rectF, rectF2);
        px pxVar = this.i0;
        o oVar = pxVar.L;
        float min = Math.min(pxVar.x, 1.0f - pxVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.U;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - pxVar.J) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float X1 = bm.X1(f, bm.M(16.0f), bm.M(18.0f));
        int v0 = cyb.v0(null, cyb.X5, false);
        Paint paint2 = this.W;
        paint2.setColor(v0);
        this.g0.rewind();
        this.g0.addRoundRect(rectF2, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.g0, paint2);
        if (getChildCount() == 1) {
            if (pxVar.G) {
                canvas.save();
                canvas.clipPath(this.g0);
                canvas.translate(0.0f, rectF2.top);
                oVar.i0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float U1 = bm.U1(1.0f, 0.99f, f);
            float f4 = U1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.g0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / U1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            canvas.translate(0.0f, ((pxVar.G ? oVar.i0.getMeasuredHeight() : 0) * f3) + (-pxVar.y()) + rectF2.top);
            childAt.draw(canvas);
            canvas.restore();
        }
        return X1;
    }
}
