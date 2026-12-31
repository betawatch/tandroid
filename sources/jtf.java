// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jtf extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ mtf e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jtf(mtf mtfVar, Activity activity) {
        super(activity);
        this.e = mtfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        mtf mtfVar = this.e;
        if (view == mtfVar.w) {
            if (mtfVar.q0 || mtfVar.p0) {
                return false;
            }
        } else if (view != mtfVar.g0) {
            if (view == mtfVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (mtfVar.j1 || mtfVar.l1 != null) {
            canvas.save();
            float f = mtfVar.i1;
            canvas.scale(f, f, mtfVar.e1, mtfVar.f1);
            canvas.translate(mtfVar.b1, mtfVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        mtf mtfVar = this.e;
        zsf zsfVar = mtfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            mtfVar.H.b(false, false);
            mtfVar.w.a();
            pm.r(zsfVar);
            if (mtfVar.s0 == 3) {
                pm.i3(zsfVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        xvf xvfVar;
        mtf mtfVar = this.e;
        zsf zsfVar = mtfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            mtfVar.H.b(false, false);
            mtfVar.w.a();
            pm.r(zsfVar);
            if (mtfVar.s0 == 3) {
                pm.i3(zsfVar, 10000L);
            }
        }
        if (!mtfVar.k1 && !mtfVar.d1 && !mtfVar.j1 && motionEvent.getActionMasked() != 0) {
            mtfVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            mtfVar.k1 = false;
            mtfVar.d1 = false;
            mtfVar.j1 = false;
        }
        hvf hvfVar = mtfVar.p0 ? mtfVar.g0 : mtfVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = pm.P;
                rectF.set(hvfVar.getX(), hvfVar.getY(), hvfVar.getX() + hvfVar.getMeasuredWidth(), hvfVar.getY() + hvfVar.getMeasuredHeight());
                rectF.inset(((hvfVar.getMeasuredHeight() * hvfVar.a0) - hvfVar.getMeasuredHeight()) / 2.0f, ((hvfVar.getMeasuredWidth() * hvfVar.a0) - hvfVar.getMeasuredWidth()) / 2.0f);
                boolean z = rd5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, hvfVar.getMeasuredWidth() - pm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, hvfVar.getMeasuredHeight() - pm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                mtfVar.k1 = contains;
                if (!contains) {
                    mtfVar.e();
                }
            }
            if (mtfVar.k1 && !mtfVar.d1 && motionEvent.getPointerCount() == 2) {
                mtfVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                mtfVar.e1 = x;
                mtfVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                mtfVar.f1 = y;
                mtfVar.Z0 = y;
                mtfVar.i1 = 1.0f;
                mtfVar.g1 = motionEvent.getPointerId(0);
                mtfVar.h1 = motionEvent.getPointerId(1);
                mtfVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && mtfVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (mtfVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (mtfVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                mtfVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / mtfVar.a1;
                mtfVar.i1 = hypot;
                if (hypot > 1.005f && !mtfVar.j1) {
                    mtfVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    mtfVar.e1 = x2;
                    mtfVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    mtfVar.f1 = y2;
                    mtfVar.Z0 = y2;
                    mtfVar.i1 = 1.0f;
                    mtfVar.b1 = 0.0f;
                    mtfVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    mtfVar.j1 = true;
                    mtfVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = mtfVar.Y0 - x3;
                float f3 = mtfVar.Z0 - y3;
                float f4 = mtfVar.i1;
                mtfVar.b1 = (-f2) / f4;
                mtfVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((mtfVar.g1 == motionEvent.getPointerId(0) && mtfVar.h1 == motionEvent.getPointerId(1)) || (mtfVar.g1 == motionEvent.getPointerId(1) && mtfVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            mtfVar.e();
        }
        mtfVar.s.invalidate();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.a = motionEvent.getX();
            this.b = motionEvent.getY();
            this.c = true;
            this.d = System.currentTimeMillis();
        } else if (action != 1) {
            if (action == 3) {
                this.c = false;
            }
        } else if (this.c) {
            float x4 = motionEvent.getX() - this.a;
            float y4 = motionEvent.getY() - this.b;
            long currentTimeMillis = System.currentTimeMillis();
            float f5 = (y4 * y4) + (x4 * x4);
            float f6 = mtfVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - mtfVar.N0 > 300) {
                mtfVar.N0 = System.currentTimeMillis();
                if (mtfVar.F0) {
                    mtfVar.c(false);
                } else if (mtfVar.C0) {
                    mtfVar.r(!mtfVar.A0);
                    mtfVar.t0 = mtfVar.s0;
                    if (!mtfVar.A0 && (xvfVar = mtfVar.Q0) != null && xvfVar.c0) {
                        xvfVar.f(true);
                    }
                    mtfVar.y();
                }
            }
            this.c = false;
        }
        return mtfVar.k1 || this.c;
    }
}
