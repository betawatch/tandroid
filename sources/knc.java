// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class knc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ pnc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public knc(pnc pncVar, Activity activity) {
        super(activity);
        this.e = pncVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        pnc pncVar = this.e;
        if (view == pncVar.w) {
            if (pncVar.n0 || pncVar.m0) {
                return false;
            }
        } else if (view != pncVar.d0) {
            if (view == pncVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (pncVar.g1 || pncVar.i1 != null) {
            canvas.save();
            float f = pncVar.f1;
            canvas.scale(f, f, pncVar.b1, pncVar.c1);
            canvas.translate(pncVar.Y0, pncVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        pnc pncVar = this.e;
        anc ancVar = pncVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pncVar.E.b(false, false);
            pncVar.w.a();
            hm.r(ancVar);
            if (pncVar.p0 == 3) {
                hm.d3(ancVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        aqc aqcVar;
        pnc pncVar = this.e;
        anc ancVar = pncVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            pncVar.E.b(false, false);
            pncVar.w.a();
            hm.r(ancVar);
            if (pncVar.p0 == 3) {
                hm.d3(ancVar, 10000L);
            }
        }
        if (!pncVar.h1 && !pncVar.a1 && !pncVar.g1 && motionEvent.getActionMasked() != 0) {
            pncVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            pncVar.h1 = false;
            pncVar.a1 = false;
            pncVar.g1 = false;
        }
        kpc kpcVar = pncVar.m0 ? pncVar.d0 : pncVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = hm.P;
                rectF.set(kpcVar.getX(), kpcVar.getY(), kpcVar.getX() + kpcVar.getMeasuredWidth(), kpcVar.getY() + kpcVar.getMeasuredHeight());
                rectF.inset(((kpcVar.getMeasuredHeight() * kpcVar.U) - kpcVar.getMeasuredHeight()) / 2.0f, ((kpcVar.getMeasuredWidth() * kpcVar.U) - kpcVar.getMeasuredWidth()) / 2.0f);
                boolean z = db5.u5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, kpcVar.getMeasuredWidth() - hm.L(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, kpcVar.getMeasuredHeight() - hm.L(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                pncVar.h1 = contains;
                if (!contains) {
                    pncVar.e();
                }
            }
            if (pncVar.h1 && !pncVar.a1 && motionEvent.getPointerCount() == 2) {
                pncVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                pncVar.b1 = x;
                pncVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                pncVar.c1 = y;
                pncVar.W0 = y;
                pncVar.f1 = 1.0f;
                pncVar.d1 = motionEvent.getPointerId(0);
                pncVar.e1 = motionEvent.getPointerId(1);
                pncVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && pncVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (pncVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (pncVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                pncVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / pncVar.X0;
                pncVar.f1 = hypot;
                if (hypot > 1.005f && !pncVar.g1) {
                    pncVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    pncVar.b1 = x2;
                    pncVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    pncVar.c1 = y2;
                    pncVar.W0 = y2;
                    pncVar.f1 = 1.0f;
                    pncVar.Y0 = 0.0f;
                    pncVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    pncVar.g1 = true;
                    pncVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = pncVar.V0 - x3;
                float f3 = pncVar.W0 - y3;
                float f4 = pncVar.f1;
                pncVar.Y0 = (-f2) / f4;
                pncVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((pncVar.d1 == motionEvent.getPointerId(0) && pncVar.e1 == motionEvent.getPointerId(1)) || (pncVar.d1 == motionEvent.getPointerId(1) && pncVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            pncVar.e();
        }
        pncVar.s.invalidate();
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
            float f6 = pncVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - pncVar.K0 > 300) {
                pncVar.K0 = System.currentTimeMillis();
                if (pncVar.C0) {
                    pncVar.c(false);
                } else if (pncVar.z0) {
                    pncVar.r(!pncVar.x0);
                    pncVar.q0 = pncVar.p0;
                    if (!pncVar.x0 && (aqcVar = pncVar.N0) != null && aqcVar.W) {
                        aqcVar.f(true);
                    }
                    pncVar.y();
                }
            }
            this.c = false;
        }
        return pncVar.h1 || this.c;
    }
}
