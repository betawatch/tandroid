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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rw extends rqa implements fy0 {
    public final Paint m0;
    public final Paint n0;
    public final Paint o0;
    public final Paint p0;
    public final mm q0;
    public boolean r0;
    private final Path s0;
    public final RectF t0;
    public final RectF u0;
    private Path v0;
    public boolean w0;
    public final /* synthetic */ sw x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rw(sw swVar, Context context) {
        super(context, null);
        this.x0 = swVar;
        this.m0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        new Paint(1);
        this.q0 = new mm(this, 0L, 420L, v43.h);
        this.s0 = new Path();
        this.t0 = new RectF();
        this.u0 = new RectF();
        this.v0 = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    @Override // rqa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int i;
        float f;
        sw swVar = this.x0;
        o oVar = swVar.L;
        if (this.r0) {
            return;
        }
        float min = Math.min(swVar.x, 1.0f - swVar.y);
        Paint paint = this.m0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - swVar.J) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int x = swVar.x() - hl.M(20.0f);
        boolean z2 = x < a.getCurrentActionBarHeight() + hl.m && min > 0.95f;
        if (swVar.G != z2) {
            swVar.G = z2;
            swVar.u();
        }
        float d = this.q0.d(z2);
        if (swVar.H != (d >= 0.999f)) {
            swVar.H = d >= 0.999f;
            swVar.r();
        }
        int V1 = hl.V1(Utilities.l(d), x, 0);
        float max = Math.max(1.0f - swVar.x, swVar.y) * swVar.w();
        canvas.save();
        canvas.translate(getWidth() * swVar.J, max);
        float f2 = V1;
        float width = getWidth();
        float M = hl.M(16.0f) + getHeight();
        RectF rectF = this.t0;
        rectF.set(0.0f, f2, width, M);
        float f3 = 1.0f - d;
        float M2 = hl.M(24.0f) * f3;
        if (d < 1.0f) {
            Paint paint2 = this.n0;
            paint2.setColor(0);
            i = 0;
            z = z2;
            f = 0.0f;
            paint2.setShadowLayer(hl.M(18.0f), 0.0f, -hl.M(3.0f), xrb.p1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M2, M2, paint2);
        } else {
            z = z2;
            i = 0;
            f = 0.0f;
        }
        if (M2 <= f) {
            canvas.clipRect(rectF);
        } else {
            this.s0.rewind();
            this.s0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.s0);
        }
        int backgroundColor = oVar.v0[1].getBackgroundColor();
        Paint paint3 = this.o0;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.v0[i].getBackgroundColor());
        RectF rectF2 = hl.P;
        rectF2.set(rectF);
        rectF2.left = oVar.v0[i].getX();
        canvas.drawRect(rectF2, paint3);
        oVar.i0.t0 = (!z || hl.M(20.0f) + x > hl.m + oVar.K0) ? i : true;
        if (d > 0.0f) {
            canvas.save();
            float V12 = hl.V1(d, hl.M(20.0f) + x + 1, i);
            canvas.translate(0.0f, V12);
            oVar.i0.a(jl9.v(20.0f, x, 1) - V12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!hl.m0 && (!oVar.v0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (d < 1.0f) {
            int f4 = fn2.f(d, xrb.p1(0.15f, hl.B(swVar.v()) < 0.721f ? -1 : -16777216), -16777216);
            Paint paint4 = this.p0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width2 = getWidth() / 2.0f;
            float M3 = ((hl.M(20.0f) / 2.0f) + f2) - (hl.M(8.0f) * d);
            float V13 = hl.V1(d, hl.M(32.0f), hl.M(48.0f)) / 2.0f;
            rectF.set(width2 - V13, M3 - hl.M(2.0f), width2 + V13, M3 + hl.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            sw swVar = this.x0;
            if (y < (swVar.G ? 0 : swVar.x())) {
                swVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // fy0
    public RectF getRect() {
        sw swVar = this.x0;
        float max = (Math.max(1.0f - swVar.x, swVar.y) * swVar.w()) + (swVar.G ? 0 : swVar.x() - hl.M(20.0f));
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.u0;
        rectF.set(0.0f, max, width, height);
        return rectF;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.x0.A();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        sw swVar = this.x0;
        o oVar = swVar.L;
        if (!oVar.Q0.w()) {
            if (!(oVar.v0[0].b() ? !r2.b.canScrollVertically(-1) : false) || f2 >= -1000.0f) {
                swVar.m(false, null);
            } else {
                swVar.a(true);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            ypb ypbVar = oVar.Q0;
            hl.r(ypbVar.f0);
            ypbVar.z = false;
        }
        this.w0 = true;
        return onNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        sw swVar = this.x0;
        o oVar = swVar.L;
        if (!swVar.I) {
            swVar.I = i2 != 0;
        }
        if ((oVar.v0[0].b() ? !r0.b.canScrollVertically(-1) : false) && !oVar.Q0.w()) {
            iArr[1] = Math.min((int) (swVar.w() * swVar.y), i2);
            swVar.y = Utilities.i(swVar.y - (i2 / swVar.w()), 1.0f, 0.0f);
            swVar.A();
            swVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        ypb ypbVar = oVar.Q0;
        hl.r(ypbVar.f0);
        ypbVar.z = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.w0 = false;
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        sw swVar = this.x0;
        swVar.I = false;
        if (!this.w0 && !swVar.L.Q0.w()) {
            if (swVar.y > 0.25f) {
                swVar.a(true);
            } else {
                swVar.m(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override // fy0
    public void setDrawingFromOverlay(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            invalidate();
        }
    }

    @Override // fy0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        hl.W1(f, rectF2, rectF, rectF2);
        sw swVar = this.x0;
        o oVar = swVar.L;
        float min = Math.min(swVar.x, 1.0f - swVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.m0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - swVar.J) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float V1 = hl.V1(f, hl.M(16.0f), hl.M(18.0f));
        int w0 = xrb.w0(null, xrb.d6, false);
        Paint paint2 = this.o0;
        paint2.setColor(w0);
        this.v0.rewind();
        this.v0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.v0, paint2);
        if (getChildCount() == 1) {
            if (swVar.G) {
                canvas.save();
                canvas.clipPath(this.v0);
                canvas.translate(0.0f, rectF2.top);
                oVar.i0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float S1 = hl.S1(1.0f, 0.99f, f);
            float f4 = S1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.v0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / S1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            canvas.translate(0.0f, ((swVar.G ? oVar.i0.getMeasuredHeight() : 0) * f3) + (-swVar.x()) + rectF2.top);
            childAt.draw(canvas);
            canvas.restore();
        }
        return V1;
    }
}
