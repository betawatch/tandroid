// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class d5d extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ i5d e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5d(i5d i5dVar, Activity activity) {
        super(activity);
        this.e = i5dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        i5d i5dVar = this.e;
        if (view == i5dVar.w) {
            if (i5dVar.q0 || i5dVar.p0) {
                return false;
            }
        } else if (view != i5dVar.g0) {
            if (view == i5dVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (i5dVar.j1 || i5dVar.l1 != null) {
            canvas.save();
            float f = i5dVar.i1;
            canvas.scale(f, f, i5dVar.e1, i5dVar.f1);
            canvas.translate(i5dVar.b1, i5dVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        i5d i5dVar = this.e;
        t4d t4dVar = i5dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            i5dVar.H.b(false, false);
            i5dVar.w.a();
            cm.r(t4dVar);
            if (i5dVar.s0 == 3) {
                cm.g3(t4dVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v7d v7dVar;
        i5d i5dVar = this.e;
        t4d t4dVar = i5dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            i5dVar.H.b(false, false);
            i5dVar.w.a();
            cm.r(t4dVar);
            if (i5dVar.s0 == 3) {
                cm.g3(t4dVar, 10000L);
            }
        }
        if (!i5dVar.k1 && !i5dVar.d1 && !i5dVar.j1 && motionEvent.getActionMasked() != 0) {
            i5dVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            i5dVar.k1 = false;
            i5dVar.d1 = false;
            i5dVar.j1 = false;
        }
        e7d e7dVar = i5dVar.p0 ? i5dVar.g0 : i5dVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = cm.P;
                rectF.set(e7dVar.getX(), e7dVar.getY(), e7dVar.getX() + e7dVar.getMeasuredWidth(), e7dVar.getY() + e7dVar.getMeasuredHeight());
                rectF.inset(((e7dVar.getMeasuredHeight() * e7dVar.a0) - e7dVar.getMeasuredHeight()) / 2.0f, ((e7dVar.getMeasuredWidth() * e7dVar.a0) - e7dVar.getMeasuredWidth()) / 2.0f);
                boolean z = rk5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, e7dVar.getMeasuredWidth() - cm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, e7dVar.getMeasuredHeight() - cm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                i5dVar.k1 = contains;
                if (!contains) {
                    i5dVar.e();
                }
            }
            if (i5dVar.k1 && !i5dVar.d1 && motionEvent.getPointerCount() == 2) {
                i5dVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                i5dVar.e1 = x;
                i5dVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                i5dVar.f1 = y;
                i5dVar.Z0 = y;
                i5dVar.i1 = 1.0f;
                i5dVar.g1 = motionEvent.getPointerId(0);
                i5dVar.h1 = motionEvent.getPointerId(1);
                i5dVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && i5dVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (i5dVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (i5dVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                i5dVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / i5dVar.a1;
                i5dVar.i1 = hypot;
                if (hypot > 1.005f && !i5dVar.j1) {
                    i5dVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    i5dVar.e1 = x2;
                    i5dVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    i5dVar.f1 = y2;
                    i5dVar.Z0 = y2;
                    i5dVar.i1 = 1.0f;
                    i5dVar.b1 = 0.0f;
                    i5dVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    i5dVar.j1 = true;
                    i5dVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = i5dVar.Y0 - x3;
                float f3 = i5dVar.Z0 - y3;
                float f4 = i5dVar.i1;
                i5dVar.b1 = (-f2) / f4;
                i5dVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((i5dVar.g1 == motionEvent.getPointerId(0) && i5dVar.h1 == motionEvent.getPointerId(1)) || (i5dVar.g1 == motionEvent.getPointerId(1) && i5dVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            i5dVar.e();
        }
        i5dVar.s.invalidate();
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
            float f6 = i5dVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - i5dVar.N0 > 300) {
                i5dVar.N0 = System.currentTimeMillis();
                if (i5dVar.F0) {
                    i5dVar.c(false);
                } else if (i5dVar.C0) {
                    i5dVar.r(!i5dVar.A0);
                    i5dVar.t0 = i5dVar.s0;
                    if (!i5dVar.A0 && (v7dVar = i5dVar.Q0) != null && v7dVar.c0) {
                        v7dVar.f(true);
                    }
                    i5dVar.y();
                }
            }
            this.c = false;
        }
        return i5dVar.k1 || this.c;
    }
}
