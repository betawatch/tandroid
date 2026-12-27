// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class epe extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ jpe e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public epe(jpe jpeVar, Activity activity) {
        super(activity);
        this.e = jpeVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jpe jpeVar = this.e;
        if (view == jpeVar.w) {
            if (jpeVar.q0 || jpeVar.p0) {
                return false;
            }
        } else if (view != jpeVar.g0) {
            if (view == jpeVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (jpeVar.j1 || jpeVar.l1 != null) {
            canvas.save();
            float f = jpeVar.i1;
            canvas.scale(f, f, jpeVar.e1, jpeVar.f1);
            canvas.translate(jpeVar.b1, jpeVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jpe jpeVar = this.e;
        uoe uoeVar = jpeVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            jpeVar.H.b(false, false);
            jpeVar.w.a();
            an.r(uoeVar);
            if (jpeVar.s0 == 3) {
                an.i3(uoeVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yre yreVar;
        jpe jpeVar = this.e;
        uoe uoeVar = jpeVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            jpeVar.H.b(false, false);
            jpeVar.w.a();
            an.r(uoeVar);
            if (jpeVar.s0 == 3) {
                an.i3(uoeVar, 10000L);
            }
        }
        if (!jpeVar.k1 && !jpeVar.d1 && !jpeVar.j1 && motionEvent.getActionMasked() != 0) {
            jpeVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            jpeVar.k1 = false;
            jpeVar.d1 = false;
            jpeVar.j1 = false;
        }
        ire ireVar = jpeVar.p0 ? jpeVar.g0 : jpeVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = an.P;
                rectF.set(ireVar.getX(), ireVar.getY(), ireVar.getX() + ireVar.getMeasuredWidth(), ireVar.getY() + ireVar.getMeasuredHeight());
                rectF.inset(((ireVar.getMeasuredHeight() * ireVar.a0) - ireVar.getMeasuredHeight()) / 2.0f, ((ireVar.getMeasuredWidth() * ireVar.a0) - ireVar.getMeasuredWidth()) / 2.0f);
                boolean z = nl5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, ireVar.getMeasuredWidth() - an.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, ireVar.getMeasuredHeight() - an.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                jpeVar.k1 = contains;
                if (!contains) {
                    jpeVar.e();
                }
            }
            if (jpeVar.k1 && !jpeVar.d1 && motionEvent.getPointerCount() == 2) {
                jpeVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                jpeVar.e1 = x;
                jpeVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                jpeVar.f1 = y;
                jpeVar.Z0 = y;
                jpeVar.i1 = 1.0f;
                jpeVar.g1 = motionEvent.getPointerId(0);
                jpeVar.h1 = motionEvent.getPointerId(1);
                jpeVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && jpeVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (jpeVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (jpeVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                jpeVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / jpeVar.a1;
                jpeVar.i1 = hypot;
                if (hypot > 1.005f && !jpeVar.j1) {
                    jpeVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    jpeVar.e1 = x2;
                    jpeVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    jpeVar.f1 = y2;
                    jpeVar.Z0 = y2;
                    jpeVar.i1 = 1.0f;
                    jpeVar.b1 = 0.0f;
                    jpeVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    jpeVar.j1 = true;
                    jpeVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = jpeVar.Y0 - x3;
                float f3 = jpeVar.Z0 - y3;
                float f4 = jpeVar.i1;
                jpeVar.b1 = (-f2) / f4;
                jpeVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((jpeVar.g1 == motionEvent.getPointerId(0) && jpeVar.h1 == motionEvent.getPointerId(1)) || (jpeVar.g1 == motionEvent.getPointerId(1) && jpeVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            jpeVar.e();
        }
        jpeVar.s.invalidate();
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
            float f6 = jpeVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - jpeVar.N0 > 300) {
                jpeVar.N0 = System.currentTimeMillis();
                if (jpeVar.F0) {
                    jpeVar.c(false);
                } else if (jpeVar.C0) {
                    jpeVar.r(!jpeVar.A0);
                    jpeVar.t0 = jpeVar.s0;
                    if (!jpeVar.A0 && (yreVar = jpeVar.Q0) != null && yreVar.c0) {
                        yreVar.f(true);
                    }
                    jpeVar.y();
                }
            }
            this.c = false;
        }
        return jpeVar.k1 || this.c;
    }
}
