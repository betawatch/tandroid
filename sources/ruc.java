// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ruc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ wuc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ruc(wuc wucVar, Activity activity) {
        super(activity);
        this.e = wucVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        wuc wucVar = this.e;
        if (view == wucVar.w) {
            if (wucVar.n0 || wucVar.m0) {
                return false;
            }
        } else if (view != wucVar.d0) {
            if (view == wucVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (wucVar.g1 || wucVar.i1 != null) {
            canvas.save();
            float f = wucVar.f1;
            canvas.scale(f, f, wucVar.b1, wucVar.c1);
            canvas.translate(wucVar.Y0, wucVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        wuc wucVar = this.e;
        huc hucVar = wucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            wucVar.E.b(false, false);
            wucVar.w.a();
            bm.r(hucVar);
            if (wucVar.p0 == 3) {
                bm.g3(hucVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        hxc hxcVar;
        wuc wucVar = this.e;
        huc hucVar = wucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            wucVar.E.b(false, false);
            wucVar.w.a();
            bm.r(hucVar);
            if (wucVar.p0 == 3) {
                bm.g3(hucVar, 10000L);
            }
        }
        if (!wucVar.h1 && !wucVar.a1 && !wucVar.g1 && motionEvent.getActionMasked() != 0) {
            wucVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            wucVar.h1 = false;
            wucVar.a1 = false;
            wucVar.g1 = false;
        }
        qwc qwcVar = wucVar.m0 ? wucVar.d0 : wucVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(qwcVar.getX(), qwcVar.getY(), qwcVar.getX() + qwcVar.getMeasuredWidth(), qwcVar.getY() + qwcVar.getMeasuredHeight());
                rectF.inset(((qwcVar.getMeasuredHeight() * qwcVar.U) - qwcVar.getMeasuredHeight()) / 2.0f, ((qwcVar.getMeasuredWidth() * qwcVar.U) - qwcVar.getMeasuredWidth()) / 2.0f);
                boolean z = uf5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, qwcVar.getMeasuredWidth() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, qwcVar.getMeasuredHeight() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                wucVar.h1 = contains;
                if (!contains) {
                    wucVar.e();
                }
            }
            if (wucVar.h1 && !wucVar.a1 && motionEvent.getPointerCount() == 2) {
                wucVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                wucVar.b1 = x;
                wucVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                wucVar.c1 = y;
                wucVar.W0 = y;
                wucVar.f1 = 1.0f;
                wucVar.d1 = motionEvent.getPointerId(0);
                wucVar.e1 = motionEvent.getPointerId(1);
                wucVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && wucVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (wucVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (wucVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                wucVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / wucVar.X0;
                wucVar.f1 = hypot;
                if (hypot > 1.005f && !wucVar.g1) {
                    wucVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    wucVar.b1 = x2;
                    wucVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    wucVar.c1 = y2;
                    wucVar.W0 = y2;
                    wucVar.f1 = 1.0f;
                    wucVar.Y0 = 0.0f;
                    wucVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    wucVar.g1 = true;
                    wucVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = wucVar.V0 - x3;
                float f3 = wucVar.W0 - y3;
                float f4 = wucVar.f1;
                wucVar.Y0 = (-f2) / f4;
                wucVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((wucVar.d1 == motionEvent.getPointerId(0) && wucVar.e1 == motionEvent.getPointerId(1)) || (wucVar.d1 == motionEvent.getPointerId(1) && wucVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            wucVar.e();
        }
        wucVar.s.invalidate();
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
            float f6 = wucVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - wucVar.K0 > 300) {
                wucVar.K0 = System.currentTimeMillis();
                if (wucVar.C0) {
                    wucVar.c(false);
                } else if (wucVar.z0) {
                    wucVar.r(!wucVar.x0);
                    wucVar.q0 = wucVar.p0;
                    if (!wucVar.x0 && (hxcVar = wucVar.N0) != null && hxcVar.W) {
                        hxcVar.f(true);
                    }
                    wucVar.y();
                }
            }
            this.c = false;
        }
        return wucVar.h1 || this.c;
    }
}
