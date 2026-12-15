// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class tuc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ yuc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tuc(yuc yucVar, Activity activity) {
        super(activity);
        this.e = yucVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        yuc yucVar = this.e;
        if (view == yucVar.w) {
            if (yucVar.n0 || yucVar.m0) {
                return false;
            }
        } else if (view != yucVar.d0) {
            if (view == yucVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (yucVar.g1 || yucVar.i1 != null) {
            canvas.save();
            float f = yucVar.f1;
            canvas.scale(f, f, yucVar.b1, yucVar.c1);
            canvas.translate(yucVar.Y0, yucVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        yuc yucVar = this.e;
        juc jucVar = yucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            yucVar.E.b(false, false);
            yucVar.w.a();
            bm.r(jucVar);
            if (yucVar.p0 == 3) {
                bm.g3(jucVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        kxc kxcVar;
        yuc yucVar = this.e;
        juc jucVar = yucVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            yucVar.E.b(false, false);
            yucVar.w.a();
            bm.r(jucVar);
            if (yucVar.p0 == 3) {
                bm.g3(jucVar, 10000L);
            }
        }
        if (!yucVar.h1 && !yucVar.a1 && !yucVar.g1 && motionEvent.getActionMasked() != 0) {
            yucVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            yucVar.h1 = false;
            yucVar.a1 = false;
            yucVar.g1 = false;
        }
        twc twcVar = yucVar.m0 ? yucVar.d0 : yucVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = bm.P;
                rectF.set(twcVar.getX(), twcVar.getY(), twcVar.getX() + twcVar.getMeasuredWidth(), twcVar.getY() + twcVar.getMeasuredHeight());
                rectF.inset(((twcVar.getMeasuredHeight() * twcVar.U) - twcVar.getMeasuredHeight()) / 2.0f, ((twcVar.getMeasuredWidth() * twcVar.U) - twcVar.getMeasuredWidth()) / 2.0f);
                boolean z = vf5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, twcVar.getMeasuredWidth() - bm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, twcVar.getMeasuredHeight() - bm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                yucVar.h1 = contains;
                if (!contains) {
                    yucVar.e();
                }
            }
            if (yucVar.h1 && !yucVar.a1 && motionEvent.getPointerCount() == 2) {
                yucVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                yucVar.b1 = x;
                yucVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                yucVar.c1 = y;
                yucVar.W0 = y;
                yucVar.f1 = 1.0f;
                yucVar.d1 = motionEvent.getPointerId(0);
                yucVar.e1 = motionEvent.getPointerId(1);
                yucVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && yucVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (yucVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (yucVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                yucVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / yucVar.X0;
                yucVar.f1 = hypot;
                if (hypot > 1.005f && !yucVar.g1) {
                    yucVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    yucVar.b1 = x2;
                    yucVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    yucVar.c1 = y2;
                    yucVar.W0 = y2;
                    yucVar.f1 = 1.0f;
                    yucVar.Y0 = 0.0f;
                    yucVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    yucVar.g1 = true;
                    yucVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = yucVar.V0 - x3;
                float f3 = yucVar.W0 - y3;
                float f4 = yucVar.f1;
                yucVar.Y0 = (-f2) / f4;
                yucVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((yucVar.d1 == motionEvent.getPointerId(0) && yucVar.e1 == motionEvent.getPointerId(1)) || (yucVar.d1 == motionEvent.getPointerId(1) && yucVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            yucVar.e();
        }
        yucVar.s.invalidate();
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
            float f6 = yucVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - yucVar.K0 > 300) {
                yucVar.K0 = System.currentTimeMillis();
                if (yucVar.C0) {
                    yucVar.c(false);
                } else if (yucVar.z0) {
                    yucVar.r(!yucVar.x0);
                    yucVar.q0 = yucVar.p0;
                    if (!yucVar.x0 && (kxcVar = yucVar.N0) != null && kxcVar.W) {
                        kxcVar.f(true);
                    }
                    yucVar.y();
                }
            }
            this.c = false;
        }
        return yucVar.h1 || this.c;
    }
}
