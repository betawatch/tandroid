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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class ry extends i6b implements b11 {
    public final Paint a0;
    public final Paint b0;
    public final Paint c0;
    public final Paint d0;
    public final io e0;
    public boolean f0;
    private final Path g0;
    public final RectF h0;
    public final RectF i0;
    private Path j0;
    public boolean k0;
    public final /* synthetic */ sy l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ry(sy syVar, Context context) {
        super(context, null);
        this.l0 = syVar;
        this.a0 = new Paint(1);
        this.b0 = new Paint(1);
        this.c0 = new Paint(1);
        this.d0 = new Paint(1);
        new Paint(1);
        this.e0 = new io(this, 0L, 420L, m93.h);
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
        sy syVar = this.l0;
        o oVar = syVar.O;
        if (this.f0) {
            return;
        }
        float min = Math.min(syVar.x, 1.0f - syVar.y);
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - syVar.M) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = syVar.y() - cn.M(20.0f);
        boolean z2 = y < a.getCurrentActionBarHeight() + cn.m && min > 0.95f;
        if (syVar.J != z2) {
            syVar.J = z2;
            syVar.u();
        }
        float e = this.e0.e(z2);
        if (syVar.K != (e >= 0.999f)) {
            syVar.K = e >= 0.999f;
            syVar.r();
        }
        int Y1 = cn.Y1(Utilities.l(e), y, 0);
        float max = Math.max(1.0f - syVar.x, syVar.y) * syVar.w();
        canvas.save();
        canvas.translate(getWidth() * syVar.M, max);
        float f2 = Y1;
        float width = getWidth();
        float M = cn.M(16.0f) + getHeight();
        RectF rectF = this.h0;
        rectF.set(0.0f, f2, width, M);
        float f3 = 1.0f - e;
        float M2 = cn.M(24.0f) * f3;
        if (e < 1.0f) {
            Paint paint2 = this.b0;
            paint2.setColor(0);
            i = 0;
            z = z2;
            f = 0.0f;
            paint2.setShadowLayer(cn.M(18.0f), 0.0f, -cn.M(3.0f), l8c.q1(min * 0.26f, -16777216));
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
        RectF rectF2 = cn.P;
        rectF2.set(rectF);
        rectF2.left = oVar.y0[i].getX();
        canvas.drawRect(rectF2, paint3);
        oVar.l0.w0 = (!z || cn.M(20.0f) + y > cn.m + oVar.N0) ? i : true;
        if (e > 0.0f) {
            canvas.save();
            float Y12 = cn.Y1(e, cn.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, Y12);
            oVar.l0.a(dg9.w(20.0f, y, 1) - Y12, e, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!cn.n0 && (!oVar.y0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (e < 1.0f) {
            int f4 = or2.f(e, l8c.q1(0.15f, cn.B(syVar.v()) < 0.721f ? -1 : -16777216), -16777216);
            Paint paint4 = this.d0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width2 = getWidth() / 2.0f;
            float M3 = ((cn.M(20.0f) / 2.0f) + f2) - (cn.M(8.0f) * e);
            float Y13 = cn.Y1(e, cn.M(32.0f), cn.M(48.0f)) / 2.0f;
            rectF.set(width2 - Y13, M3 - cn.M(2.0f), width2 + Y13, M3 + cn.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            sy syVar = this.l0;
            if (y < (syVar.J ? 0 : syVar.y())) {
                syVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // b11
    public RectF getRect() {
        sy syVar = this.l0;
        float max = (Math.max(1.0f - syVar.x, syVar.y) * syVar.w()) + (syVar.J ? 0 : syVar.y() - cn.M(20.0f));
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
        sy syVar = this.l0;
        o oVar = syVar.O;
        if (!oVar.T0.w()) {
            if (!(oVar.y0[0].b() ? !r2.b.canScrollVertically(-1) : false) || f2 >= -1000.0f) {
                syVar.n(false, null);
            } else {
                syVar.a(true);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            m6c m6cVar = oVar.T0;
            cn.r(m6cVar.f0);
            m6cVar.z = false;
        }
        this.k0 = true;
        return onNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        sy syVar = this.l0;
        o oVar = syVar.O;
        if (!syVar.L) {
            syVar.L = i2 != 0;
        }
        if ((oVar.y0[0].b() ? !r0.b.canScrollVertically(-1) : false) && !oVar.T0.w()) {
            iArr[1] = Math.min((int) (syVar.w() * syVar.y), i2);
            syVar.y = Utilities.i(syVar.y - (i2 / syVar.w()), 1.0f, 0.0f);
            syVar.A();
            syVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        m6c m6cVar = oVar.T0;
        cn.r(m6cVar.f0);
        m6cVar.z = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.k0 = false;
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        sy syVar = this.l0;
        syVar.L = false;
        if (!this.k0 && !syVar.O.T0.w()) {
            if (syVar.y > 0.25f) {
                syVar.a(true);
            } else {
                syVar.n(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override // b11
    public void setDrawingFromOverlay(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            invalidate();
        }
    }

    @Override // b11
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        cn.Z1(f, rectF2, rectF, rectF2);
        sy syVar = this.l0;
        o oVar = syVar.O;
        float min = Math.min(syVar.x, 1.0f - syVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.a0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - syVar.M) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float Y1 = cn.Y1(f, cn.M(16.0f), cn.M(18.0f));
        int v0 = l8c.v0(null, l8c.X5, false);
        Paint paint2 = this.c0;
        paint2.setColor(v0);
        this.j0.rewind();
        this.j0.addRoundRect(rectF2, Y1, Y1, Path.Direction.CW);
        canvas.drawPath(this.j0, paint2);
        if (getChildCount() == 1) {
            if (syVar.J) {
                canvas.save();
                canvas.clipPath(this.j0);
                canvas.translate(0.0f, rectF2.top);
                oVar.l0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float V1 = cn.V1(1.0f, 0.99f, f);
            float f4 = V1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(V1, V1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.j0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / V1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            canvas.translate(0.0f, ((syVar.J ? oVar.l0.getMeasuredHeight() : 0) * f3) + (-syVar.y()) + rectF2.top);
            childAt.draw(canvas);
            canvas.restore();
        }
        return Y1;
    }
}
