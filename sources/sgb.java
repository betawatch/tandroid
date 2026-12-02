// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final class sgb extends hx4 {
    public final /* synthetic */ ugb a;

    public sgb(ugb ugbVar) {
        this.a = ugbVar;
    }

    @Override // hx4
    public final boolean a() {
        agb agbVar;
        vgb vgbVar = this.a.u0;
        if (vgbVar.g0 != 0 || (agbVar = vgbVar.C0) == null || vgbVar.T1 || !agbVar.isInited() || vgbVar.Q1 || vgbVar.P0.y0) {
            return false;
        }
        xy9 xy9Var = vgbVar.E0;
        return (xy9Var == null || !(xy9Var.y.i || xy9Var.M)) && !vgbVar.I() && vgbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        vgb vgbVar = this.a.u0;
        agb agbVar = vgbVar.C0;
        if (agbVar == null || vgbVar.T1 || vgbVar.Q1 || !agbVar.isInited() || vgbVar.g0 != 0 || vgbVar.P1 == -1) {
            return false;
        }
        vgbVar.C0.switchCamera();
        vgbVar.P0.d(180.0f);
        fg7.e1().edit().putBoolean("stories_camera", vgbVar.C0.isFrontface()).apply();
        if (vgbVar.q0()) {
            vgbVar.s.c(null);
            return true;
        }
        vgbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        agb agbVar = this.a.u0.C0;
        if (agbVar == null) {
            return false;
        }
        agbVar.O = null;
        agbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ugb ugbVar = this.a;
        ugbVar.s0 = 0.0f;
        ugbVar.t0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        xy9 xy9Var;
        agb agbVar;
        k9d k9dVar;
        jgb jgbVar;
        ugb ugbVar = this.a;
        vgb vgbVar = ugbVar.u0;
        ValueAnimator valueAnimator = vgbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((xy9Var = vgbVar.E0) != null && (xy9Var.y.i || xy9Var.M)) || vgbVar.P0.y0 || (((agbVar = vgbVar.C0) != null && agbVar.s) || ugbVar.q0 || (((k9dVar = vgbVar.W0) != null && (k9dVar.G || k9dVar.H)) || vgbVar.H())))) {
            return false;
        }
        boolean z = true;
        ugbVar.o0 = true;
        if (vgbVar.X) {
            if (Math.abs(vgbVar.r.a) >= gl.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && vgbVar.L <= 0.4f) {
                    vgbVar.c();
                } else {
                    vgbVar.p(true);
                }
            } else if (vgbVar.N0 != null && !vgbVar.M0 && vgbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (vgbVar.N0.d.canScrollVertically(-1) && vgbVar.L0)) {
                    vgbVar.d(!vgbVar.R1 && vgbVar.N0.getTranslationY() < ((float) vgbVar.N0.getPadding()));
                } else {
                    vgbVar.d(!vgbVar.R1 && f2 < 0.0f);
                }
            }
            vgbVar.M0 = false;
            vgbVar.X = false;
            vgbVar.Y = false;
            if (z && (jgbVar = vgbVar.B0) != null) {
                jgbVar.a();
            }
            return z;
        }
        z = false;
        vgbVar.M0 = false;
        vgbVar.X = false;
        vgbVar.Y = false;
        if (z) {
            jgbVar.a();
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
        xy9 xy9Var;
        agb agbVar;
        k9d k9dVar;
        fw4 fw4Var;
        float max;
        ugb ugbVar = this.a;
        vgb vgbVar = ugbVar.u0;
        ValueAnimator valueAnimator = vgbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || vgbVar.p2 != null || vgbVar.o2 != null || (((xy9Var = vgbVar.E0) != null && (xy9Var.y.i || xy9Var.M)) || vgbVar.P0.y0 || (((agbVar = vgbVar.C0) != null && agbVar.s) || ugbVar.q0 || (((k9dVar = vgbVar.W0) != null && (k9dVar.G || k9dVar.H)) || vgbVar.H() || vgbVar.R1 || vgbVar.Q1 || vgbVar.g0 != 0)))) {
            return false;
        }
        if (!vgbVar.Y) {
            float f3 = ugbVar.s0 + f2;
            ugbVar.s0 = f3;
            if (!vgbVar.X && Math.abs(f3) >= gl.e) {
                jgb jgbVar = vgbVar.B0;
                if (jgbVar != null) {
                    jgbVar.a();
                }
                vgbVar.X = true;
            }
        }
        if (vgbVar.X) {
            int measuredHeight = (vgbVar.n.getMeasuredHeight() - ((int) (gl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m);
            fw4 fw4Var2 = vgbVar.N0;
            if (fw4Var2 != null) {
                float f4 = measuredHeight;
                if (fw4Var2.getTranslationY() < f4) {
                    ugbVar.r0 = vgbVar.N0.getTranslationY() - f4;
                    fw4Var = vgbVar.N0;
                    if (fw4Var != null && fw4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = ugbVar.r0 - f2;
                    ugbVar.r0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    ugbVar.r0 = max;
                    if (vgbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        ugbVar.r0 = max;
                    }
                    if (max < 0.0f) {
                        vgbVar.r.setTranslationY(max);
                        fw4 fw4Var3 = vgbVar.N0;
                        if (fw4Var3 != null) {
                            fw4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        vgbVar.r.setTranslationY(0.0f);
                        if (vgbVar.N0 == null) {
                            vgbVar.s(false);
                        }
                        vgbVar.N0.setTranslationY(measuredHeight + ugbVar.r0);
                    }
                }
            }
            ugbVar.r0 = vgbVar.r.a;
            fw4Var = vgbVar.N0;
            if (fw4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = ugbVar.r0 - f2;
            ugbVar.r0 = f52;
            max = Math.max(-measuredHeight, f52);
            ugbVar.r0 = max;
            if (vgbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!vgbVar.X) {
            float f6 = ugbVar.t0 + f;
            ugbVar.t0 = f6;
            if (!vgbVar.Y && Math.abs(f6) >= gl.e) {
                jgb jgbVar2 = vgbVar.B0;
                if (jgbVar2 != null) {
                    jgbVar2.a();
                }
                vgbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        agb agbVar = this.a.u0.C0;
        if (agbVar == null) {
            return false;
        }
        ht3 ht3Var = agbVar.O;
        if (ht3Var == null) {
            return true;
        }
        ht3Var.run();
        agbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        vgb vgbVar = this.a.u0;
        vgbVar.X = false;
        vgbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!vgbVar.I() || motionEvent.getY() >= vgbVar.N0.h()) {
            return false;
        }
        vgbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
