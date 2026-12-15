// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class juc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ ouc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public juc(ouc oucVar, Activity activity) {
        super(activity);
        this.e = oucVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ouc oucVar = this.e;
        if (view == oucVar.w) {
            if (oucVar.n0 || oucVar.m0) {
                return false;
            }
        } else if (view != oucVar.d0) {
            if (view == oucVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (oucVar.g1 || oucVar.i1 != null) {
            canvas.save();
            float f = oucVar.f1;
            canvas.scale(f, f, oucVar.b1, oucVar.c1);
            canvas.translate(oucVar.Y0, oucVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ouc oucVar = this.e;
        ztc ztcVar = oucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            oucVar.E.b(false, false);
            oucVar.w.a();
            bm.r(ztcVar);
            if (oucVar.p0 == 3) {
                bm.g3(ztcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zwc zwcVar;
        ouc oucVar = this.e;
        ztc ztcVar = oucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            oucVar.E.b(false, false);
            oucVar.w.a();
            bm.r(ztcVar);
            if (oucVar.p0 == 3) {
                bm.g3(ztcVar, 10000L);
            }
        }
        if (!oucVar.h1 && !oucVar.a1 && !oucVar.g1 && motionEvent.getActionMasked() != 0) {
            oucVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            oucVar.h1 = false;
            oucVar.a1 = false;
            oucVar.g1 = false;
        }
        iwc iwcVar = oucVar.m0 ? oucVar.d0 : oucVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(iwcVar.getX(), iwcVar.getY(), iwcVar.getX() + iwcVar.getMeasuredWidth(), iwcVar.getY() + iwcVar.getMeasuredHeight());
                rectF.inset(((iwcVar.getMeasuredHeight() * iwcVar.U) - iwcVar.getMeasuredHeight()) / 2.0f, ((iwcVar.getMeasuredWidth() * iwcVar.U) - iwcVar.getMeasuredWidth()) / 2.0f);
                boolean z = sf5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, iwcVar.getMeasuredWidth() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, iwcVar.getMeasuredHeight() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                oucVar.h1 = contains;
                if (!contains) {
                    oucVar.e();
                }
            }
            if (oucVar.h1 && !oucVar.a1 && motionEvent.getPointerCount() == 2) {
                oucVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                oucVar.b1 = x;
                oucVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                oucVar.c1 = y;
                oucVar.W0 = y;
                oucVar.f1 = 1.0f;
                oucVar.d1 = motionEvent.getPointerId(0);
                oucVar.e1 = motionEvent.getPointerId(1);
                oucVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && oucVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (oucVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (oucVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                oucVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / oucVar.X0;
                oucVar.f1 = hypot;
                if (hypot > 1.005f && !oucVar.g1) {
                    oucVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    oucVar.b1 = x2;
                    oucVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    oucVar.c1 = y2;
                    oucVar.W0 = y2;
                    oucVar.f1 = 1.0f;
                    oucVar.Y0 = 0.0f;
                    oucVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    oucVar.g1 = true;
                    oucVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = oucVar.V0 - x3;
                float f3 = oucVar.W0 - y3;
                float f4 = oucVar.f1;
                oucVar.Y0 = (-f2) / f4;
                oucVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((oucVar.d1 == motionEvent.getPointerId(0) && oucVar.e1 == motionEvent.getPointerId(1)) || (oucVar.d1 == motionEvent.getPointerId(1) && oucVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            oucVar.e();
        }
        oucVar.s.invalidate();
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
            float f6 = oucVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - oucVar.K0 > 300) {
                oucVar.K0 = System.currentTimeMillis();
                if (oucVar.C0) {
                    oucVar.c(false);
                } else if (oucVar.z0) {
                    oucVar.r(!oucVar.x0);
                    oucVar.q0 = oucVar.p0;
                    if (!oucVar.x0 && (zwcVar = oucVar.N0) != null && zwcVar.W) {
                        zwcVar.f(true);
                    }
                    oucVar.y();
                }
            }
            this.c = false;
        }
        return oucVar.h1 || this.c;
    }
}
