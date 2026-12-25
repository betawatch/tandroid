// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class rub extends p45 {
    public final /* synthetic */ tub a;

    public rub(tub tubVar) {
        this.a = tubVar;
    }

    @Override // p45
    public final boolean a() {
        ztb ztbVar;
        uub uubVar = this.a.i0;
        if (uubVar.j0 != 0 || (ztbVar = uubVar.F0) == null || uubVar.W1 || !ztbVar.isInited() || uubVar.T1 || uubVar.S0.B0) {
            return false;
        }
        hba hbaVar = uubVar.H0;
        return (hbaVar == null || !(hbaVar.y.i || hbaVar.P)) && !uubVar.I() && uubVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        uub uubVar = this.a.i0;
        ztb ztbVar = uubVar.F0;
        if (ztbVar == null || uubVar.W1 || uubVar.T1 || !ztbVar.isInited() || uubVar.j0 != 0 || uubVar.S1 == -1) {
            return false;
        }
        uubVar.F0.switchCamera();
        uubVar.S0.d(180.0f);
        cq7.g1().edit().putBoolean("stories_camera", uubVar.F0.isFrontface()).apply();
        if (uubVar.q0()) {
            uubVar.s.c(null);
            return true;
        }
        uubVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        ztb ztbVar = this.a.i0.F0;
        if (ztbVar == null) {
            return false;
        }
        ztbVar.R = null;
        ztbVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        tub tubVar = this.a;
        tubVar.g0 = 0.0f;
        tubVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hba hbaVar;
        ztb ztbVar;
        lqd lqdVar;
        iub iubVar;
        tub tubVar = this.a;
        uub uubVar = tubVar.i0;
        ValueAnimator valueAnimator = uubVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((hbaVar = uubVar.H0) != null && (hbaVar.y.i || hbaVar.P)) || uubVar.S0.B0 || (((ztbVar = uubVar.F0) != null && ztbVar.s) || tubVar.e0 || (((lqdVar = uubVar.Z0) != null && (lqdVar.J || lqdVar.K)) || uubVar.H())))) {
            return false;
        }
        boolean z = true;
        tubVar.c0 = true;
        if (uubVar.a0) {
            if (Math.abs(uubVar.r.a) >= cn.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && uubVar.O <= 0.4f) {
                    uubVar.c();
                } else {
                    uubVar.p(true);
                }
            } else if (uubVar.Q0 != null && !uubVar.P0 && uubVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (uubVar.Q0.d.canScrollVertically(-1) && uubVar.O0)) {
                    uubVar.d(!uubVar.U1 && uubVar.Q0.getTranslationY() < ((float) uubVar.Q0.getPadding()));
                } else {
                    uubVar.d(!uubVar.U1 && f2 < 0.0f);
                }
            }
            uubVar.P0 = false;
            uubVar.a0 = false;
            uubVar.b0 = false;
            if (z && (iubVar = uubVar.E0) != null) {
                iubVar.a();
            }
            return z;
        }
        z = false;
        uubVar.P0 = false;
        uubVar.a0 = false;
        uubVar.b0 = false;
        if (z) {
            iubVar.a();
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
        hba hbaVar;
        ztb ztbVar;
        lqd lqdVar;
        n35 n35Var;
        float max;
        tub tubVar = this.a;
        uub uubVar = tubVar.i0;
        ValueAnimator valueAnimator = uubVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || uubVar.s2 != null || uubVar.r2 != null || (((hbaVar = uubVar.H0) != null && (hbaVar.y.i || hbaVar.P)) || uubVar.S0.B0 || (((ztbVar = uubVar.F0) != null && ztbVar.s) || tubVar.e0 || (((lqdVar = uubVar.Z0) != null && (lqdVar.J || lqdVar.K)) || uubVar.H() || uubVar.U1 || uubVar.T1 || uubVar.j0 != 0)))) {
            return false;
        }
        if (!uubVar.b0) {
            float f3 = tubVar.g0 + f2;
            tubVar.g0 = f3;
            if (!uubVar.a0 && Math.abs(f3) >= cn.e) {
                iub iubVar = uubVar.E0;
                if (iubVar != null) {
                    iubVar.a();
                }
                uubVar.a0 = true;
            }
        }
        if (uubVar.a0) {
            int measuredHeight = (uubVar.n.getMeasuredHeight() - ((int) (cn.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + cn.m);
            n35 n35Var2 = uubVar.Q0;
            if (n35Var2 != null) {
                float f4 = measuredHeight;
                if (n35Var2.getTranslationY() < f4) {
                    tubVar.f0 = uubVar.Q0.getTranslationY() - f4;
                    n35Var = uubVar.Q0;
                    if (n35Var != null && n35Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = tubVar.f0 - f2;
                    tubVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    tubVar.f0 = max;
                    if (uubVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        tubVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        uubVar.r.setTranslationY(max);
                        n35 n35Var3 = uubVar.Q0;
                        if (n35Var3 != null) {
                            n35Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        uubVar.r.setTranslationY(0.0f);
                        if (uubVar.Q0 == null) {
                            uubVar.s(false);
                        }
                        uubVar.Q0.setTranslationY(measuredHeight + tubVar.f0);
                    }
                }
            }
            tubVar.f0 = uubVar.r.a;
            n35Var = uubVar.Q0;
            if (n35Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = tubVar.f0 - f2;
            tubVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            tubVar.f0 = max;
            if (uubVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!uubVar.a0) {
            float f6 = tubVar.h0 + f;
            tubVar.h0 = f6;
            if (!uubVar.b0 && Math.abs(f6) >= cn.e) {
                iub iubVar2 = uubVar.E0;
                if (iubVar2 != null) {
                    iubVar2.a();
                }
                uubVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ztb ztbVar = this.a.i0.F0;
        if (ztbVar == null) {
            return false;
        }
        ty3 ty3Var = ztbVar.R;
        if (ty3Var == null) {
            return true;
        }
        ty3Var.run();
        ztbVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        uub uubVar = this.a.i0;
        uubVar.a0 = false;
        uubVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!uubVar.I() || motionEvent.getY() >= uubVar.Q0.h()) {
            return false;
        }
        uubVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
