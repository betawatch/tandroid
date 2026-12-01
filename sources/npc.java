// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class npc extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ spc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public npc(spc spcVar, Activity activity) {
        super(activity);
        this.e = spcVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.b0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        spc spcVar = this.e;
        if (view == spcVar.w) {
            if (spcVar.n0 || spcVar.m0) {
                return false;
            }
        } else if (view != spcVar.d0) {
            if (view == spcVar.Z) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (spcVar.g1 || spcVar.i1 != null) {
            canvas.save();
            float f = spcVar.f1;
            canvas.scale(f, f, spcVar.b1, spcVar.c1);
            canvas.translate(spcVar.Y0, spcVar.Z0);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        spc spcVar = this.e;
        cpc cpcVar = spcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            spcVar.E.b(false, false);
            spcVar.w.a();
            gl.r(cpcVar);
            if (spcVar.p0 == 3) {
                gl.e3(cpcVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        dsc dscVar;
        spc spcVar = this.e;
        cpc cpcVar = spcVar.T0;
        if (motionEvent.getActionMasked() == 1) {
            spcVar.E.b(false, false);
            spcVar.w.a();
            gl.r(cpcVar);
            if (spcVar.p0 == 3) {
                gl.e3(cpcVar, 10000L);
            }
        }
        if (!spcVar.h1 && !spcVar.a1 && !spcVar.g1 && motionEvent.getActionMasked() != 0) {
            spcVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            spcVar.h1 = false;
            spcVar.a1 = false;
            spcVar.g1 = false;
        }
        nrc nrcVar = spcVar.m0 ? spcVar.d0 : spcVar.e0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = gl.P;
                rectF.set(nrcVar.getX(), nrcVar.getY(), nrcVar.getX() + nrcVar.getMeasuredWidth(), nrcVar.getY() + nrcVar.getMeasuredHeight());
                rectF.inset(((nrcVar.getMeasuredHeight() * nrcVar.U) - nrcVar.getMeasuredHeight()) / 2.0f, ((nrcVar.getMeasuredWidth() * nrcVar.U) - nrcVar.getMeasuredWidth()) / 2.0f);
                boolean z = jc5.q5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, nrcVar.getMeasuredWidth() - gl.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, nrcVar.getMeasuredHeight() - gl.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                spcVar.h1 = contains;
                if (!contains) {
                    spcVar.e();
                }
            }
            if (spcVar.h1 && !spcVar.a1 && motionEvent.getPointerCount() == 2) {
                spcVar.X0 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                spcVar.b1 = x;
                spcVar.V0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                spcVar.c1 = y;
                spcVar.W0 = y;
                spcVar.f1 = 1.0f;
                spcVar.d1 = motionEvent.getPointerId(0);
                spcVar.e1 = motionEvent.getPointerId(1);
                spcVar.a1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && spcVar.a1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (spcVar.d1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (spcVar.e1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                spcVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / spcVar.X0;
                spcVar.f1 = hypot;
                if (hypot > 1.005f && !spcVar.g1) {
                    spcVar.X0 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    spcVar.b1 = x2;
                    spcVar.V0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    spcVar.c1 = y2;
                    spcVar.W0 = y2;
                    spcVar.f1 = 1.0f;
                    spcVar.Y0 = 0.0f;
                    spcVar.Z0 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    spcVar.g1 = true;
                    spcVar.a1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = spcVar.V0 - x3;
                float f3 = spcVar.W0 - y3;
                float f4 = spcVar.f1;
                spcVar.Y0 = (-f2) / f4;
                spcVar.Z0 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((spcVar.d1 == motionEvent.getPointerId(0) && spcVar.e1 == motionEvent.getPointerId(1)) || (spcVar.d1 == motionEvent.getPointerId(1) && spcVar.e1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            spcVar.e();
        }
        spcVar.s.invalidate();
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
            float f6 = spcVar.t0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - spcVar.K0 > 300) {
                spcVar.K0 = System.currentTimeMillis();
                if (spcVar.C0) {
                    spcVar.c(false);
                } else if (spcVar.z0) {
                    spcVar.r(!spcVar.x0);
                    spcVar.q0 = spcVar.p0;
                    if (!spcVar.x0 && (dscVar = spcVar.N0) != null && dscVar.W) {
                        dscVar.f(true);
                    }
                    spcVar.y();
                }
            }
            this.c = false;
        }
        return spcVar.h1 || this.c;
    }
}
