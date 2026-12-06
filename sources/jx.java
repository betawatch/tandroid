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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class jx extends kua implements iz0 {
    public final Paint T;
    public final Paint U;
    public final Paint V;
    public final Paint W;
    public final zm a0;
    public boolean b0;
    private final Path c0;
    public final RectF d0;
    public final RectF e0;
    private Path f0;
    public boolean g0;
    public final /* synthetic */ kx h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jx(kx kxVar, Context context) {
        super(context, null);
        this.h0 = kxVar;
        this.T = new Paint(1);
        this.U = new Paint(1);
        this.V = new Paint(1);
        this.W = new Paint(1);
        new Paint(1);
        this.a0 = new zm(this, 0L, 420L, n63.h);
        this.c0 = new Path();
        this.d0 = new RectF();
        this.e0 = new RectF();
        this.f0 = new Path();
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
        kx kxVar = this.h0;
        o oVar = kxVar.L;
        if (this.b0) {
            return;
        }
        float min = Math.min(kxVar.x, 1.0f - kxVar.y);
        Paint paint = this.T;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - kxVar.J) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = kxVar.y() - ul.M(20.0f);
        boolean z2 = y < a.getCurrentActionBarHeight() + ul.m && min > 0.95f;
        if (kxVar.G != z2) {
            kxVar.G = z2;
            kxVar.s();
        }
        float d = this.a0.d(z2);
        if (kxVar.H != (d >= 0.999f)) {
            kxVar.H = d >= 0.999f;
            kxVar.r();
        }
        int W1 = ul.W1(Utilities.l(d), y, 0);
        float max = Math.max(1.0f - kxVar.x, kxVar.y) * kxVar.w();
        canvas.save();
        canvas.translate(getWidth() * kxVar.J, max);
        float f2 = W1;
        float width = getWidth();
        float M = ul.M(16.0f) + getHeight();
        RectF rectF = this.d0;
        rectF.set(0.0f, f2, width, M);
        float f3 = 1.0f - d;
        float M2 = ul.M(24.0f) * f3;
        if (d < 1.0f) {
            Paint paint2 = this.U;
            paint2.setColor(0);
            i = 0;
            z = z2;
            f = 0.0f;
            paint2.setShadowLayer(ul.M(18.0f), 0.0f, -ul.M(3.0f), svb.r1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M2, M2, paint2);
        } else {
            z = z2;
            i = 0;
            f = 0.0f;
        }
        if (M2 <= f) {
            canvas.clipRect(rectF);
        } else {
            this.c0.rewind();
            this.c0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.c0);
        }
        int backgroundColor = oVar.v0[1].getBackgroundColor();
        Paint paint3 = this.V;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.v0[i].getBackgroundColor());
        RectF rectF2 = ul.P;
        rectF2.set(rectF);
        rectF2.left = oVar.v0[i].getX();
        canvas.drawRect(rectF2, paint3);
        oVar.i0.t0 = (!z || ul.M(20.0f) + y > ul.m + oVar.K0) ? i : true;
        if (d > 0.0f) {
            canvas.save();
            float W12 = ul.W1(d, ul.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, W12);
            oVar.i0.a(to9.w(20.0f, y, 1) - W12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!ul.n0 && (!oVar.v0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (d < 1.0f) {
            int f4 = qo2.f(d, svb.r1(0.15f, ul.B(kxVar.v()) < 0.721f ? -1 : -16777216), -16777216);
            Paint paint4 = this.W;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width2 = getWidth() / 2.0f;
            float M3 = ((ul.M(20.0f) / 2.0f) + f2) - (ul.M(8.0f) * d);
            float W13 = ul.W1(d, ul.M(32.0f), ul.M(48.0f)) / 2.0f;
            rectF.set(width2 - W13, M3 - ul.M(2.0f), width2 + W13, M3 + ul.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            kx kxVar = this.h0;
            if (y < (kxVar.G ? 0 : kxVar.y())) {
                kxVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // iz0
    public RectF getRect() {
        kx kxVar = this.h0;
        float max = (Math.max(1.0f - kxVar.x, kxVar.y) * kxVar.w()) + (kxVar.G ? 0 : kxVar.y() - ul.M(20.0f));
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.e0;
        rectF.set(0.0f, max, width, height);
        return rectF;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.h0.A();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        kx kxVar = this.h0;
        o oVar = kxVar.L;
        if (!oVar.Q0.w()) {
            if (!(oVar.v0[0].b() ? !r2.b.canScrollVertically(-1) : false) || f2 >= -1000.0f) {
                kxVar.m(false, null);
            } else {
                kxVar.a(true);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            ttb ttbVar = oVar.Q0;
            ul.r(ttbVar.f0);
            ttbVar.z = false;
        }
        this.g0 = true;
        return onNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        kx kxVar = this.h0;
        o oVar = kxVar.L;
        if (!kxVar.I) {
            kxVar.I = i2 != 0;
        }
        if ((oVar.v0[0].b() ? !r0.b.canScrollVertically(-1) : false) && !oVar.Q0.w()) {
            iArr[1] = Math.min((int) (kxVar.w() * kxVar.y), i2);
            kxVar.y = Utilities.i(kxVar.y - (i2 / kxVar.w()), 1.0f, 0.0f);
            kxVar.A();
            kxVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        ttb ttbVar = oVar.Q0;
        ul.r(ttbVar.f0);
        ttbVar.z = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.g0 = false;
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        kx kxVar = this.h0;
        kxVar.I = false;
        if (!this.g0 && !kxVar.L.Q0.w()) {
            if (kxVar.y > 0.25f) {
                kxVar.a(true);
            } else {
                kxVar.m(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override // iz0
    public void setDrawingFromOverlay(boolean z) {
        if (this.b0 != z) {
            this.b0 = z;
            invalidate();
        }
    }

    @Override // iz0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        ul.X1(f, rectF2, rectF, rectF2);
        kx kxVar = this.h0;
        o oVar = kxVar.L;
        float min = Math.min(kxVar.x, 1.0f - kxVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.T;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - kxVar.J) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float W1 = ul.W1(f, ul.M(16.0f), ul.M(18.0f));
        int x0 = svb.x0(null, svb.d6, false);
        Paint paint2 = this.V;
        paint2.setColor(x0);
        this.f0.rewind();
        this.f0.addRoundRect(rectF2, W1, W1, Path.Direction.CW);
        canvas.drawPath(this.f0, paint2);
        if (getChildCount() == 1) {
            if (kxVar.G) {
                canvas.save();
                canvas.clipPath(this.f0);
                canvas.translate(0.0f, rectF2.top);
                oVar.i0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float T1 = ul.T1(1.0f, 0.99f, f);
            float f4 = T1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(T1, T1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.f0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / T1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            canvas.translate(0.0f, ((kxVar.G ? oVar.i0.getMeasuredHeight() : 0) * f3) + (-kxVar.y()) + rectF2.top);
            childAt.draw(canvas);
            canvas.restore();
        }
        return W1;
    }
}
