// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ihf extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ lhf e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ihf(lhf lhfVar, Activity activity) {
        super(activity);
        this.e = lhfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        lhf lhfVar = this.e;
        if (view == lhfVar.w) {
            if (lhfVar.q0 || lhfVar.p0) {
                return false;
            }
        } else if (view != lhfVar.g0) {
            if (view == lhfVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (lhfVar.j1 || lhfVar.l1 != null) {
            canvas.save();
            float f = lhfVar.i1;
            canvas.scale(f, f, lhfVar.e1, lhfVar.f1);
            canvas.translate(lhfVar.b1, lhfVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        lhf lhfVar = this.e;
        xgf xgfVar = lhfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            lhfVar.H.b(false, false);
            lhfVar.w.a();
            nm.r(xgfVar);
            if (lhfVar.s0 == 3) {
                nm.i3(xgfVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        zjf zjfVar;
        lhf lhfVar = this.e;
        xgf xgfVar = lhfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            lhfVar.H.b(false, false);
            lhfVar.w.a();
            nm.r(xgfVar);
            if (lhfVar.s0 == 3) {
                nm.i3(xgfVar, 10000L);
            }
        }
        if (!lhfVar.k1 && !lhfVar.d1 && !lhfVar.j1 && motionEvent.getActionMasked() != 0) {
            lhfVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            lhfVar.k1 = false;
            lhfVar.d1 = false;
            lhfVar.j1 = false;
        }
        jjf jjfVar = lhfVar.p0 ? lhfVar.g0 : lhfVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = nm.P;
                rectF.set(jjfVar.getX(), jjfVar.getY(), jjfVar.getX() + jjfVar.getMeasuredWidth(), jjfVar.getY() + jjfVar.getMeasuredHeight());
                rectF.inset(((jjfVar.getMeasuredHeight() * jjfVar.a0) - jjfVar.getMeasuredHeight()) / 2.0f, ((jjfVar.getMeasuredWidth() * jjfVar.a0) - jjfVar.getMeasuredWidth()) / 2.0f);
                boolean z = mg5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, jjfVar.getMeasuredWidth() - nm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, jjfVar.getMeasuredHeight() - nm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                lhfVar.k1 = contains;
                if (!contains) {
                    lhfVar.e();
                }
            }
            if (lhfVar.k1 && !lhfVar.d1 && motionEvent.getPointerCount() == 2) {
                lhfVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                lhfVar.e1 = x;
                lhfVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                lhfVar.f1 = y;
                lhfVar.Z0 = y;
                lhfVar.i1 = 1.0f;
                lhfVar.g1 = motionEvent.getPointerId(0);
                lhfVar.h1 = motionEvent.getPointerId(1);
                lhfVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && lhfVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (lhfVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (lhfVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                lhfVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / lhfVar.a1;
                lhfVar.i1 = hypot;
                if (hypot > 1.005f && !lhfVar.j1) {
                    lhfVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    lhfVar.e1 = x2;
                    lhfVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    lhfVar.f1 = y2;
                    lhfVar.Z0 = y2;
                    lhfVar.i1 = 1.0f;
                    lhfVar.b1 = 0.0f;
                    lhfVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    lhfVar.j1 = true;
                    lhfVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = lhfVar.Y0 - x3;
                float f3 = lhfVar.Z0 - y3;
                float f4 = lhfVar.i1;
                lhfVar.b1 = (-f2) / f4;
                lhfVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((lhfVar.g1 == motionEvent.getPointerId(0) && lhfVar.h1 == motionEvent.getPointerId(1)) || (lhfVar.g1 == motionEvent.getPointerId(1) && lhfVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            lhfVar.e();
        }
        lhfVar.s.invalidate();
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
            float f6 = lhfVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - lhfVar.N0 > 300) {
                lhfVar.N0 = System.currentTimeMillis();
                if (lhfVar.F0) {
                    lhfVar.c(false);
                } else if (lhfVar.C0) {
                    lhfVar.r(!lhfVar.A0);
                    lhfVar.t0 = lhfVar.s0;
                    if (!lhfVar.A0 && (zjfVar = lhfVar.Q0) != null && zjfVar.c0) {
                        zjfVar.f(true);
                    }
                    lhfVar.y();
                }
            }
            this.c = false;
        }
        return lhfVar.k1 || this.c;
    }
}
