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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class qx extends l4b implements b01 {
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final hn e0;
    public boolean f0;
    private final Path g0;
    public final RectF h0;
    public final RectF i0;
    private Path j0;
    public boolean k0;
    public final /* synthetic */ rx l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qx(rx rxVar, Context context) {
        super(context, null);
        this.l0 = rxVar;
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Paint(1);
        this.d0 = new Paint(1);
        new Paint(1);
        this.e0 = new hn(this, 0L, 420L, i83.h);
        this.g0 = new Path();
        this.h0 = new RectF();
        this.i0 = new RectF();
        this.j0 = new Path();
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
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        if (this.f0) {
            return;
        }
        float min = Math.min(rxVar.x, 1.0f - rxVar.y);
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - rxVar.M) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = rxVar.y() - cm.M(20.0f);
        boolean z2 = y < a.getCurrentActionBarHeight() + cm.m && min > 0.95f;
        if (rxVar.J != z2) {
            rxVar.J = z2;
            rxVar.u();
        }
        float d = this.e0.d(z2);
        if (rxVar.K != (d >= 0.999f)) {
            rxVar.K = d >= 0.999f;
            rxVar.r();
        }
        int X1 = cm.X1(Utilities.l(d), y, 0);
        float max = Math.max(1.0f - rxVar.x, rxVar.y) * rxVar.x();
        canvas.save();
        canvas.translate(getWidth() * rxVar.M, max);
        float f2 = X1;
        float width = getWidth();
        float M = cm.M(16.0f) + getHeight();
        RectF rectF = this.h0;
        rectF.set(0.0f, f2, width, M);
        float f3 = 1.0f - d;
        float M2 = cm.M(24.0f) * f3;
        if (d < 1.0f) {
            Paint paint2 = this.b0;
            paint2.setColor(0);
            i = 0;
            z = z2;
            f = 0.0f;
            paint2.setShadowLayer(cm.M(18.0f), 0.0f, -cm.M(3.0f), j6c.p1(min * 0.26f, -16777216));
            canvas.drawRoundRect(rectF, M2, M2, paint2);
        } else {
            z = z2;
            i = 0;
            f = 0.0f;
        }
        if (M2 <= f) {
            canvas.clipRect(rectF);
        } else {
            this.g0.rewind();
            this.g0.addRoundRect(rectF, M2, M2, Path.Direction.CW);
            canvas.clipPath(this.g0);
        }
        int backgroundColor = oVar.y0[1].getBackgroundColor();
        Paint paint3 = this.c0;
        paint3.setColor(backgroundColor);
        canvas.drawRect(rectF, paint3);
        paint3.setColor(oVar.y0[i].getBackgroundColor());
        RectF rectF2 = cm.P;
        rectF2.set(rectF);
        rectF2.left = oVar.y0[i].getX();
        canvas.drawRect(rectF2, paint3);
        oVar.l0.w0 = (!z || cm.M(20.0f) + y > cm.m + oVar.N0) ? i : true;
        if (d > 0.0f) {
            canvas.save();
            float X12 = cm.X1(d, cm.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, X12);
            oVar.l0.a(le9.w(20.0f, y, 1) - X12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!cm.n0 && (!oVar.y0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (d < 1.0f) {
            int f4 = lq2.f(d, j6c.p1(0.15f, cm.B(rxVar.v()) < 0.721f ? -1 : -16777216), -16777216);
            Paint paint4 = this.d0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width2 = getWidth() / 2.0f;
            float M3 = ((cm.M(20.0f) / 2.0f) + f2) - (cm.M(8.0f) * d);
            float X13 = cm.X1(d, cm.M(32.0f), cm.M(48.0f)) / 2.0f;
            rectF.set(width2 - X13, M3 - cm.M(2.0f), width2 + X13, M3 + cm.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            rx rxVar = this.l0;
            if (y < (rxVar.J ? 0 : rxVar.y())) {
                rxVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // b01
    public RectF getRect() {
        rx rxVar = this.l0;
        float max = (Math.max(1.0f - rxVar.x, rxVar.y) * rxVar.x()) + (rxVar.J ? 0 : rxVar.y() - cm.M(20.0f));
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.i0;
        rectF.set(0.0f, max, width, height);
        return rectF;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.l0.A();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        boolean onNestedPreFling = super.onNestedPreFling(view, f, f2);
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        if (!oVar.T0.w()) {
            if (!(oVar.y0[0].b() ? !r2.b.canScrollVertically(-1) : false) || f2 >= -1000.0f) {
                rxVar.n(false, null);
            } else {
                rxVar.a(true);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            k4c k4cVar = oVar.T0;
            cm.r(k4cVar.f0);
            k4cVar.z = false;
        }
        this.k0 = true;
        return onNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        if (!rxVar.L) {
            rxVar.L = i2 != 0;
        }
        if ((oVar.y0[0].b() ? !r0.b.canScrollVertically(-1) : false) && !oVar.T0.w()) {
            iArr[1] = Math.min((int) (rxVar.x() * rxVar.y), i2);
            rxVar.y = Utilities.i(rxVar.y - (i2 / rxVar.x()), 1.0f, 0.0f);
            rxVar.A();
            rxVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        k4c k4cVar = oVar.T0;
        cm.r(k4cVar.f0);
        k4cVar.z = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.k0 = false;
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        rx rxVar = this.l0;
        rxVar.L = false;
        if (!this.k0 && !rxVar.O.T0.w()) {
            if (rxVar.y > 0.25f) {
                rxVar.a(true);
            } else {
                rxVar.n(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override // b01
    public void setDrawingFromOverlay(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            invalidate();
        }
    }

    @Override // b01
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        cm.Y1(f, rectF2, rectF, rectF2);
        rx rxVar = this.l0;
        o oVar = rxVar.O;
        float min = Math.min(rxVar.x, 1.0f - rxVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - rxVar.M) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float X1 = cm.X1(f, cm.M(16.0f), cm.M(18.0f));
        int v0 = j6c.v0(null, j6c.X5, false);
        Paint paint2 = this.c0;
        paint2.setColor(v0);
        this.j0.rewind();
        this.j0.addRoundRect(rectF2, X1, X1, Path.Direction.CW);
        canvas.drawPath(this.j0, paint2);
        if (getChildCount() == 1) {
            if (rxVar.J) {
                canvas.save();
                canvas.clipPath(this.j0);
                canvas.translate(0.0f, rectF2.top);
                oVar.l0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float U1 = cm.U1(1.0f, 0.99f, f);
            float f4 = U1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(U1, U1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.j0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / U1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            canvas.translate(0.0f, ((rxVar.J ? oVar.l0.getMeasuredHeight() : 0) * f3) + (-rxVar.y()) + rectF2.top);
            childAt.draw(canvas);
            canvas.restore();
        }
        return X1;
    }
}
