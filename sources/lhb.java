// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class lhb extends dy4 {
    public final /* synthetic */ nhb a;

    public lhb(nhb nhbVar) {
        this.a = nhbVar;
    }

    @Override // dy4
    public final boolean a() {
        tgb tgbVar;
        ohb ohbVar = this.a.y0;
        if (ohbVar.g0 != 0 || (tgbVar = ohbVar.C0) == null || ohbVar.T1 || !tgbVar.isInited() || ohbVar.Q1 || ohbVar.P0.y0) {
            return false;
        }
        nz9 nz9Var = ohbVar.E0;
        return (nz9Var == null || !(nz9Var.y.i || nz9Var.M)) && !ohbVar.I() && ohbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ohb ohbVar = this.a.y0;
        tgb tgbVar = ohbVar.C0;
        if (tgbVar == null || ohbVar.T1 || ohbVar.Q1 || !tgbVar.isInited() || ohbVar.g0 != 0 || ohbVar.P1 == -1) {
            return false;
        }
        ohbVar.C0.switchCamera();
        ohbVar.P0.d(180.0f);
        ah7.e1().edit().putBoolean("stories_camera", ohbVar.C0.isFrontface()).apply();
        if (ohbVar.q0()) {
            ohbVar.s.c(null);
            return true;
        }
        ohbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        tgb tgbVar = this.a.y0.C0;
        if (tgbVar == null) {
            return false;
        }
        tgbVar.O = null;
        tgbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        nhb nhbVar = this.a;
        nhbVar.w0 = 0.0f;
        nhbVar.x0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        nz9 nz9Var;
        tgb tgbVar;
        iad iadVar;
        chb chbVar;
        nhb nhbVar = this.a;
        ohb ohbVar = nhbVar.y0;
        ValueAnimator valueAnimator = ohbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((nz9Var = ohbVar.E0) != null && (nz9Var.y.i || nz9Var.M)) || ohbVar.P0.y0 || (((tgbVar = ohbVar.C0) != null && tgbVar.s) || nhbVar.u0 || (((iadVar = ohbVar.W0) != null && (iadVar.G || iadVar.H)) || ohbVar.H())))) {
            return false;
        }
        boolean z = true;
        nhbVar.s0 = true;
        if (ohbVar.X) {
            if (Math.abs(ohbVar.r.a) >= pl.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && ohbVar.L <= 0.4f) {
                    ohbVar.c();
                } else {
                    ohbVar.p(true);
                }
            } else if (ohbVar.N0 != null && !ohbVar.M0 && ohbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (ohbVar.N0.d.canScrollVertically(-1) && ohbVar.L0)) {
                    ohbVar.d(!ohbVar.R1 && ohbVar.N0.getTranslationY() < ((float) ohbVar.N0.getPadding()));
                } else {
                    ohbVar.d(!ohbVar.R1 && f2 < 0.0f);
                }
            }
            ohbVar.M0 = false;
            ohbVar.X = false;
            ohbVar.Y = false;
            if (z && (chbVar = ohbVar.B0) != null) {
                chbVar.a();
            }
            return z;
        }
        z = false;
        ohbVar.M0 = false;
        ohbVar.X = false;
        ohbVar.Y = false;
        if (z) {
            chbVar.a();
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
        nz9 nz9Var;
        tgb tgbVar;
        iad iadVar;
        bx4 bx4Var;
        float max;
        nhb nhbVar = this.a;
        ohb ohbVar = nhbVar.y0;
        ValueAnimator valueAnimator = ohbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || ohbVar.p2 != null || ohbVar.o2 != null || (((nz9Var = ohbVar.E0) != null && (nz9Var.y.i || nz9Var.M)) || ohbVar.P0.y0 || (((tgbVar = ohbVar.C0) != null && tgbVar.s) || nhbVar.u0 || (((iadVar = ohbVar.W0) != null && (iadVar.G || iadVar.H)) || ohbVar.H() || ohbVar.R1 || ohbVar.Q1 || ohbVar.g0 != 0)))) {
            return false;
        }
        if (!ohbVar.Y) {
            float f3 = nhbVar.w0 + f2;
            nhbVar.w0 = f3;
            if (!ohbVar.X && Math.abs(f3) >= pl.e) {
                chb chbVar = ohbVar.B0;
                if (chbVar != null) {
                    chbVar.a();
                }
                ohbVar.X = true;
            }
        }
        if (ohbVar.X) {
            int measuredHeight = (ohbVar.n.getMeasuredHeight() - ((int) (pl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + pl.m);
            bx4 bx4Var2 = ohbVar.N0;
            if (bx4Var2 != null) {
                float f4 = measuredHeight;
                if (bx4Var2.getTranslationY() < f4) {
                    nhbVar.v0 = ohbVar.N0.getTranslationY() - f4;
                    bx4Var = ohbVar.N0;
                    if (bx4Var != null && bx4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = nhbVar.v0 - f2;
                    nhbVar.v0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    nhbVar.v0 = max;
                    if (ohbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        nhbVar.v0 = max;
                    }
                    if (max < 0.0f) {
                        ohbVar.r.setTranslationY(max);
                        bx4 bx4Var3 = ohbVar.N0;
                        if (bx4Var3 != null) {
                            bx4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        ohbVar.r.setTranslationY(0.0f);
                        if (ohbVar.N0 == null) {
                            ohbVar.s(false);
                        }
                        ohbVar.N0.setTranslationY(measuredHeight + nhbVar.v0);
                    }
                }
            }
            nhbVar.v0 = ohbVar.r.a;
            bx4Var = ohbVar.N0;
            if (bx4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = nhbVar.v0 - f2;
            nhbVar.v0 = f52;
            max = Math.max(-measuredHeight, f52);
            nhbVar.v0 = max;
            if (ohbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!ohbVar.X) {
            float f6 = nhbVar.x0 + f;
            nhbVar.x0 = f6;
            if (!ohbVar.Y && Math.abs(f6) >= pl.e) {
                chb chbVar2 = ohbVar.B0;
                if (chbVar2 != null) {
                    chbVar2.a();
                }
                ohbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        tgb tgbVar = this.a.y0.C0;
        if (tgbVar == null) {
            return false;
        }
        cu3 cu3Var = tgbVar.O;
        if (cu3Var == null) {
            return true;
        }
        cu3Var.run();
        tgbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ohb ohbVar = this.a.y0;
        ohbVar.X = false;
        ohbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!ohbVar.I() || motionEvent.getY() >= ohbVar.N0.h()) {
            return false;
        }
        ohbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
