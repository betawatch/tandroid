// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class glf extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ jlf e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public glf(jlf jlfVar, Activity activity) {
        super(activity);
        this.e = jlfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jlf jlfVar = this.e;
        if (view == jlfVar.w) {
            if (jlfVar.q0 || jlfVar.p0) {
                return false;
            }
        } else if (view != jlfVar.g0) {
            if (view == jlfVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (jlfVar.j1 || jlfVar.l1 != null) {
            canvas.save();
            float f = jlfVar.i1;
            canvas.scale(f, f, jlfVar.e1, jlfVar.f1);
            canvas.translate(jlfVar.b1, jlfVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        jlf jlfVar = this.e;
        vkf vkfVar = jlfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            jlfVar.H.b(false, false);
            jlfVar.w.a();
            nm.r(vkfVar);
            if (jlfVar.s0 == 3) {
                nm.i3(vkfVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        unf unfVar;
        jlf jlfVar = this.e;
        vkf vkfVar = jlfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            jlfVar.H.b(false, false);
            jlfVar.w.a();
            nm.r(vkfVar);
            if (jlfVar.s0 == 3) {
                nm.i3(vkfVar, 10000L);
            }
        }
        if (!jlfVar.k1 && !jlfVar.d1 && !jlfVar.j1 && motionEvent.getActionMasked() != 0) {
            jlfVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            jlfVar.k1 = false;
            jlfVar.d1 = false;
            jlfVar.j1 = false;
        }
        enf enfVar = jlfVar.p0 ? jlfVar.g0 : jlfVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = nm.P;
                rectF.set(enfVar.getX(), enfVar.getY(), enfVar.getX() + enfVar.getMeasuredWidth(), enfVar.getY() + enfVar.getMeasuredHeight());
                rectF.inset(((enfVar.getMeasuredHeight() * enfVar.a0) - enfVar.getMeasuredHeight()) / 2.0f, ((enfVar.getMeasuredWidth() * enfVar.a0) - enfVar.getMeasuredWidth()) / 2.0f);
                boolean z = og5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, enfVar.getMeasuredWidth() - nm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, enfVar.getMeasuredHeight() - nm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                jlfVar.k1 = contains;
                if (!contains) {
                    jlfVar.e();
                }
            }
            if (jlfVar.k1 && !jlfVar.d1 && motionEvent.getPointerCount() == 2) {
                jlfVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                jlfVar.e1 = x;
                jlfVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                jlfVar.f1 = y;
                jlfVar.Z0 = y;
                jlfVar.i1 = 1.0f;
                jlfVar.g1 = motionEvent.getPointerId(0);
                jlfVar.h1 = motionEvent.getPointerId(1);
                jlfVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && jlfVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (jlfVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (jlfVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                jlfVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / jlfVar.a1;
                jlfVar.i1 = hypot;
                if (hypot > 1.005f && !jlfVar.j1) {
                    jlfVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    jlfVar.e1 = x2;
                    jlfVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    jlfVar.f1 = y2;
                    jlfVar.Z0 = y2;
                    jlfVar.i1 = 1.0f;
                    jlfVar.b1 = 0.0f;
                    jlfVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    jlfVar.j1 = true;
                    jlfVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = jlfVar.Y0 - x3;
                float f3 = jlfVar.Z0 - y3;
                float f4 = jlfVar.i1;
                jlfVar.b1 = (-f2) / f4;
                jlfVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((jlfVar.g1 == motionEvent.getPointerId(0) && jlfVar.h1 == motionEvent.getPointerId(1)) || (jlfVar.g1 == motionEvent.getPointerId(1) && jlfVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            jlfVar.e();
        }
        jlfVar.s.invalidate();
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
            float f6 = jlfVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - jlfVar.N0 > 300) {
                jlfVar.N0 = System.currentTimeMillis();
                if (jlfVar.F0) {
                    jlfVar.c(false);
                } else if (jlfVar.C0) {
                    jlfVar.r(!jlfVar.A0);
                    jlfVar.t0 = jlfVar.s0;
                    if (!jlfVar.A0 && (unfVar = jlfVar.Q0) != null && unfVar.c0) {
                        unfVar.f(true);
                    }
                    jlfVar.y();
                }
            }
            this.c = false;
        }
        return jlfVar.k1 || this.c;
    }
}
