// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class c6d extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ h6d e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c6d(h6d h6dVar, Activity activity) {
        super(activity);
        this.e = h6dVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        h6d h6dVar = this.e;
        if (view == h6dVar.w) {
            if (h6dVar.q0 || h6dVar.p0) {
                return false;
            }
        } else if (view != h6dVar.g0) {
            if (view == h6dVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (h6dVar.j1 || h6dVar.l1 != null) {
            canvas.save();
            float f = h6dVar.i1;
            canvas.scale(f, f, h6dVar.e1, h6dVar.f1);
            canvas.translate(h6dVar.b1, h6dVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        h6d h6dVar = this.e;
        r5d r5dVar = h6dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            h6dVar.H.b(false, false);
            h6dVar.w.a();
            cn.r(r5dVar);
            if (h6dVar.s0 == 3) {
                cn.h3(r5dVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v8d v8dVar;
        h6d h6dVar = this.e;
        r5d r5dVar = h6dVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            h6dVar.H.b(false, false);
            h6dVar.w.a();
            cn.r(r5dVar);
            if (h6dVar.s0 == 3) {
                cn.h3(r5dVar, 10000L);
            }
        }
        if (!h6dVar.k1 && !h6dVar.d1 && !h6dVar.j1 && motionEvent.getActionMasked() != 0) {
            h6dVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            h6dVar.k1 = false;
            h6dVar.d1 = false;
            h6dVar.j1 = false;
        }
        f8d f8dVar = h6dVar.p0 ? h6dVar.g0 : h6dVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = cn.P;
                rectF.set(f8dVar.getX(), f8dVar.getY(), f8dVar.getX() + f8dVar.getMeasuredWidth(), f8dVar.getY() + f8dVar.getMeasuredHeight());
                rectF.inset(((f8dVar.getMeasuredHeight() * f8dVar.a0) - f8dVar.getMeasuredHeight()) / 2.0f, ((f8dVar.getMeasuredWidth() * f8dVar.a0) - f8dVar.getMeasuredWidth()) / 2.0f);
                boolean z = ul5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, f8dVar.getMeasuredWidth() - cn.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, f8dVar.getMeasuredHeight() - cn.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                h6dVar.k1 = contains;
                if (!contains) {
                    h6dVar.e();
                }
            }
            if (h6dVar.k1 && !h6dVar.d1 && motionEvent.getPointerCount() == 2) {
                h6dVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                h6dVar.e1 = x;
                h6dVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                h6dVar.f1 = y;
                h6dVar.Z0 = y;
                h6dVar.i1 = 1.0f;
                h6dVar.g1 = motionEvent.getPointerId(0);
                h6dVar.h1 = motionEvent.getPointerId(1);
                h6dVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && h6dVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (h6dVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (h6dVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                h6dVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / h6dVar.a1;
                h6dVar.i1 = hypot;
                if (hypot > 1.005f && !h6dVar.j1) {
                    h6dVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    h6dVar.e1 = x2;
                    h6dVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    h6dVar.f1 = y2;
                    h6dVar.Z0 = y2;
                    h6dVar.i1 = 1.0f;
                    h6dVar.b1 = 0.0f;
                    h6dVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    h6dVar.j1 = true;
                    h6dVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = h6dVar.Y0 - x3;
                float f3 = h6dVar.Z0 - y3;
                float f4 = h6dVar.i1;
                h6dVar.b1 = (-f2) / f4;
                h6dVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((h6dVar.g1 == motionEvent.getPointerId(0) && h6dVar.h1 == motionEvent.getPointerId(1)) || (h6dVar.g1 == motionEvent.getPointerId(1) && h6dVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            h6dVar.e();
        }
        h6dVar.s.invalidate();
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
            float f6 = h6dVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - h6dVar.N0 > 300) {
                h6dVar.N0 = System.currentTimeMillis();
                if (h6dVar.F0) {
                    h6dVar.c(false);
                } else if (h6dVar.C0) {
                    h6dVar.r(!h6dVar.A0);
                    h6dVar.t0 = h6dVar.s0;
                    if (!h6dVar.A0 && (v8dVar = h6dVar.Q0) != null && v8dVar.c0) {
                        v8dVar.f(true);
                    }
                    h6dVar.y();
                }
            }
            this.c = false;
        }
        return h6dVar.k1 || this.c;
    }
}
