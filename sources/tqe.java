// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class tqe extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ yqe e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tqe(yqe yqeVar, Activity activity) {
        super(activity);
        this.e = yqeVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yqe yqeVar = this.e;
        if (view == yqeVar.w) {
            if (yqeVar.q0 || yqeVar.p0) {
                return false;
            }
        } else if (view != yqeVar.g0) {
            if (view == yqeVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (yqeVar.j1 || yqeVar.l1 != null) {
            canvas.save();
            float f = yqeVar.i1;
            canvas.scale(f, f, yqeVar.e1, yqeVar.f1);
            canvas.translate(yqeVar.b1, yqeVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yqe yqeVar = this.e;
        jqe jqeVar = yqeVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            yqeVar.H.b(false, false);
            yqeVar.w.a();
            an.r(jqeVar);
            if (yqeVar.s0 == 3) {
                an.i3(jqeVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        nte nteVar;
        yqe yqeVar = this.e;
        jqe jqeVar = yqeVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            yqeVar.H.b(false, false);
            yqeVar.w.a();
            an.r(jqeVar);
            if (yqeVar.s0 == 3) {
                an.i3(jqeVar, 10000L);
            }
        }
        if (!yqeVar.k1 && !yqeVar.d1 && !yqeVar.j1 && motionEvent.getActionMasked() != 0) {
            yqeVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            yqeVar.k1 = false;
            yqeVar.d1 = false;
            yqeVar.j1 = false;
        }
        xse xseVar = yqeVar.p0 ? yqeVar.g0 : yqeVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = an.P;
                rectF.set(xseVar.getX(), xseVar.getY(), xseVar.getX() + xseVar.getMeasuredWidth(), xseVar.getY() + xseVar.getMeasuredHeight());
                rectF.inset(((xseVar.getMeasuredHeight() * xseVar.a0) - xseVar.getMeasuredHeight()) / 2.0f, ((xseVar.getMeasuredWidth() * xseVar.a0) - xseVar.getMeasuredWidth()) / 2.0f);
                boolean z = pl5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, xseVar.getMeasuredWidth() - an.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, xseVar.getMeasuredHeight() - an.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                yqeVar.k1 = contains;
                if (!contains) {
                    yqeVar.e();
                }
            }
            if (yqeVar.k1 && !yqeVar.d1 && motionEvent.getPointerCount() == 2) {
                yqeVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                yqeVar.e1 = x;
                yqeVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                yqeVar.f1 = y;
                yqeVar.Z0 = y;
                yqeVar.i1 = 1.0f;
                yqeVar.g1 = motionEvent.getPointerId(0);
                yqeVar.h1 = motionEvent.getPointerId(1);
                yqeVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && yqeVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (yqeVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (yqeVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                yqeVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / yqeVar.a1;
                yqeVar.i1 = hypot;
                if (hypot > 1.005f && !yqeVar.j1) {
                    yqeVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    yqeVar.e1 = x2;
                    yqeVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    yqeVar.f1 = y2;
                    yqeVar.Z0 = y2;
                    yqeVar.i1 = 1.0f;
                    yqeVar.b1 = 0.0f;
                    yqeVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    yqeVar.j1 = true;
                    yqeVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = yqeVar.Y0 - x3;
                float f3 = yqeVar.Z0 - y3;
                float f4 = yqeVar.i1;
                yqeVar.b1 = (-f2) / f4;
                yqeVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((yqeVar.g1 == motionEvent.getPointerId(0) && yqeVar.h1 == motionEvent.getPointerId(1)) || (yqeVar.g1 == motionEvent.getPointerId(1) && yqeVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            yqeVar.e();
        }
        yqeVar.s.invalidate();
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
            float f6 = yqeVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - yqeVar.N0 > 300) {
                yqeVar.N0 = System.currentTimeMillis();
                if (yqeVar.F0) {
                    yqeVar.c(false);
                } else if (yqeVar.C0) {
                    yqeVar.r(!yqeVar.A0);
                    yqeVar.t0 = yqeVar.s0;
                    if (!yqeVar.A0 && (nteVar = yqeVar.Q0) != null && nteVar.c0) {
                        nteVar.f(true);
                    }
                    yqeVar.y();
                }
            }
            this.c = false;
        }
        return yqeVar.k1 || this.c;
    }
}
