// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kqc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ pqc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kqc(pqc pqcVar, Activity activity) {
        super(activity);
        this.e = pqcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pqc pqcVar = this.e;
        if (view == pqcVar.w) {
            if (pqcVar.n0 || pqcVar.m0) {
                return false;
            }
        } else if (view != pqcVar.d0) {
            if (view == pqcVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (pqcVar.g1 || pqcVar.i1 != null) {
            canvas.save();
            float f = pqcVar.f1;
            canvas.scale(f, f, pqcVar.b1, pqcVar.c1);
            canvas.translate(pqcVar.Y0, pqcVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pqc pqcVar = this.e;
        zpc zpcVar = pqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pqcVar.E.b(false, false);
            pqcVar.w.a();
            ol.r(zpcVar);
            if (pqcVar.p0 == 3) {
                ol.e3(zpcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zsc zscVar;
        pqc pqcVar = this.e;
        zpc zpcVar = pqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pqcVar.E.b(false, false);
            pqcVar.w.a();
            ol.r(zpcVar);
            if (pqcVar.p0 == 3) {
                ol.e3(zpcVar, 10000L);
            }
        }
        if (!pqcVar.h1 && !pqcVar.a1 && !pqcVar.g1 && motionEvent.getActionMasked() != 0) {
            pqcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            pqcVar.h1 = false;
            pqcVar.a1 = false;
            pqcVar.g1 = false;
        }
        jsc jscVar = pqcVar.m0 ? pqcVar.d0 : pqcVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = ol.P;
                rectF.set(jscVar.getX(), jscVar.getY(), jscVar.getX() + jscVar.getMeasuredWidth(), jscVar.getY() + jscVar.getMeasuredHeight());
                rectF.inset(((jscVar.getMeasuredHeight() * jscVar.U) - jscVar.getMeasuredHeight()) / 2.0f, ((jscVar.getMeasuredWidth() * jscVar.U) - jscVar.getMeasuredWidth()) / 2.0f);
                boolean z = dd5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, jscVar.getMeasuredWidth() - ol.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, jscVar.getMeasuredHeight() - ol.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                pqcVar.h1 = contains;
                if (!contains) {
                    pqcVar.e();
                }
            }
            if (pqcVar.h1 && !pqcVar.a1 && motionEvent.getPointerCount() == 2) {
                pqcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pqcVar.b1 = x;
                pqcVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                pqcVar.c1 = y;
                pqcVar.W0 = y;
                pqcVar.f1 = 1.0f;
                pqcVar.d1 = motionEvent.getPointerId(0);
                pqcVar.e1 = motionEvent.getPointerId(1);
                pqcVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && pqcVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (pqcVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (pqcVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                pqcVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / pqcVar.X0;
                pqcVar.f1 = hypot;
                if (hypot > 1.005f && !pqcVar.g1) {
                    pqcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    pqcVar.b1 = x2;
                    pqcVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    pqcVar.c1 = y2;
                    pqcVar.W0 = y2;
                    pqcVar.f1 = 1.0f;
                    pqcVar.Y0 = 0.0f;
                    pqcVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    pqcVar.g1 = true;
                    pqcVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = pqcVar.V0 - x3;
                float f3 = pqcVar.W0 - y3;
                float f4 = pqcVar.f1;
                pqcVar.Y0 = (-f2) / f4;
                pqcVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((pqcVar.d1 == motionEvent.getPointerId(0) && pqcVar.e1 == motionEvent.getPointerId(1)) || (pqcVar.d1 == motionEvent.getPointerId(1) && pqcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            pqcVar.e();
        }
        pqcVar.s.invalidate();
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
            float f6 = pqcVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - pqcVar.K0 > 300) {
                pqcVar.K0 = System.currentTimeMillis();
                if (pqcVar.C0) {
                    pqcVar.c(false);
                } else if (pqcVar.z0) {
                    pqcVar.r(!pqcVar.x0);
                    pqcVar.q0 = pqcVar.p0;
                    if (!pqcVar.x0 && (zscVar = pqcVar.N0) != null && zscVar.W) {
                        zscVar.f(true);
                    }
                    pqcVar.y();
                }
            }
            this.c = false;
        }
        return pqcVar.h1 || this.c;
    }
}
