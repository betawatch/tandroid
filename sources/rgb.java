// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class rgb extends ix4 {
    public final /* synthetic */ tgb a;

    public rgb(tgb tgbVar) {
        this.a = tgbVar;
    }

    @Override // ix4
    public final boolean a() {
        zfb zfbVar;
        ugb ugbVar = this.a.u0;
        if (ugbVar.g0 != 0 || (zfbVar = ugbVar.C0) == null || ugbVar.T1 || !zfbVar.isInited() || ugbVar.Q1 || ugbVar.P0.y0) {
            return false;
        }
        wy9 wy9Var = ugbVar.E0;
        return (wy9Var == null || !(wy9Var.y.i || wy9Var.M)) && !ugbVar.I() && ugbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ugb ugbVar = this.a.u0;
        zfb zfbVar = ugbVar.C0;
        if (zfbVar == null || ugbVar.T1 || ugbVar.Q1 || !zfbVar.isInited() || ugbVar.g0 != 0 || ugbVar.P1 == -1) {
            return false;
        }
        ugbVar.C0.switchCamera();
        ugbVar.P0.d(180.0f);
        fg7.e1().edit().putBoolean("stories_camera", ugbVar.C0.isFrontface()).apply();
        if (ugbVar.q0()) {
            ugbVar.s.c(null);
            return true;
        }
        ugbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        zfb zfbVar = this.a.u0.C0;
        if (zfbVar == null) {
            return false;
        }
        zfbVar.O = null;
        zfbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        tgb tgbVar = this.a;
        tgbVar.s0 = 0.0f;
        tgbVar.t0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        wy9 wy9Var;
        zfb zfbVar;
        j9d j9dVar;
        igb igbVar;
        tgb tgbVar = this.a;
        ugb ugbVar = tgbVar.u0;
        ValueAnimator valueAnimator = ugbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((wy9Var = ugbVar.E0) != null && (wy9Var.y.i || wy9Var.M)) || ugbVar.P0.y0 || (((zfbVar = ugbVar.C0) != null && zfbVar.s) || tgbVar.q0 || (((j9dVar = ugbVar.W0) != null && (j9dVar.G || j9dVar.H)) || ugbVar.H())))) {
            return false;
        }
        boolean z = true;
        tgbVar.o0 = true;
        if (ugbVar.X) {
            if (Math.abs(ugbVar.r.a) >= gl.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && ugbVar.L <= 0.4f) {
                    ugbVar.c();
                } else {
                    ugbVar.p(true);
                }
            } else if (ugbVar.N0 != null && !ugbVar.M0 && ugbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (ugbVar.N0.d.canScrollVertically(-1) && ugbVar.L0)) {
                    ugbVar.d(!ugbVar.R1 && ugbVar.N0.getTranslationY() < ((float) ugbVar.N0.getPadding()));
                } else {
                    ugbVar.d(!ugbVar.R1 && f2 < 0.0f);
                }
            }
            ugbVar.M0 = false;
            ugbVar.X = false;
            ugbVar.Y = false;
            if (z && (igbVar = ugbVar.B0) != null) {
                igbVar.a();
            }
            return z;
        }
        z = false;
        ugbVar.M0 = false;
        ugbVar.X = false;
        ugbVar.Y = false;
        if (z) {
            igbVar.a();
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
        wy9 wy9Var;
        zfb zfbVar;
        j9d j9dVar;
        gw4 gw4Var;
        float max;
        tgb tgbVar = this.a;
        ugb ugbVar = tgbVar.u0;
        ValueAnimator valueAnimator = ugbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || ugbVar.p2 != null || ugbVar.o2 != null || (((wy9Var = ugbVar.E0) != null && (wy9Var.y.i || wy9Var.M)) || ugbVar.P0.y0 || (((zfbVar = ugbVar.C0) != null && zfbVar.s) || tgbVar.q0 || (((j9dVar = ugbVar.W0) != null && (j9dVar.G || j9dVar.H)) || ugbVar.H() || ugbVar.R1 || ugbVar.Q1 || ugbVar.g0 != 0)))) {
            return false;
        }
        if (!ugbVar.Y) {
            float f3 = tgbVar.s0 + f2;
            tgbVar.s0 = f3;
            if (!ugbVar.X && Math.abs(f3) >= gl.e) {
                igb igbVar = ugbVar.B0;
                if (igbVar != null) {
                    igbVar.a();
                }
                ugbVar.X = true;
            }
        }
        if (ugbVar.X) {
            int measuredHeight = (ugbVar.n.getMeasuredHeight() - ((int) (gl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m);
            gw4 gw4Var2 = ugbVar.N0;
            if (gw4Var2 != null) {
                float f4 = measuredHeight;
                if (gw4Var2.getTranslationY() < f4) {
                    tgbVar.r0 = ugbVar.N0.getTranslationY() - f4;
                    gw4Var = ugbVar.N0;
                    if (gw4Var != null && gw4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = tgbVar.r0 - f2;
                    tgbVar.r0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    tgbVar.r0 = max;
                    if (ugbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        tgbVar.r0 = max;
                    }
                    if (max < 0.0f) {
                        ugbVar.r.setTranslationY(max);
                        gw4 gw4Var3 = ugbVar.N0;
                        if (gw4Var3 != null) {
                            gw4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        ugbVar.r.setTranslationY(0.0f);
                        if (ugbVar.N0 == null) {
                            ugbVar.s(false);
                        }
                        ugbVar.N0.setTranslationY(measuredHeight + tgbVar.r0);
                    }
                }
            }
            tgbVar.r0 = ugbVar.r.a;
            gw4Var = ugbVar.N0;
            if (gw4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = tgbVar.r0 - f2;
            tgbVar.r0 = f52;
            max = Math.max(-measuredHeight, f52);
            tgbVar.r0 = max;
            if (ugbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!ugbVar.X) {
            float f6 = tgbVar.t0 + f;
            tgbVar.t0 = f6;
            if (!ugbVar.Y && Math.abs(f6) >= gl.e) {
                igb igbVar2 = ugbVar.B0;
                if (igbVar2 != null) {
                    igbVar2.a();
                }
                ugbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        zfb zfbVar = this.a.u0.C0;
        if (zfbVar == null) {
            return false;
        }
        it3 it3Var = zfbVar.O;
        if (it3Var == null) {
            return true;
        }
        it3Var.run();
        zfbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ugb ugbVar = this.a.u0;
        ugbVar.X = false;
        ugbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!ugbVar.I() || motionEvent.getY() >= ugbVar.N0.h()) {
            return false;
        }
        ugbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
