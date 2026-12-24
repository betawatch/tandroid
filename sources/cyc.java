// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class cyc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ hyc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cyc(hyc hycVar, Activity activity) {
        super(activity);
        this.e = hycVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hyc hycVar = this.e;
        if (view == hycVar.w) {
            if (hycVar.n0 || hycVar.m0) {
                return false;
            }
        } else if (view != hycVar.d0) {
            if (view == hycVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (hycVar.g1 || hycVar.i1 != null) {
            canvas.save();
            float f = hycVar.f1;
            canvas.scale(f, f, hycVar.b1, hycVar.c1);
            canvas.translate(hycVar.Y0, hycVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        hyc hycVar = this.e;
        rxc rxcVar = hycVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            hycVar.E.b(false, false);
            hycVar.w.a();
            bm.r(rxcVar);
            if (hycVar.p0 == 3) {
                bm.h3(rxcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t0d t0dVar;
        hyc hycVar = this.e;
        rxc rxcVar = hycVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            hycVar.E.b(false, false);
            hycVar.w.a();
            bm.r(rxcVar);
            if (hycVar.p0 == 3) {
                bm.h3(rxcVar, 10000L);
            }
        }
        if (!hycVar.h1 && !hycVar.a1 && !hycVar.g1 && motionEvent.getActionMasked() != 0) {
            hycVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            hycVar.h1 = false;
            hycVar.a1 = false;
            hycVar.g1 = false;
        }
        c0d c0dVar = hycVar.m0 ? hycVar.d0 : hycVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(c0dVar.getX(), c0dVar.getY(), c0dVar.getX() + c0dVar.getMeasuredWidth(), c0dVar.getY() + c0dVar.getMeasuredHeight());
                rectF.inset(((c0dVar.getMeasuredHeight() * c0dVar.U) - c0dVar.getMeasuredHeight()) / 2.0f, ((c0dVar.getMeasuredWidth() * c0dVar.U) - c0dVar.getMeasuredWidth()) / 2.0f);
                boolean z = jg5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, c0dVar.getMeasuredWidth() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, c0dVar.getMeasuredHeight() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                hycVar.h1 = contains;
                if (!contains) {
                    hycVar.e();
                }
            }
            if (hycVar.h1 && !hycVar.a1 && motionEvent.getPointerCount() == 2) {
                hycVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                hycVar.b1 = x;
                hycVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                hycVar.c1 = y;
                hycVar.W0 = y;
                hycVar.f1 = 1.0f;
                hycVar.d1 = motionEvent.getPointerId(0);
                hycVar.e1 = motionEvent.getPointerId(1);
                hycVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && hycVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (hycVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (hycVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                hycVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / hycVar.X0;
                hycVar.f1 = hypot;
                if (hypot > 1.005f && !hycVar.g1) {
                    hycVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    hycVar.b1 = x2;
                    hycVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    hycVar.c1 = y2;
                    hycVar.W0 = y2;
                    hycVar.f1 = 1.0f;
                    hycVar.Y0 = 0.0f;
                    hycVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    hycVar.g1 = true;
                    hycVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = hycVar.V0 - x3;
                float f3 = hycVar.W0 - y3;
                float f4 = hycVar.f1;
                hycVar.Y0 = (-f2) / f4;
                hycVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((hycVar.d1 == motionEvent.getPointerId(0) && hycVar.e1 == motionEvent.getPointerId(1)) || (hycVar.d1 == motionEvent.getPointerId(1) && hycVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            hycVar.e();
        }
        hycVar.s.invalidate();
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
            float f6 = hycVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - hycVar.K0 > 300) {
                hycVar.K0 = System.currentTimeMillis();
                if (hycVar.C0) {
                    hycVar.c(false);
                } else if (hycVar.z0) {
                    hycVar.r(!hycVar.x0);
                    hycVar.q0 = hycVar.p0;
                    if (!hycVar.x0 && (t0dVar = hycVar.N0) != null && t0dVar.W) {
                        t0dVar.f(true);
                    }
                    hycVar.y();
                }
            }
            this.c = false;
        }
        return hycVar.h1 || this.c;
    }
}
