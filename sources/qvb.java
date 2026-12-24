// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class qvb extends r45 {
    public final /* synthetic */ rvb a;

    public qvb(rvb rvbVar) {
        this.a = rvbVar;
    }

    @Override // r45
    public final boolean a() {
        yub yubVar;
        svb svbVar = this.a.i0;
        if (svbVar.j0 != 0 || (yubVar = svbVar.F0) == null || svbVar.W1 || !yubVar.isInited() || svbVar.T1 || svbVar.S0.B0) {
            return false;
        }
        hca hcaVar = svbVar.H0;
        return (hcaVar == null || !(hcaVar.y.i || hcaVar.P)) && !svbVar.I() && svbVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        svb svbVar = this.a.i0;
        yub yubVar = svbVar.F0;
        if (yubVar == null || svbVar.W1 || svbVar.T1 || !yubVar.isInited() || svbVar.j0 != 0 || svbVar.S1 == -1) {
            return false;
        }
        svbVar.F0.switchCamera();
        svbVar.S0.d(180.0f);
        pq7.f1().edit().putBoolean("stories_camera", svbVar.F0.isFrontface()).apply();
        if (svbVar.q0()) {
            svbVar.s.c(null);
            return true;
        }
        svbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        yub yubVar = this.a.i0.F0;
        if (yubVar == null) {
            return false;
        }
        yubVar.R = null;
        yubVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        rvb rvbVar = this.a;
        rvbVar.g0 = 0.0f;
        rvbVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        hca hcaVar;
        yub yubVar;
        urd urdVar;
        hvb hvbVar;
        rvb rvbVar = this.a;
        svb svbVar = rvbVar.i0;
        ValueAnimator valueAnimator = svbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((hcaVar = svbVar.H0) != null && (hcaVar.y.i || hcaVar.P)) || svbVar.S0.B0 || (((yubVar = svbVar.F0) != null && yubVar.s) || rvbVar.e0 || (((urdVar = svbVar.Z0) != null && (urdVar.J || urdVar.K)) || svbVar.H())))) {
            return false;
        }
        boolean z = true;
        rvbVar.c0 = true;
        if (svbVar.a0) {
            if (Math.abs(svbVar.r.a) >= cn.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && svbVar.O <= 0.4f) {
                    svbVar.c();
                } else {
                    svbVar.p(true);
                }
            } else if (svbVar.Q0 != null && !svbVar.P0 && svbVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (svbVar.Q0.d.canScrollVertically(-1) && svbVar.O0)) {
                    svbVar.d(!svbVar.U1 && svbVar.Q0.getTranslationY() < ((float) svbVar.Q0.getPadding()));
                } else {
                    svbVar.d(!svbVar.U1 && f2 < 0.0f);
                }
            }
            svbVar.P0 = false;
            svbVar.a0 = false;
            svbVar.b0 = false;
            if (z && (hvbVar = svbVar.E0) != null) {
                hvbVar.a();
            }
            return z;
        }
        z = false;
        svbVar.P0 = false;
        svbVar.a0 = false;
        svbVar.b0 = false;
        if (z) {
            hvbVar.a();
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
        hca hcaVar;
        yub yubVar;
        urd urdVar;
        p35 p35Var;
        float max;
        rvb rvbVar = this.a;
        svb svbVar = rvbVar.i0;
        ValueAnimator valueAnimator = svbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || svbVar.s2 != null || svbVar.r2 != null || (((hcaVar = svbVar.H0) != null && (hcaVar.y.i || hcaVar.P)) || svbVar.S0.B0 || (((yubVar = svbVar.F0) != null && yubVar.s) || rvbVar.e0 || (((urdVar = svbVar.Z0) != null && (urdVar.J || urdVar.K)) || svbVar.H() || svbVar.U1 || svbVar.T1 || svbVar.j0 != 0)))) {
            return false;
        }
        if (!svbVar.b0) {
            float f3 = rvbVar.g0 + f2;
            rvbVar.g0 = f3;
            if (!svbVar.a0 && Math.abs(f3) >= cn.e) {
                hvb hvbVar = svbVar.E0;
                if (hvbVar != null) {
                    hvbVar.a();
                }
                svbVar.a0 = true;
            }
        }
        if (svbVar.a0) {
            int measuredHeight = (svbVar.n.getMeasuredHeight() - ((int) (cn.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + cn.m);
            p35 p35Var2 = svbVar.Q0;
            if (p35Var2 != null) {
                float f4 = measuredHeight;
                if (p35Var2.getTranslationY() < f4) {
                    rvbVar.f0 = svbVar.Q0.getTranslationY() - f4;
                    p35Var = svbVar.Q0;
                    if (p35Var != null && p35Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = rvbVar.f0 - f2;
                    rvbVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    rvbVar.f0 = max;
                    if (svbVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        rvbVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        svbVar.r.setTranslationY(max);
                        p35 p35Var3 = svbVar.Q0;
                        if (p35Var3 != null) {
                            p35Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        svbVar.r.setTranslationY(0.0f);
                        if (svbVar.Q0 == null) {
                            svbVar.s(false);
                        }
                        svbVar.Q0.setTranslationY(measuredHeight + rvbVar.f0);
                    }
                }
            }
            rvbVar.f0 = svbVar.r.a;
            p35Var = svbVar.Q0;
            if (p35Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = rvbVar.f0 - f2;
            rvbVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            rvbVar.f0 = max;
            if (svbVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!svbVar.a0) {
            float f6 = rvbVar.h0 + f;
            rvbVar.h0 = f6;
            if (!svbVar.b0 && Math.abs(f6) >= cn.e) {
                hvb hvbVar2 = svbVar.E0;
                if (hvbVar2 != null) {
                    hvbVar2.a();
                }
                svbVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        yub yubVar = this.a.i0.F0;
        if (yubVar == null) {
            return false;
        }
        vy3 vy3Var = yubVar.R;
        if (vy3Var == null) {
            return true;
        }
        vy3Var.run();
        yubVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        svb svbVar = this.a.i0;
        svbVar.a0 = false;
        svbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!svbVar.I() || motionEvent.getY() >= svbVar.Q0.h()) {
            return false;
        }
        svbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
