// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class htf extends FrameLayout {
    public float a;
    public float b;
    public boolean c;
    public long d;
    public final /* synthetic */ ktf e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public htf(ktf ktfVar, Activity activity) {
        super(activity);
        this.e = ktfVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x001a, code lost:
    
        if (r0.e0 == false) goto L20;
     */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean drawChild(Canvas canvas, View view, long j) {
        ktf ktfVar = this.e;
        if (view == ktfVar.w) {
            if (ktfVar.q0 || ktfVar.p0) {
                return false;
            }
        } else if (view != ktfVar.g0) {
            if (view == ktfVar.c0) {
            }
            return super.drawChild(canvas, view, j);
        }
        if (ktfVar.j1 || ktfVar.l1 != null) {
            canvas.save();
            float f = ktfVar.i1;
            canvas.scale(f, f, ktfVar.e1, ktfVar.f1);
            canvas.translate(ktfVar.b1, ktfVar.c1);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        ktf ktfVar = this.e;
        xsf xsfVar = ktfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            ktfVar.H.b(false, false);
            ktfVar.w.a();
            pm.r(xsfVar);
            if (ktfVar.s0 == 3) {
                pm.i3(xsfVar, 10000L);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        vvf vvfVar;
        ktf ktfVar = this.e;
        xsf xsfVar = ktfVar.W0;
        if (motionEvent.getActionMasked() == 1) {
            ktfVar.H.b(false, false);
            ktfVar.w.a();
            pm.r(xsfVar);
            if (ktfVar.s0 == 3) {
                pm.i3(xsfVar, 10000L);
            }
        }
        if (!ktfVar.k1 && !ktfVar.d1 && !ktfVar.j1 && motionEvent.getActionMasked() != 0) {
            ktfVar.e();
            return false;
        }
        if (motionEvent.getActionMasked() == 0) {
            ktfVar.k1 = false;
            ktfVar.d1 = false;
            ktfVar.j1 = false;
        }
        fvf fvfVar = ktfVar.p0 ? ktfVar.g0 : ktfVar.h0;
        if (motionEvent.getActionMasked() == 0 || motionEvent.getActionMasked() == 5) {
            if (motionEvent.getActionMasked() == 0) {
                RectF rectF = pm.P;
                rectF.set(fvfVar.getX(), fvfVar.getY(), fvfVar.getX() + fvfVar.getMeasuredWidth(), fvfVar.getY() + fvfVar.getMeasuredHeight());
                rectF.inset(((fvfVar.getMeasuredHeight() * fvfVar.a0) - fvfVar.getMeasuredHeight()) / 2.0f, ((fvfVar.getMeasuredWidth() * fvfVar.a0) - fvfVar.getMeasuredWidth()) / 2.0f);
                boolean z = vb5.t5;
                float f = rectF.top;
                if (z) {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.right = Math.min(rectF.right, fvfVar.getMeasuredWidth() - pm.M(90.0f));
                } else {
                    rectF.top = Math.max(f, a.getCurrentActionBarHeight());
                    rectF.bottom = Math.min(rectF.bottom, fvfVar.getMeasuredHeight() - pm.M(90.0f));
                }
                boolean contains = rectF.contains(motionEvent.getX(), motionEvent.getY());
                ktfVar.k1 = contains;
                if (!contains) {
                    ktfVar.e();
                }
            }
            if (ktfVar.k1 && !ktfVar.d1 && motionEvent.getPointerCount() == 2) {
                ktfVar.a1 = (float) Math.hypot(motionEvent.getX(1) - motionEvent.getX(0), motionEvent.getY(1) - motionEvent.getY(0));
                float x = (motionEvent.getX(1) + motionEvent.getX(0)) / 2.0f;
                ktfVar.e1 = x;
                ktfVar.Y0 = x;
                float y = (motionEvent.getY(1) + motionEvent.getY(0)) / 2.0f;
                ktfVar.f1 = y;
                ktfVar.Z0 = y;
                ktfVar.i1 = 1.0f;
                ktfVar.g1 = motionEvent.getPointerId(0);
                ktfVar.h1 = motionEvent.getPointerId(1);
                ktfVar.d1 = true;
            }
        } else if (motionEvent.getActionMasked() == 2 && ktfVar.d1) {
            int i = -1;
            int i2 = -1;
            for (int i3 = 0; i3 < motionEvent.getPointerCount(); i3++) {
                if (ktfVar.g1 == motionEvent.getPointerId(i3)) {
                    i = i3;
                }
                if (ktfVar.h1 == motionEvent.getPointerId(i3)) {
                    i2 = i3;
                }
            }
            if (i == -1 || i2 == -1) {
                getParent().requestDisallowInterceptTouchEvent(false);
                ktfVar.e();
            } else {
                float hypot = ((float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i))) / ktfVar.a1;
                ktfVar.i1 = hypot;
                if (hypot > 1.005f && !ktfVar.j1) {
                    ktfVar.a1 = (float) Math.hypot(motionEvent.getX(i2) - motionEvent.getX(i), motionEvent.getY(i2) - motionEvent.getY(i));
                    float x2 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                    ktfVar.e1 = x2;
                    ktfVar.Y0 = x2;
                    float y2 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                    ktfVar.f1 = y2;
                    ktfVar.Z0 = y2;
                    ktfVar.i1 = 1.0f;
                    ktfVar.b1 = 0.0f;
                    ktfVar.c1 = 0.0f;
                    getParent().requestDisallowInterceptTouchEvent(true);
                    ktfVar.j1 = true;
                    ktfVar.d1 = true;
                }
                float x3 = (motionEvent.getX(i2) + motionEvent.getX(i)) / 2.0f;
                float y3 = (motionEvent.getY(i2) + motionEvent.getY(i)) / 2.0f;
                float f2 = ktfVar.Y0 - x3;
                float f3 = ktfVar.Z0 - y3;
                float f4 = ktfVar.i1;
                ktfVar.b1 = (-f2) / f4;
                ktfVar.c1 = (-f3) / f4;
                invalidate();
            }
        } else if (motionEvent.getActionMasked() == 1 || ((motionEvent.getActionMasked() == 6 && motionEvent.getPointerCount() >= 2 && ((ktfVar.g1 == motionEvent.getPointerId(0) && ktfVar.h1 == motionEvent.getPointerId(1)) || (ktfVar.g1 == motionEvent.getPointerId(1) && ktfVar.h1 == motionEvent.getPointerId(0)))) || motionEvent.getActionMasked() == 3)) {
            getParent().requestDisallowInterceptTouchEvent(false);
            ktfVar.e();
        }
        ktfVar.s.invalidate();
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
            float f6 = ktfVar.w0;
            if (f5 < f6 * f6 && currentTimeMillis - this.d < 300 && currentTimeMillis - ktfVar.N0 > 300) {
                ktfVar.N0 = System.currentTimeMillis();
                if (ktfVar.F0) {
                    ktfVar.c(false);
                } else if (ktfVar.C0) {
                    ktfVar.r(!ktfVar.A0);
                    ktfVar.t0 = ktfVar.s0;
                    if (!ktfVar.A0 && (vvfVar = ktfVar.Q0) != null && vvfVar.c0) {
                        vvfVar.f(true);
                    }
                    ktfVar.y();
                }
            }
            this.c = false;
        }
        return ktfVar.k1 || this.c;
    }
}
