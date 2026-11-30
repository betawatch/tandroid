// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ioc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ noc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ioc(noc nocVar, Activity activity) {
        super(activity);
        this.e = nocVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        noc nocVar = this.e;
        if (view == nocVar.w) {
            if (nocVar.n0 || nocVar.m0) {
                return false;
            }
        } else if (view != nocVar.d0) {
            if (view == nocVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (nocVar.g1 || nocVar.i1 != null) {
            canvas.save();
            float f = nocVar.f1;
            canvas.scale(f, f, nocVar.b1, nocVar.c1);
            canvas.translate(nocVar.Y0, nocVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        noc nocVar = this.e;
        ync yncVar = nocVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            nocVar.E.b(false, false);
            nocVar.w.a();
            hl.r(yncVar);
            if (nocVar.p0 == 3) {
                hl.e3(yncVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        arc arcVar;
        noc nocVar = this.e;
        ync yncVar = nocVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            nocVar.E.b(false, false);
            nocVar.w.a();
            hl.r(yncVar);
            if (nocVar.p0 == 3) {
                hl.e3(yncVar, 10000L);
            }
        }
        if (!nocVar.h1 && !nocVar.a1 && !nocVar.g1 && motionEvent.getActionMasked() != 0) {
            nocVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            nocVar.h1 = false;
            nocVar.a1 = false;
            nocVar.g1 = false;
        }
        kqc kqcVar = nocVar.m0 ? nocVar.d0 : nocVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = hl.P;
                rectF.set(kqcVar.getX(), kqcVar.getY(), kqcVar.getX() + kqcVar.getMeasuredWidth(), kqcVar.getY() + kqcVar.getMeasuredHeight());
                rectF.inset(((kqcVar.getMeasuredHeight() * kqcVar.U) - kqcVar.getMeasuredHeight()) / 2.0f, ((kqcVar.getMeasuredWidth() * kqcVar.U) - kqcVar.getMeasuredWidth()) / 2.0f);
                boolean z = lb5.u5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, kqcVar.getMeasuredWidth() - hl.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, kqcVar.getMeasuredHeight() - hl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                nocVar.h1 = contains;
                if (!contains) {
                    nocVar.e();
                }
            }
            if (nocVar.h1 && !nocVar.a1 && motionEvent.getPointerCount() == 2) {
                nocVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                nocVar.b1 = x;
                nocVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                nocVar.c1 = y;
                nocVar.W0 = y;
                nocVar.f1 = 1.0f;
                nocVar.d1 = motionEvent.getPointerId(0);
                nocVar.e1 = motionEvent.getPointerId(1);
                nocVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && nocVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (nocVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (nocVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                nocVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / nocVar.X0;
                nocVar.f1 = hypot;
                if (hypot > 1.005f && !nocVar.g1) {
                    nocVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    nocVar.b1 = x2;
                    nocVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    nocVar.c1 = y2;
                    nocVar.W0 = y2;
                    nocVar.f1 = 1.0f;
                    nocVar.Y0 = 0.0f;
                    nocVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    nocVar.g1 = true;
                    nocVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = nocVar.V0 - x3;
                float f3 = nocVar.W0 - y3;
                float f4 = nocVar.f1;
                nocVar.Y0 = (-f2) / f4;
                nocVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((nocVar.d1 == motionEvent.getPointerId(0) && nocVar.e1 == motionEvent.getPointerId(1)) || (nocVar.d1 == motionEvent.getPointerId(1) && nocVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            nocVar.e();
        }
        nocVar.s.invalidate();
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
            float f6 = nocVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - nocVar.K0 > 300) {
                nocVar.K0 = System.currentTimeMillis();
                if (nocVar.C0) {
                    nocVar.c(false);
                } else if (nocVar.z0) {
                    nocVar.r(!nocVar.x0);
                    nocVar.q0 = nocVar.p0;
                    if (!nocVar.x0 && (arcVar = nocVar.N0) != null && arcVar.W) {
                        arcVar.f(true);
                    }
                    nocVar.y();
                }
            }
            this.c = false;
        }
        return nocVar.h1 || this.c;
    }
}
