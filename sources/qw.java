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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class qw extends vra implements qy0 {
    public final Paint m0;
    public final Paint n0;
    public final Paint o0;
    public final Paint p0;
    public final lm q0;
    public boolean r0;
    private final Path s0;
    public final RectF t0;
    public final RectF u0;
    private Path v0;
    public boolean w0;
    public final /* synthetic */ rw x0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qw(rw rwVar, Context context) {
        super(context, null);
        this.x0 = rwVar;
        this.m0 = new Paint(1);
        this.n0 = new Paint(1);
        this.o0 = new Paint(1);
        this.p0 = new Paint(1);
        new Paint(1);
        this.q0 = new lm(this, 0L, 420L, q53.h);
        this.s0 = new Path();
        this.t0 = new RectF();
        this.u0 = new RectF();
        this.v0 = new Path();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r20v0 */
    /* JADX WARN: Type inference failed for: r20v1 */
    /* JADX WARN: Type inference failed for: r20v3 */
    @Override // vra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z;
        int i;
        float f;
        rw rwVar = this.x0;
        o oVar = rwVar.L;
        if (this.r0) {
            return;
        }
        float min = Math.min(rwVar.x, 1.0f - rwVar.y);
        Paint paint = this.m0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - rwVar.J) * 96.0f * min));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        int y = rwVar.y() - gl.M(20.0f);
        boolean z2 = y < a.getCurrentActionBarHeight() + gl.m && min > 0.95f;
        if (rwVar.G != z2) {
            rwVar.G = z2;
            rwVar.u();
        }
        float d = this.q0.d(z2);
        if (rwVar.H != (d >= 0.999f)) {
            rwVar.H = d >= 0.999f;
            rwVar.r();
        }
        int V1 = gl.V1(Utilities.l(d), y, 0);
        float max = Math.max(1.0f - rwVar.x, rwVar.y) * rwVar.w();
        canvas.save();
        canvas.translate(getWidth() * rwVar.J, max);
        float f2 = V1;
        float width = getWidth();
        float M = gl.M(16.0f) + getHeight();
        RectF rectF = this.t0;
        rectF.set(0.0f, f2, width, M);
        float f3 = 1.0f - d;
        float M2 = gl.M(24.0f) * f3;
        if (d < 1.0f) {
            Paint paint2 = this.n0;
            paint2.setColor(0);
            i = 0;
            z = z2;
            f = 0.0f;
            paint2.setShadowLayer(gl.M(18.0f), 0.0f, -gl.M(3.0f), ctb.p1(min * 0.26f, -16777216));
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
        RectF rectF2 = gl.P;
        rectF2.set(rectF);
        rectF2.left = oVar.v0[i].getX();
        canvas.drawRect(rectF2, paint3);
        oVar.i0.t0 = (!z || gl.M(20.0f) + y > gl.m + oVar.K0) ? i : true;
        if (d > 0.0f) {
            canvas.save();
            float V12 = gl.V1(d, gl.M(20.0f) + y + 1, i);
            canvas.translate(0.0f, V12);
            oVar.i0.a(mm9.v(20.0f, y, 1) - V12, d, canvas, true);
            canvas.restore();
        }
        canvas.translate(0.0f, -max);
        if (!gl.m0 && (!oVar.v0[0].e() || canvas.isHardwareAccelerated())) {
            super.dispatchDraw(canvas);
        }
        canvas.translate(0.0f, max);
        if (d < 1.0f) {
            int f4 = yn2.f(d, ctb.p1(0.15f, gl.B(rwVar.v()) < 0.721f ? -1 : -16777216), -16777216);
            Paint paint4 = this.p0;
            paint4.setColor(f4);
            paint4.setAlpha((int) (paint4.getAlpha() * f3));
            float width2 = getWidth() / 2.0f;
            float M3 = ((gl.M(20.0f) / 2.0f) + f2) - (gl.M(8.0f) * d);
            float V13 = gl.V1(d, gl.M(32.0f), gl.M(48.0f)) / 2.0f;
            rectF.set(width2 - V13, M3 - gl.M(2.0f), width2 + V13, M3 + gl.M(2.0f));
            canvas.drawRoundRect(rectF, rectF.height() / 2.0f, rectF.height() / 2.0f, paint4);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            rw rwVar = this.x0;
            if (y < (rwVar.G ? 0 : rwVar.y())) {
                rwVar.a(true);
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // qy0
    public RectF getRect() {
        rw rwVar = this.x0;
        float max = (Math.max(1.0f - rwVar.x, rwVar.y) * rwVar.w()) + (rwVar.G ? 0 : rwVar.y() - gl.M(20.0f));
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
        rw rwVar = this.x0;
        o oVar = rwVar.L;
        if (!oVar.Q0.w()) {
            if (!(oVar.v0[0].b() ? !r2.b.canScrollVertically(-1) : false) || f2 >= -1000.0f) {
                rwVar.m(false, null);
            } else {
                rwVar.a(true);
            }
        }
        if (f != 0.0f || f2 != 0.0f) {
            erb erbVar = oVar.Q0;
            gl.r(erbVar.f0);
            erbVar.z = false;
        }
        this.w0 = true;
        return onNestedPreFling;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        rw rwVar = this.x0;
        o oVar = rwVar.L;
        if (!rwVar.I) {
            rwVar.I = i2 != 0;
        }
        if ((oVar.v0[0].b() ? !r0.b.canScrollVertically(-1) : false) && !oVar.Q0.w()) {
            iArr[1] = Math.min((int) (rwVar.w() * rwVar.y), i2);
            rwVar.y = Utilities.i(rwVar.y - (i2 / rwVar.w()), 1.0f, 0.0f);
            rwVar.A();
            rwVar.r();
        }
        if (i == 0 && i2 == 0) {
            return;
        }
        erb erbVar = oVar.Q0;
        gl.r(erbVar.f0);
        erbVar.z = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        this.w0 = false;
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        rw rwVar = this.x0;
        rwVar.I = false;
        if (!this.w0 && !rwVar.L.Q0.w()) {
            if (rwVar.y > 0.25f) {
                rwVar.a(true);
            } else {
                rwVar.m(false, null);
            }
        }
        super.onStopNestedScroll(view);
    }

    @Override // qy0
    public void setDrawingFromOverlay(boolean z) {
        if (this.r0 != z) {
            this.r0 = z;
            invalidate();
        }
    }

    @Override // qy0
    public final float y(Canvas canvas, RectF rectF, float f, RectF rectF2, float f2) {
        rectF2.set(getRect());
        gl.W1(f, rectF2, rectF, rectF2);
        rw rwVar = this.x0;
        o oVar = rwVar.L;
        float min = Math.min(rwVar.x, 1.0f - rwVar.y);
        float f3 = 1.0f - f;
        Paint paint = this.m0;
        paint.setColor(-16777216);
        paint.setAlpha((int) ((1.0f - rwVar.J) * min * f3 * 96.0f));
        canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), paint);
        float V1 = gl.V1(f, gl.M(16.0f), gl.M(18.0f));
        int w0 = ctb.w0(null, ctb.d6, false);
        Paint paint2 = this.o0;
        paint2.setColor(w0);
        this.v0.rewind();
        this.v0.addRoundRect(rectF2, V1, V1, Path.Direction.CW);
        canvas.drawPath(this.v0, paint2);
        if (getChildCount() == 1) {
            if (rwVar.G) {
                canvas.save();
                canvas.clipPath(this.v0);
                canvas.translate(0.0f, rectF2.top);
                oVar.i0.draw(canvas);
                canvas.restore();
            }
            View childAt = getChildAt(0);
            canvas.save();
            float S1 = gl.S1(1.0f, 0.99f, f);
            float f4 = S1 - 1.0f;
            if (Math.abs(f4) > 0.01f) {
                canvas.scale(S1, S1, rectF2.centerX(), rectF2.centerY());
            }
            canvas.clipPath(this.v0);
            if (Math.abs(f4) > 0.01f) {
                float f5 = 1.0f / S1;
                canvas.scale(f5, f5, rectF2.centerX(), rectF2.centerY());
            }
            canvas.translate(0.0f, ((rwVar.G ? oVar.i0.getMeasuredHeight() : 0) * f3) + (-rwVar.y()) + rectF2.top);
            childAt.draw(canvas);
            canvas.restore();
        }
        return V1;
    }
}
