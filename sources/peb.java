// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class peb extends lw4 {
    public final /* synthetic */ reb a;

    public peb(reb rebVar) {
        this.a = rebVar;
    }

    @Override // lw4
    public final boolean a() {
        xdb xdbVar;
        seb sebVar = this.a.u0;
        if (sebVar.g0 != 0 || (xdbVar = sebVar.C0) == null || sebVar.T1 || !xdbVar.isInited() || sebVar.Q1 || sebVar.P0.y0) {
            return false;
        }
        ww9 ww9Var = sebVar.E0;
        return (ww9Var == null || !(ww9Var.y.i || ww9Var.M)) && !sebVar.I() && sebVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        seb sebVar = this.a.u0;
        xdb xdbVar = sebVar.C0;
        if (xdbVar == null || sebVar.T1 || sebVar.Q1 || !xdbVar.isInited() || sebVar.g0 != 0 || sebVar.P1 == -1) {
            return false;
        }
        sebVar.C0.switchCamera();
        sebVar.P0.d(180.0f);
        ye7.f1().edit().putBoolean("stories_camera", sebVar.C0.isFrontface()).apply();
        if (sebVar.q0()) {
            sebVar.s.c(null);
            return true;
        }
        sebVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        xdb xdbVar = this.a.u0.C0;
        if (xdbVar == null) {
            return false;
        }
        xdbVar.O = null;
        xdbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        reb rebVar = this.a;
        rebVar.s0 = 0.0f;
        rebVar.t0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ww9 ww9Var;
        xdb xdbVar;
        a7d a7dVar;
        geb gebVar;
        reb rebVar = this.a;
        seb sebVar = rebVar.u0;
        ValueAnimator valueAnimator = sebVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((ww9Var = sebVar.E0) != null && (ww9Var.y.i || ww9Var.M)) || sebVar.P0.y0 || (((xdbVar = sebVar.C0) != null && xdbVar.s) || rebVar.q0 || (((a7dVar = sebVar.W0) != null && (a7dVar.G || a7dVar.H)) || sebVar.H())))) {
            return false;
        }
        boolean z = true;
        rebVar.o0 = true;
        if (sebVar.X) {
            if (Math.abs(sebVar.r.a) >= hm.L(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && sebVar.L <= 0.4f) {
                    sebVar.c();
                } else {
                    sebVar.p(true);
                }
            } else if (sebVar.N0 != null && !sebVar.M0 && sebVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (sebVar.N0.d.canScrollVertically(-1) && sebVar.L0)) {
                    sebVar.d(!sebVar.R1 && sebVar.N0.getTranslationY() < ((float) sebVar.N0.getPadding()));
                } else {
                    sebVar.d(!sebVar.R1 && f2 < 0.0f);
                }
            }
            sebVar.M0 = false;
            sebVar.X = false;
            sebVar.Y = false;
            if (z && (gebVar = sebVar.B0) != null) {
                gebVar.a();
            }
            return z;
        }
        z = false;
        sebVar.M0 = false;
        sebVar.X = false;
        sebVar.Y = false;
        if (z) {
            gebVar.a();
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ed  */
    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ww9 ww9Var;
        xdb xdbVar;
        a7d a7dVar;
        jv4 jv4Var;
        float max;
        reb rebVar = this.a;
        seb sebVar = rebVar.u0;
        ValueAnimator valueAnimator = sebVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || sebVar.p2 != null || sebVar.o2 != null || (((ww9Var = sebVar.E0) != null && (ww9Var.y.i || ww9Var.M)) || sebVar.P0.y0 || (((xdbVar = sebVar.C0) != null && xdbVar.s) || rebVar.q0 || (((a7dVar = sebVar.W0) != null && (a7dVar.G || a7dVar.H)) || sebVar.H() || sebVar.R1 || sebVar.Q1 || sebVar.g0 != 0)))) {
            return false;
        }
        if (!sebVar.Y) {
            float f3 = rebVar.s0 + f2;
            rebVar.s0 = f3;
            if (!sebVar.X && Math.abs(f3) >= hm.e) {
                geb gebVar = sebVar.B0;
                if (gebVar != null) {
                    gebVar.a();
                }
                sebVar.X = true;
            }
        }
        if (sebVar.X) {
            int measuredHeight = (sebVar.n.getMeasuredHeight() - ((int) (hm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + hm.m);
            jv4 jv4Var2 = sebVar.N0;
            if (jv4Var2 != null) {
                float f4 = measuredHeight;
                if (jv4Var2.getTranslationY() < f4) {
                    rebVar.r0 = sebVar.N0.getTranslationY() - f4;
                    jv4Var = sebVar.N0;
                    if (jv4Var != null && jv4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = rebVar.r0 - f2;
                    rebVar.r0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    rebVar.r0 = max;
                    if (sebVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        rebVar.r0 = max;
                    }
                    if (max < 0.0f) {
                        sebVar.r.setTranslationY(max);
                        jv4 jv4Var3 = sebVar.N0;
                        if (jv4Var3 != null) {
                            jv4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        sebVar.r.setTranslationY(0.0f);
                        if (sebVar.N0 == null) {
                            sebVar.s(false);
                        }
                        sebVar.N0.setTranslationY(measuredHeight + rebVar.r0);
                    }
                }
            }
            rebVar.r0 = sebVar.r.a;
            jv4Var = sebVar.N0;
            if (jv4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = rebVar.r0 - f2;
            rebVar.r0 = f52;
            max = Math.max(-measuredHeight, f52);
            rebVar.r0 = max;
            if (sebVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!sebVar.X) {
            float f6 = rebVar.t0 + f;
            rebVar.t0 = f6;
            if (!sebVar.Y && Math.abs(f6) >= hm.e) {
                geb gebVar2 = sebVar.B0;
                if (gebVar2 != null) {
                    gebVar2.a();
                }
                sebVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        xdb xdbVar = this.a.u0.C0;
        if (xdbVar == null) {
            return false;
        }
        it3 it3Var = xdbVar.O;
        if (it3Var == null) {
            return true;
        }
        it3Var.run();
        xdbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        seb sebVar = this.a.u0;
        sebVar.X = false;
        sebVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!sebVar.I() || motionEvent.getY() >= sebVar.N0.h()) {
            return false;
        }
        sebVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
