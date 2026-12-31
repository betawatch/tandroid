// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class leb extends wx4 {
    public final /* synthetic */ meb a;

    public leb(meb mebVar) {
        this.a = mebVar;
    }

    @Override // wx4
    public final boolean a() {
        tdb tdbVar;
        neb nebVar = this.a.i0;
        if (nebVar.j0 != 0 || (tdbVar = nebVar.F0) == null || nebVar.W1 || !tdbVar.isInited() || nebVar.T1 || nebVar.S0.B0) {
            return false;
        }
        ey9 ey9Var = nebVar.H0;
        return (ey9Var == null || !(ey9Var.y.i || ey9Var.P)) && !nebVar.I() && nebVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        neb nebVar = this.a.i0;
        tdb tdbVar = nebVar.F0;
        if (tdbVar == null || nebVar.W1 || nebVar.T1 || !tdbVar.isInited() || nebVar.j0 != 0 || nebVar.S1 == -1) {
            return false;
        }
        nebVar.F0.switchCamera();
        nebVar.S0.d(180.0f);
        gg7.g1().edit().putBoolean("stories_camera", nebVar.F0.isFrontface()).apply();
        if (nebVar.q0()) {
            nebVar.s.c(null);
            return true;
        }
        nebVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        tdb tdbVar = this.a.i0.F0;
        if (tdbVar == null) {
            return false;
        }
        tdbVar.R = null;
        tdbVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        meb mebVar = this.a;
        mebVar.g0 = 0.0f;
        mebVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ey9 ey9Var;
        tdb tdbVar;
        ucg ucgVar;
        ceb cebVar;
        meb mebVar = this.a;
        neb nebVar = mebVar.i0;
        ValueAnimator valueAnimator = nebVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((ey9Var = nebVar.H0) != null && (ey9Var.y.i || ey9Var.P)) || nebVar.S0.B0 || (((tdbVar = nebVar.F0) != null && tdbVar.s) || mebVar.e0 || (((ucgVar = nebVar.Z0) != null && (ucgVar.J || ucgVar.K)) || nebVar.H())))) {
            return false;
        }
        boolean z = true;
        mebVar.c0 = true;
        if (nebVar.a0) {
            if (Math.abs(nebVar.r.a) >= pm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && nebVar.O <= 0.4f) {
                    nebVar.c();
                } else {
                    nebVar.p(true);
                }
            } else if (nebVar.Q0 != null && !nebVar.P0 && nebVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (nebVar.Q0.d.canScrollVertically(-1) && nebVar.O0)) {
                    nebVar.d(!nebVar.U1 && nebVar.Q0.getTranslationY() < ((float) nebVar.Q0.getPadding()));
                } else {
                    nebVar.d(!nebVar.U1 && f2 < 0.0f);
                }
            }
            nebVar.P0 = false;
            nebVar.a0 = false;
            nebVar.b0 = false;
            if (z && (cebVar = nebVar.E0) != null) {
                cebVar.a();
            }
            return z;
        }
        z = false;
        nebVar.P0 = false;
        nebVar.a0 = false;
        nebVar.b0 = false;
        if (z) {
            cebVar.a();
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
        ey9 ey9Var;
        tdb tdbVar;
        ucg ucgVar;
        uw4 uw4Var;
        float max;
        meb mebVar = this.a;
        neb nebVar = mebVar.i0;
        ValueAnimator valueAnimator = nebVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || nebVar.s2 != null || nebVar.r2 != null || (((ey9Var = nebVar.H0) != null && (ey9Var.y.i || ey9Var.P)) || nebVar.S0.B0 || (((tdbVar = nebVar.F0) != null && tdbVar.s) || mebVar.e0 || (((ucgVar = nebVar.Z0) != null && (ucgVar.J || ucgVar.K)) || nebVar.H() || nebVar.U1 || nebVar.T1 || nebVar.j0 != 0)))) {
            return false;
        }
        if (!nebVar.b0) {
            float f3 = mebVar.g0 + f2;
            mebVar.g0 = f3;
            if (!nebVar.a0 && Math.abs(f3) >= pm.e) {
                ceb cebVar = nebVar.E0;
                if (cebVar != null) {
                    cebVar.a();
                }
                nebVar.a0 = true;
            }
        }
        if (nebVar.a0) {
            int measuredHeight = (nebVar.n.getMeasuredHeight() - ((int) (pm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + pm.m);
            uw4 uw4Var2 = nebVar.Q0;
            if (uw4Var2 != null) {
                float f4 = measuredHeight;
                if (uw4Var2.getTranslationY() < f4) {
                    mebVar.f0 = nebVar.Q0.getTranslationY() - f4;
                    uw4Var = nebVar.Q0;
                    if (uw4Var != null && uw4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = mebVar.f0 - f2;
                    mebVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    mebVar.f0 = max;
                    if (nebVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        mebVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        nebVar.r.setTranslationY(max);
                        uw4 uw4Var3 = nebVar.Q0;
                        if (uw4Var3 != null) {
                            uw4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        nebVar.r.setTranslationY(0.0f);
                        if (nebVar.Q0 == null) {
                            nebVar.s(false);
                        }
                        nebVar.Q0.setTranslationY(measuredHeight + mebVar.f0);
                    }
                }
            }
            mebVar.f0 = nebVar.r.a;
            uw4Var = nebVar.Q0;
            if (uw4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = mebVar.f0 - f2;
            mebVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            mebVar.f0 = max;
            if (nebVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!nebVar.a0) {
            float f6 = mebVar.h0 + f;
            mebVar.h0 = f6;
            if (!nebVar.b0 && Math.abs(f6) >= pm.e) {
                ceb cebVar2 = nebVar.E0;
                if (cebVar2 != null) {
                    cebVar2.a();
                }
                nebVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        tdb tdbVar = this.a.i0.F0;
        if (tdbVar == null) {
            return false;
        }
        zt3 zt3Var = tdbVar.R;
        if (zt3Var == null) {
            return true;
        }
        zt3Var.run();
        tdbVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        neb nebVar = this.a.i0;
        nebVar.a0 = false;
        nebVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!nebVar.I() || motionEvent.getY() >= nebVar.Q0.h()) {
            return false;
        }
        nebVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
