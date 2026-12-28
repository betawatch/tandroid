// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class ujb extends l05 {
    public final /* synthetic */ wjb a;

    public ujb(wjb wjbVar) {
        this.a = wjbVar;
    }

    @Override // l05
    public final boolean a() {
        cjb cjbVar;
        xjb xjbVar = this.a.i0;
        if (xjbVar.j0 != 0 || (cjbVar = xjbVar.F0) == null || xjbVar.W1 || !cjbVar.isInited() || xjbVar.T1 || xjbVar.S0.B0) {
            return false;
        }
        h2a h2aVar = xjbVar.H0;
        return (h2aVar == null || !(h2aVar.y.i || h2aVar.P)) && !xjbVar.I() && xjbVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        xjb xjbVar = this.a.i0;
        cjb cjbVar = xjbVar.F0;
        if (cjbVar == null || xjbVar.W1 || xjbVar.T1 || !cjbVar.isInited() || xjbVar.j0 != 0 || xjbVar.S1 == -1) {
            return false;
        }
        xjbVar.F0.switchCamera();
        xjbVar.S0.d(180.0f);
        gj7.g1().edit().putBoolean("stories_camera", xjbVar.F0.isFrontface()).apply();
        if (xjbVar.q0()) {
            xjbVar.s.c(null);
            return true;
        }
        xjbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        cjb cjbVar = this.a.i0.F0;
        if (cjbVar == null) {
            return false;
        }
        cjbVar.R = null;
        cjbVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        wjb wjbVar = this.a;
        wjbVar.g0 = 0.0f;
        wjbVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        h2a h2aVar;
        cjb cjbVar;
        k1g k1gVar;
        ljb ljbVar;
        wjb wjbVar = this.a;
        xjb xjbVar = wjbVar.i0;
        ValueAnimator valueAnimator = xjbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((h2aVar = xjbVar.H0) != null && (h2aVar.y.i || h2aVar.P)) || xjbVar.S0.B0 || (((cjbVar = xjbVar.F0) != null && cjbVar.s) || wjbVar.e0 || (((k1gVar = xjbVar.Z0) != null && (k1gVar.J || k1gVar.K)) || xjbVar.H())))) {
            return false;
        }
        boolean z = true;
        wjbVar.c0 = true;
        if (xjbVar.a0) {
            if (Math.abs(xjbVar.r.a) >= nm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && xjbVar.O <= 0.4f) {
                    xjbVar.c();
                } else {
                    xjbVar.p(true);
                }
            } else if (xjbVar.Q0 != null && !xjbVar.P0 && xjbVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (xjbVar.Q0.d.canScrollVertically(-1) && xjbVar.O0)) {
                    xjbVar.d(!xjbVar.U1 && xjbVar.Q0.getTranslationY() < ((float) xjbVar.Q0.getPadding()));
                } else {
                    xjbVar.d(!xjbVar.U1 && f2 < 0.0f);
                }
            }
            xjbVar.P0 = false;
            xjbVar.a0 = false;
            xjbVar.b0 = false;
            if (z && (ljbVar = xjbVar.E0) != null) {
                ljbVar.a();
            }
            return z;
        }
        z = false;
        xjbVar.P0 = false;
        xjbVar.a0 = false;
        xjbVar.b0 = false;
        if (z) {
            ljbVar.a();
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
        h2a h2aVar;
        cjb cjbVar;
        k1g k1gVar;
        jz4 jz4Var;
        float max;
        wjb wjbVar = this.a;
        xjb xjbVar = wjbVar.i0;
        ValueAnimator valueAnimator = xjbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || xjbVar.s2 != null || xjbVar.r2 != null || (((h2aVar = xjbVar.H0) != null && (h2aVar.y.i || h2aVar.P)) || xjbVar.S0.B0 || (((cjbVar = xjbVar.F0) != null && cjbVar.s) || wjbVar.e0 || (((k1gVar = xjbVar.Z0) != null && (k1gVar.J || k1gVar.K)) || xjbVar.H() || xjbVar.U1 || xjbVar.T1 || xjbVar.j0 != 0)))) {
            return false;
        }
        if (!xjbVar.b0) {
            float f3 = wjbVar.g0 + f2;
            wjbVar.g0 = f3;
            if (!xjbVar.a0 && Math.abs(f3) >= nm.e) {
                ljb ljbVar = xjbVar.E0;
                if (ljbVar != null) {
                    ljbVar.a();
                }
                xjbVar.a0 = true;
            }
        }
        if (xjbVar.a0) {
            int measuredHeight = (xjbVar.n.getMeasuredHeight() - ((int) (nm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + nm.m);
            jz4 jz4Var2 = xjbVar.Q0;
            if (jz4Var2 != null) {
                float f4 = measuredHeight;
                if (jz4Var2.getTranslationY() < f4) {
                    wjbVar.f0 = xjbVar.Q0.getTranslationY() - f4;
                    jz4Var = xjbVar.Q0;
                    if (jz4Var != null && jz4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = wjbVar.f0 - f2;
                    wjbVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    wjbVar.f0 = max;
                    if (xjbVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        wjbVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        xjbVar.r.setTranslationY(max);
                        jz4 jz4Var3 = xjbVar.Q0;
                        if (jz4Var3 != null) {
                            jz4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        xjbVar.r.setTranslationY(0.0f);
                        if (xjbVar.Q0 == null) {
                            xjbVar.s(false);
                        }
                        xjbVar.Q0.setTranslationY(measuredHeight + wjbVar.f0);
                    }
                }
            }
            wjbVar.f0 = xjbVar.r.a;
            jz4Var = xjbVar.Q0;
            if (jz4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = wjbVar.f0 - f2;
            wjbVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            wjbVar.f0 = max;
            if (xjbVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!xjbVar.a0) {
            float f6 = wjbVar.h0 + f;
            wjbVar.h0 = f6;
            if (!xjbVar.b0 && Math.abs(f6) >= nm.e) {
                ljb ljbVar2 = xjbVar.E0;
                if (ljbVar2 != null) {
                    ljbVar2.a();
                }
                xjbVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        cjb cjbVar = this.a.i0.F0;
        if (cjbVar == null) {
            return false;
        }
        ov3 ov3Var = cjbVar.R;
        if (ov3Var == null) {
            return true;
        }
        ov3Var.run();
        cjbVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xjb xjbVar = this.a.i0;
        xjbVar.a0 = false;
        xjbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!xjbVar.I() || motionEvent.getY() >= xjbVar.Q0.h()) {
            return false;
        }
        xjbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
