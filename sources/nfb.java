// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class nfb extends lw4 {
    public final /* synthetic */ pfb a;

    public nfb(pfb pfbVar) {
        this.a = pfbVar;
    }

    @Override // lw4
    public final boolean a() {
        veb vebVar;
        qfb qfbVar = this.a.u0;
        if (qfbVar.g0 != 0 || (vebVar = qfbVar.C0) == null || qfbVar.T1 || !vebVar.isInited() || qfbVar.Q1 || qfbVar.P0.y0) {
            return false;
        }
        ux9 ux9Var = qfbVar.E0;
        return (ux9Var == null || !(ux9Var.y.i || ux9Var.M)) && !qfbVar.I() && qfbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        qfb qfbVar = this.a.u0;
        veb vebVar = qfbVar.C0;
        if (vebVar == null || qfbVar.T1 || qfbVar.Q1 || !vebVar.isInited() || qfbVar.g0 != 0 || qfbVar.P1 == -1) {
            return false;
        }
        qfbVar.C0.switchCamera();
        qfbVar.P0.d(180.0f);
        ef7.e1().edit().putBoolean("stories_camera", qfbVar.C0.isFrontface()).apply();
        if (qfbVar.q0()) {
            qfbVar.s.c(null);
            return true;
        }
        qfbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        veb vebVar = this.a.u0.C0;
        if (vebVar == null) {
            return false;
        }
        vebVar.O = null;
        vebVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        pfb pfbVar = this.a;
        pfbVar.s0 = 0.0f;
        pfbVar.t0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ux9 ux9Var;
        veb vebVar;
        g8d g8dVar;
        efb efbVar;
        pfb pfbVar = this.a;
        qfb qfbVar = pfbVar.u0;
        ValueAnimator valueAnimator = qfbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((ux9Var = qfbVar.E0) != null && (ux9Var.y.i || ux9Var.M)) || qfbVar.P0.y0 || (((vebVar = qfbVar.C0) != null && vebVar.s) || pfbVar.q0 || (((g8dVar = qfbVar.W0) != null && (g8dVar.G || g8dVar.H)) || qfbVar.H())))) {
            return false;
        }
        boolean z = true;
        pfbVar.o0 = true;
        if (qfbVar.X) {
            if (Math.abs(qfbVar.r.a) >= hl.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && qfbVar.L <= 0.4f) {
                    qfbVar.c();
                } else {
                    qfbVar.p(true);
                }
            } else if (qfbVar.N0 != null && !qfbVar.M0 && qfbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (qfbVar.N0.d.canScrollVertically(-1) && qfbVar.L0)) {
                    qfbVar.d(!qfbVar.R1 && qfbVar.N0.getTranslationY() < ((float) qfbVar.N0.getPadding()));
                } else {
                    qfbVar.d(!qfbVar.R1 && f2 < 0.0f);
                }
            }
            qfbVar.M0 = false;
            qfbVar.X = false;
            qfbVar.Y = false;
            if (z && (efbVar = qfbVar.B0) != null) {
                efbVar.a();
            }
            return z;
        }
        z = false;
        qfbVar.M0 = false;
        qfbVar.X = false;
        qfbVar.Y = false;
        if (z) {
            efbVar.a();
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
        ux9 ux9Var;
        veb vebVar;
        g8d g8dVar;
        jv4 jv4Var;
        float max;
        pfb pfbVar = this.a;
        qfb qfbVar = pfbVar.u0;
        ValueAnimator valueAnimator = qfbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || qfbVar.p2 != null || qfbVar.o2 != null || (((ux9Var = qfbVar.E0) != null && (ux9Var.y.i || ux9Var.M)) || qfbVar.P0.y0 || (((vebVar = qfbVar.C0) != null && vebVar.s) || pfbVar.q0 || (((g8dVar = qfbVar.W0) != null && (g8dVar.G || g8dVar.H)) || qfbVar.H() || qfbVar.R1 || qfbVar.Q1 || qfbVar.g0 != 0)))) {
            return false;
        }
        if (!qfbVar.Y) {
            float f3 = pfbVar.s0 + f2;
            pfbVar.s0 = f3;
            if (!qfbVar.X && Math.abs(f3) >= hl.e) {
                efb efbVar = qfbVar.B0;
                if (efbVar != null) {
                    efbVar.a();
                }
                qfbVar.X = true;
            }
        }
        if (qfbVar.X) {
            int measuredHeight = (qfbVar.n.getMeasuredHeight() - ((int) (hl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + hl.m);
            jv4 jv4Var2 = qfbVar.N0;
            if (jv4Var2 != null) {
                float f4 = measuredHeight;
                if (jv4Var2.getTranslationY() < f4) {
                    pfbVar.r0 = qfbVar.N0.getTranslationY() - f4;
                    jv4Var = qfbVar.N0;
                    if (jv4Var != null && jv4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = pfbVar.r0 - f2;
                    pfbVar.r0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    pfbVar.r0 = max;
                    if (qfbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        pfbVar.r0 = max;
                    }
                    if (max < 0.0f) {
                        qfbVar.r.setTranslationY(max);
                        jv4 jv4Var3 = qfbVar.N0;
                        if (jv4Var3 != null) {
                            jv4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        qfbVar.r.setTranslationY(0.0f);
                        if (qfbVar.N0 == null) {
                            qfbVar.s(false);
                        }
                        qfbVar.N0.setTranslationY(measuredHeight + pfbVar.r0);
                    }
                }
            }
            pfbVar.r0 = qfbVar.r.a;
            jv4Var = qfbVar.N0;
            if (jv4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = pfbVar.r0 - f2;
            pfbVar.r0 = f52;
            max = Math.max(-measuredHeight, f52);
            pfbVar.r0 = max;
            if (qfbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!qfbVar.X) {
            float f6 = pfbVar.t0 + f;
            pfbVar.t0 = f6;
            if (!qfbVar.Y && Math.abs(f6) >= hl.e) {
                efb efbVar2 = qfbVar.B0;
                if (efbVar2 != null) {
                    efbVar2.a();
                }
                qfbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        veb vebVar = this.a.u0.C0;
        if (vebVar == null) {
            return false;
        }
        ns3 ns3Var = vebVar.O;
        if (ns3Var == null) {
            return true;
        }
        ns3Var.run();
        vebVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        qfb qfbVar = this.a.u0;
        qfbVar.X = false;
        qfbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!qfbVar.I() || motionEvent.getY() >= qfbVar.N0.h()) {
            return false;
        }
        qfbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
