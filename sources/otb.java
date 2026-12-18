// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class otb extends n35 {
    public final /* synthetic */ ptb a;

    public otb(ptb ptbVar) {
        this.a = ptbVar;
    }

    @Override // n35
    public final boolean a() {
        wsb wsbVar;
        qtb qtbVar = this.a.i0;
        if (qtbVar.j0 != 0 || (wsbVar = qtbVar.F0) == null || qtbVar.W1 || !wsbVar.isInited() || qtbVar.T1 || qtbVar.S0.B0) {
            return false;
        }
        taa taaVar = qtbVar.H0;
        return (taaVar == null || !(taaVar.y.i || taaVar.P)) && !qtbVar.I() && qtbVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        qtb qtbVar = this.a.i0;
        wsb wsbVar = qtbVar.F0;
        if (wsbVar == null || qtbVar.W1 || qtbVar.T1 || !wsbVar.isInited() || qtbVar.j0 != 0 || qtbVar.S1 == -1) {
            return false;
        }
        qtbVar.F0.switchCamera();
        qtbVar.S0.d(180.0f);
        ep7.e1().edit().putBoolean("stories_camera", qtbVar.F0.isFrontface()).apply();
        if (qtbVar.q0()) {
            qtbVar.s.c(null);
            return true;
        }
        qtbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        wsb wsbVar = this.a.i0.F0;
        if (wsbVar == null) {
            return false;
        }
        wsbVar.R = null;
        wsbVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ptb ptbVar = this.a;
        ptbVar.g0 = 0.0f;
        ptbVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        taa taaVar;
        wsb wsbVar;
        fpd fpdVar;
        ftb ftbVar;
        ptb ptbVar = this.a;
        qtb qtbVar = ptbVar.i0;
        ValueAnimator valueAnimator = qtbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((taaVar = qtbVar.H0) != null && (taaVar.y.i || taaVar.P)) || qtbVar.S0.B0 || (((wsbVar = qtbVar.F0) != null && wsbVar.s) || ptbVar.e0 || (((fpdVar = qtbVar.Z0) != null && (fpdVar.J || fpdVar.K)) || qtbVar.H())))) {
            return false;
        }
        boolean z = true;
        ptbVar.c0 = true;
        if (qtbVar.a0) {
            if (Math.abs(qtbVar.r.a) >= cm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && qtbVar.O <= 0.4f) {
                    qtbVar.c();
                } else {
                    qtbVar.p(true);
                }
            } else if (qtbVar.Q0 != null && !qtbVar.P0 && qtbVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (qtbVar.Q0.d.canScrollVertically(-1) && qtbVar.O0)) {
                    qtbVar.d(!qtbVar.U1 && qtbVar.Q0.getTranslationY() < ((float) qtbVar.Q0.getPadding()));
                } else {
                    qtbVar.d(!qtbVar.U1 && f2 < 0.0f);
                }
            }
            qtbVar.P0 = false;
            qtbVar.a0 = false;
            qtbVar.b0 = false;
            if (z && (ftbVar = qtbVar.E0) != null) {
                ftbVar.a();
            }
            return z;
        }
        z = false;
        qtbVar.P0 = false;
        qtbVar.a0 = false;
        qtbVar.b0 = false;
        if (z) {
            ftbVar.a();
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
        taa taaVar;
        wsb wsbVar;
        fpd fpdVar;
        l25 l25Var;
        float max;
        ptb ptbVar = this.a;
        qtb qtbVar = ptbVar.i0;
        ValueAnimator valueAnimator = qtbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || qtbVar.s2 != null || qtbVar.r2 != null || (((taaVar = qtbVar.H0) != null && (taaVar.y.i || taaVar.P)) || qtbVar.S0.B0 || (((wsbVar = qtbVar.F0) != null && wsbVar.s) || ptbVar.e0 || (((fpdVar = qtbVar.Z0) != null && (fpdVar.J || fpdVar.K)) || qtbVar.H() || qtbVar.U1 || qtbVar.T1 || qtbVar.j0 != 0)))) {
            return false;
        }
        if (!qtbVar.b0) {
            float f3 = ptbVar.g0 + f2;
            ptbVar.g0 = f3;
            if (!qtbVar.a0 && Math.abs(f3) >= cm.e) {
                ftb ftbVar = qtbVar.E0;
                if (ftbVar != null) {
                    ftbVar.a();
                }
                qtbVar.a0 = true;
            }
        }
        if (qtbVar.a0) {
            int measuredHeight = (qtbVar.n.getMeasuredHeight() - ((int) (cm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + cm.m);
            l25 l25Var2 = qtbVar.Q0;
            if (l25Var2 != null) {
                float f4 = measuredHeight;
                if (l25Var2.getTranslationY() < f4) {
                    ptbVar.f0 = qtbVar.Q0.getTranslationY() - f4;
                    l25Var = qtbVar.Q0;
                    if (l25Var != null && l25Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = ptbVar.f0 - f2;
                    ptbVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    ptbVar.f0 = max;
                    if (qtbVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        ptbVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        qtbVar.r.setTranslationY(max);
                        l25 l25Var3 = qtbVar.Q0;
                        if (l25Var3 != null) {
                            l25Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        qtbVar.r.setTranslationY(0.0f);
                        if (qtbVar.Q0 == null) {
                            qtbVar.s(false);
                        }
                        qtbVar.Q0.setTranslationY(measuredHeight + ptbVar.f0);
                    }
                }
            }
            ptbVar.f0 = qtbVar.r.a;
            l25Var = qtbVar.Q0;
            if (l25Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = ptbVar.f0 - f2;
            ptbVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            ptbVar.f0 = max;
            if (qtbVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!qtbVar.a0) {
            float f6 = ptbVar.h0 + f;
            ptbVar.h0 = f6;
            if (!qtbVar.b0 && Math.abs(f6) >= cm.e) {
                ftb ftbVar2 = qtbVar.E0;
                if (ftbVar2 != null) {
                    ftbVar2.a();
                }
                qtbVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        wsb wsbVar = this.a.i0.F0;
        if (wsbVar == null) {
            return false;
        }
        nx3 nx3Var = wsbVar.R;
        if (nx3Var == null) {
            return true;
        }
        nx3Var.run();
        wsbVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        qtb qtbVar = this.a.i0;
        qtbVar.a0 = false;
        qtbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!qtbVar.I() || motionEvent.getY() >= qtbVar.Q0.h()) {
            return false;
        }
        qtbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
