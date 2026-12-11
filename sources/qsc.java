// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qsc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ vsc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qsc(vsc vscVar, Activity activity) {
        super(activity);
        this.e = vscVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vsc vscVar = this.e;
        if (view == vscVar.w) {
            if (vscVar.n0 || vscVar.m0) {
                return false;
            }
        } else if (view != vscVar.d0) {
            if (view == vscVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (vscVar.g1 || vscVar.i1 != null) {
            canvas.save();
            float f = vscVar.f1;
            canvas.scale(f, f, vscVar.b1, vscVar.c1);
            canvas.translate(vscVar.Y0, vscVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vsc vscVar = this.e;
        gsc gscVar = vscVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vscVar.E.b(false, false);
            vscVar.w.a();
            am.r(gscVar);
            if (vscVar.p0 == 3) {
                am.g3(gscVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fvc fvcVar;
        vsc vscVar = this.e;
        gsc gscVar = vscVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vscVar.E.b(false, false);
            vscVar.w.a();
            am.r(gscVar);
            if (vscVar.p0 == 3) {
                am.g3(gscVar, 10000L);
            }
        }
        if (!vscVar.h1 && !vscVar.a1 && !vscVar.g1 && motionEvent.getActionMasked() != 0) {
            vscVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            vscVar.h1 = false;
            vscVar.a1 = false;
            vscVar.g1 = false;
        }
        puc pucVar = vscVar.m0 ? vscVar.d0 : vscVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = am.P;
                rectF.set(pucVar.getX(), pucVar.getY(), pucVar.getX() + pucVar.getMeasuredWidth(), pucVar.getY() + pucVar.getMeasuredHeight());
                rectF.inset(((pucVar.getMeasuredHeight() * pucVar.U) - pucVar.getMeasuredHeight()) / 2.0f, ((pucVar.getMeasuredWidth() * pucVar.U) - pucVar.getMeasuredWidth()) / 2.0f);
                boolean z = xe5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, pucVar.getMeasuredWidth() - am.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, pucVar.getMeasuredHeight() - am.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                vscVar.h1 = contains;
                if (!contains) {
                    vscVar.e();
                }
            }
            if (vscVar.h1 && !vscVar.a1 && motionEvent.getPointerCount() == 2) {
                vscVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                vscVar.b1 = x;
                vscVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                vscVar.c1 = y;
                vscVar.W0 = y;
                vscVar.f1 = 1.0f;
                vscVar.d1 = motionEvent.getPointerId(0);
                vscVar.e1 = motionEvent.getPointerId(1);
                vscVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && vscVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (vscVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (vscVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                vscVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / vscVar.X0;
                vscVar.f1 = hypot;
                if (hypot > 1.005f && !vscVar.g1) {
                    vscVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    vscVar.b1 = x2;
                    vscVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    vscVar.c1 = y2;
                    vscVar.W0 = y2;
                    vscVar.f1 = 1.0f;
                    vscVar.Y0 = 0.0f;
                    vscVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    vscVar.g1 = true;
                    vscVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = vscVar.V0 - x3;
                float f3 = vscVar.W0 - y3;
                float f4 = vscVar.f1;
                vscVar.Y0 = (-f2) / f4;
                vscVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((vscVar.d1 == motionEvent.getPointerId(0) && vscVar.e1 == motionEvent.getPointerId(1)) || (vscVar.d1 == motionEvent.getPointerId(1) && vscVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            vscVar.e();
        }
        vscVar.s.invalidate();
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
            float f6 = vscVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - vscVar.K0 > 300) {
                vscVar.K0 = System.currentTimeMillis();
                if (vscVar.C0) {
                    vscVar.c(false);
                } else if (vscVar.z0) {
                    vscVar.r(!vscVar.x0);
                    vscVar.q0 = vscVar.p0;
                    if (!vscVar.x0 && (fvcVar = vscVar.N0) != null && fvcVar.W) {
                        fvcVar.f(true);
                    }
                    vscVar.y();
                }
            }
            this.c = false;
        }
        return vscVar.h1 || this.c;
    }
}
