// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class qpc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ vpc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qpc(vpc vpcVar, Activity activity) {
        super(activity);
        this.e = vpcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        vpc vpcVar = this.e;
        if (view == vpcVar.w) {
            if (vpcVar.n0 || vpcVar.m0) {
                return false;
            }
        } else if (view != vpcVar.d0) {
            if (view == vpcVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (vpcVar.g1 || vpcVar.i1 != null) {
            canvas.save();
            float f = vpcVar.f1;
            canvas.scale(f, f, vpcVar.b1, vpcVar.c1);
            canvas.translate(vpcVar.Y0, vpcVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        vpc vpcVar = this.e;
        fpc fpcVar = vpcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vpcVar.E.b(false, false);
            vpcVar.w.a();
            gl.r(fpcVar);
            if (vpcVar.p0 == 3) {
                gl.e3(fpcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        fsc fscVar;
        vpc vpcVar = this.e;
        fpc fpcVar = vpcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            vpcVar.E.b(false, false);
            vpcVar.w.a();
            gl.r(fpcVar);
            if (vpcVar.p0 == 3) {
                gl.e3(fpcVar, 10000L);
            }
        }
        if (!vpcVar.h1 && !vpcVar.a1 && !vpcVar.g1 && motionEvent.getActionMasked() != 0) {
            vpcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            vpcVar.h1 = false;
            vpcVar.a1 = false;
            vpcVar.g1 = false;
        }
        prc prcVar = vpcVar.m0 ? vpcVar.d0 : vpcVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = gl.P;
                rectF.set(prcVar.getX(), prcVar.getY(), prcVar.getX() + prcVar.getMeasuredWidth(), prcVar.getY() + prcVar.getMeasuredHeight());
                rectF.inset(((prcVar.getMeasuredHeight() * prcVar.U) - prcVar.getMeasuredHeight()) / 2.0f, ((prcVar.getMeasuredWidth() * prcVar.U) - prcVar.getMeasuredWidth()) / 2.0f);
                boolean z = jc5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, prcVar.getMeasuredWidth() - gl.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, prcVar.getMeasuredHeight() - gl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                vpcVar.h1 = contains;
                if (!contains) {
                    vpcVar.e();
                }
            }
            if (vpcVar.h1 && !vpcVar.a1 && motionEvent.getPointerCount() == 2) {
                vpcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                vpcVar.b1 = x;
                vpcVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                vpcVar.c1 = y;
                vpcVar.W0 = y;
                vpcVar.f1 = 1.0f;
                vpcVar.d1 = motionEvent.getPointerId(0);
                vpcVar.e1 = motionEvent.getPointerId(1);
                vpcVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && vpcVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (vpcVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (vpcVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                vpcVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / vpcVar.X0;
                vpcVar.f1 = hypot;
                if (hypot > 1.005f && !vpcVar.g1) {
                    vpcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    vpcVar.b1 = x2;
                    vpcVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    vpcVar.c1 = y2;
                    vpcVar.W0 = y2;
                    vpcVar.f1 = 1.0f;
                    vpcVar.Y0 = 0.0f;
                    vpcVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    vpcVar.g1 = true;
                    vpcVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = vpcVar.V0 - x3;
                float f3 = vpcVar.W0 - y3;
                float f4 = vpcVar.f1;
                vpcVar.Y0 = (-f2) / f4;
                vpcVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((vpcVar.d1 == motionEvent.getPointerId(0) && vpcVar.e1 == motionEvent.getPointerId(1)) || (vpcVar.d1 == motionEvent.getPointerId(1) && vpcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            vpcVar.e();
        }
        vpcVar.s.invalidate();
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
            float f6 = vpcVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - vpcVar.K0 > 300) {
                vpcVar.K0 = System.currentTimeMillis();
                if (vpcVar.C0) {
                    vpcVar.c(false);
                } else if (vpcVar.z0) {
                    vpcVar.r(!vpcVar.x0);
                    vpcVar.q0 = vpcVar.p0;
                    if (!vpcVar.x0 && (fscVar = vpcVar.N0) != null && fscVar.W) {
                        fscVar.f(true);
                    }
                    vpcVar.y();
                }
            }
            this.c = false;
        }
        return vpcVar.h1 || this.c;
    }
}
