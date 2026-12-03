// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lqc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ qqc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lqc(qqc qqcVar, Activity activity) {
        super(activity);
        this.e = qqcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        qqc qqcVar = this.e;
        if (view == qqcVar.w) {
            if (qqcVar.n0 || qqcVar.m0) {
                return false;
            }
        } else if (view != qqcVar.d0) {
            if (view == qqcVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (qqcVar.g1 || qqcVar.i1 != null) {
            canvas.save();
            float f = qqcVar.f1;
            canvas.scale(f, f, qqcVar.b1, qqcVar.c1);
            canvas.translate(qqcVar.Y0, qqcVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        qqc qqcVar = this.e;
        aqc aqcVar = qqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            qqcVar.E.b(false, false);
            qqcVar.w.a();
            pl.r(aqcVar);
            if (qqcVar.p0 == 3) {
                pl.f3(aqcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        atc atcVar;
        qqc qqcVar = this.e;
        aqc aqcVar = qqcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            qqcVar.E.b(false, false);
            qqcVar.w.a();
            pl.r(aqcVar);
            if (qqcVar.p0 == 3) {
                pl.f3(aqcVar, 10000L);
            }
        }
        if (!qqcVar.h1 && !qqcVar.a1 && !qqcVar.g1 && motionEvent.getActionMasked() != 0) {
            qqcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            qqcVar.h1 = false;
            qqcVar.a1 = false;
            qqcVar.g1 = false;
        }
        ksc kscVar = qqcVar.m0 ? qqcVar.d0 : qqcVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = pl.P;
                rectF.set(kscVar.getX(), kscVar.getY(), kscVar.getX() + kscVar.getMeasuredWidth(), kscVar.getY() + kscVar.getMeasuredHeight());
                rectF.inset(((kscVar.getMeasuredHeight() * kscVar.U) - kscVar.getMeasuredHeight()) / 2.0f, ((kscVar.getMeasuredWidth() * kscVar.U) - kscVar.getMeasuredWidth()) / 2.0f);
                boolean z = fd5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, kscVar.getMeasuredWidth() - pl.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, kscVar.getMeasuredHeight() - pl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                qqcVar.h1 = contains;
                if (!contains) {
                    qqcVar.e();
                }
            }
            if (qqcVar.h1 && !qqcVar.a1 && motionEvent.getPointerCount() == 2) {
                qqcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                qqcVar.b1 = x;
                qqcVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                qqcVar.c1 = y;
                qqcVar.W0 = y;
                qqcVar.f1 = 1.0f;
                qqcVar.d1 = motionEvent.getPointerId(0);
                qqcVar.e1 = motionEvent.getPointerId(1);
                qqcVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && qqcVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (qqcVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (qqcVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                qqcVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / qqcVar.X0;
                qqcVar.f1 = hypot;
                if (hypot > 1.005f && !qqcVar.g1) {
                    qqcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    qqcVar.b1 = x2;
                    qqcVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    qqcVar.c1 = y2;
                    qqcVar.W0 = y2;
                    qqcVar.f1 = 1.0f;
                    qqcVar.Y0 = 0.0f;
                    qqcVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    qqcVar.g1 = true;
                    qqcVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = qqcVar.V0 - x3;
                float f3 = qqcVar.W0 - y3;
                float f4 = qqcVar.f1;
                qqcVar.Y0 = (-f2) / f4;
                qqcVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((qqcVar.d1 == motionEvent.getPointerId(0) && qqcVar.e1 == motionEvent.getPointerId(1)) || (qqcVar.d1 == motionEvent.getPointerId(1) && qqcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            qqcVar.e();
        }
        qqcVar.s.invalidate();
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
            float f6 = qqcVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - qqcVar.K0 > 300) {
                qqcVar.K0 = System.currentTimeMillis();
                if (qqcVar.C0) {
                    qqcVar.c(false);
                } else if (qqcVar.z0) {
                    qqcVar.r(!qqcVar.x0);
                    qqcVar.q0 = qqcVar.p0;
                    if (!qqcVar.x0 && (atcVar = qqcVar.N0) != null && atcVar.W) {
                        atcVar.f(true);
                    }
                    qqcVar.y();
                }
            }
            this.c = false;
        }
        return qqcVar.h1 || this.c;
    }
}
