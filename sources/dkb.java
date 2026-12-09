// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class dkb extends vy4 {
    public final /* synthetic */ fkb a;

    public dkb(fkb fkbVar) {
        this.a = fkbVar;
    }

    @Override // vy4
    public final boolean a() {
        ljb ljbVar;
        gkb gkbVar = this.a.e0;
        if (gkbVar.g0 != 0 || (ljbVar = gkbVar.C0) == null || gkbVar.T1 || !ljbVar.isInited() || gkbVar.Q1 || gkbVar.P0.y0) {
            return false;
        }
        a2a a2aVar = gkbVar.E0;
        return (a2aVar == null || !(a2aVar.y.i || a2aVar.M)) && !gkbVar.I() && gkbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        gkb gkbVar = this.a.e0;
        ljb ljbVar = gkbVar.C0;
        if (ljbVar == null || gkbVar.T1 || gkbVar.Q1 || !ljbVar.isInited() || gkbVar.g0 != 0 || gkbVar.P1 == -1) {
            return false;
        }
        gkbVar.C0.switchCamera();
        gkbVar.P0.d(180.0f);
        xi7.e1().edit().putBoolean("stories_camera", gkbVar.C0.isFrontface()).apply();
        if (gkbVar.q0()) {
            gkbVar.s.c(null);
            return true;
        }
        gkbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        ljb ljbVar = this.a.e0.C0;
        if (ljbVar == null) {
            return false;
        }
        ljbVar.O = null;
        ljbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        fkb fkbVar = this.a;
        fkbVar.c0 = 0.0f;
        fkbVar.d0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        a2a a2aVar;
        ljb ljbVar;
        wcd wcdVar;
        ujb ujbVar;
        fkb fkbVar = this.a;
        gkb gkbVar = fkbVar.e0;
        ValueAnimator valueAnimator = gkbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((a2aVar = gkbVar.E0) != null && (a2aVar.y.i || a2aVar.M)) || gkbVar.P0.y0 || (((ljbVar = gkbVar.C0) != null && ljbVar.s) || fkbVar.a0 || (((wcdVar = gkbVar.W0) != null && (wcdVar.G || wcdVar.H)) || gkbVar.H())))) {
            return false;
        }
        boolean z = true;
        fkbVar.V = true;
        if (gkbVar.X) {
            if (Math.abs(gkbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && gkbVar.L <= 0.4f) {
                    gkbVar.c();
                } else {
                    gkbVar.p(true);
                }
            } else if (gkbVar.N0 != null && !gkbVar.M0 && gkbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (gkbVar.N0.d.canScrollVertically(-1) && gkbVar.L0)) {
                    gkbVar.d(!gkbVar.R1 && gkbVar.N0.getTranslationY() < ((float) gkbVar.N0.getPadding()));
                } else {
                    gkbVar.d(!gkbVar.R1 && f2 < 0.0f);
                }
            }
            gkbVar.M0 = false;
            gkbVar.X = false;
            gkbVar.Y = false;
            if (z && (ujbVar = gkbVar.B0) != null) {
                ujbVar.a();
            }
            return z;
        }
        z = false;
        gkbVar.M0 = false;
        gkbVar.X = false;
        gkbVar.Y = false;
        if (z) {
            ujbVar.a();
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
        a2a a2aVar;
        ljb ljbVar;
        wcd wcdVar;
        tx4 tx4Var;
        float max;
        fkb fkbVar = this.a;
        gkb gkbVar = fkbVar.e0;
        ValueAnimator valueAnimator = gkbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || gkbVar.p2 != null || gkbVar.o2 != null || (((a2aVar = gkbVar.E0) != null && (a2aVar.y.i || a2aVar.M)) || gkbVar.P0.y0 || (((ljbVar = gkbVar.C0) != null && ljbVar.s) || fkbVar.a0 || (((wcdVar = gkbVar.W0) != null && (wcdVar.G || wcdVar.H)) || gkbVar.H() || gkbVar.R1 || gkbVar.Q1 || gkbVar.g0 != 0)))) {
            return false;
        }
        if (!gkbVar.Y) {
            float f3 = fkbVar.c0 + f2;
            fkbVar.c0 = f3;
            if (!gkbVar.X && Math.abs(f3) >= bm.e) {
                ujb ujbVar = gkbVar.B0;
                if (ujbVar != null) {
                    ujbVar.a();
                }
                gkbVar.X = true;
            }
        }
        if (gkbVar.X) {
            int measuredHeight = (gkbVar.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m);
            tx4 tx4Var2 = gkbVar.N0;
            if (tx4Var2 != null) {
                float f4 = measuredHeight;
                if (tx4Var2.getTranslationY() < f4) {
                    fkbVar.b0 = gkbVar.N0.getTranslationY() - f4;
                    tx4Var = gkbVar.N0;
                    if (tx4Var != null && tx4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = fkbVar.b0 - f2;
                    fkbVar.b0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    fkbVar.b0 = max;
                    if (gkbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        fkbVar.b0 = max;
                    }
                    if (max < 0.0f) {
                        gkbVar.r.setTranslationY(max);
                        tx4 tx4Var3 = gkbVar.N0;
                        if (tx4Var3 != null) {
                            tx4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        gkbVar.r.setTranslationY(0.0f);
                        if (gkbVar.N0 == null) {
                            gkbVar.s(false);
                        }
                        gkbVar.N0.setTranslationY(measuredHeight + fkbVar.b0);
                    }
                }
            }
            fkbVar.b0 = gkbVar.r.a;
            tx4Var = gkbVar.N0;
            if (tx4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = fkbVar.b0 - f2;
            fkbVar.b0 = f52;
            max = Math.max(-measuredHeight, f52);
            fkbVar.b0 = max;
            if (gkbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!gkbVar.X) {
            float f6 = fkbVar.d0 + f;
            fkbVar.d0 = f6;
            if (!gkbVar.Y && Math.abs(f6) >= bm.e) {
                ujb ujbVar2 = gkbVar.B0;
                if (ujbVar2 != null) {
                    ujbVar2.a();
                }
                gkbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        ljb ljbVar = this.a.e0.C0;
        if (ljbVar == null) {
            return false;
        }
        lu3 lu3Var = ljbVar.O;
        if (lu3Var == null) {
            return true;
        }
        lu3Var.run();
        ljbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        gkb gkbVar = this.a.e0;
        gkbVar.X = false;
        gkbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!gkbVar.I() || motionEvent.getY() >= gkbVar.N0.h()) {
            return false;
        }
        gkbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
