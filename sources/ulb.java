// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ulb extends kz4 {
    public final /* synthetic */ wlb a;

    public ulb(wlb wlbVar) {
        this.a = wlbVar;
    }

    @Override // kz4
    public final boolean a() {
        clb clbVar;
        xlb xlbVar = this.a.f0;
        if (xlbVar.g0 != 0 || (clbVar = xlbVar.C0) == null || xlbVar.T1 || !clbVar.isInited() || xlbVar.Q1 || xlbVar.P0.y0) {
            return false;
        }
        b3a b3aVar = xlbVar.E0;
        return (b3aVar == null || !(b3aVar.y.i || b3aVar.M)) && !xlbVar.I() && xlbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        xlb xlbVar = this.a.f0;
        clb clbVar = xlbVar.C0;
        if (clbVar == null || xlbVar.T1 || xlbVar.Q1 || !clbVar.isInited() || xlbVar.g0 != 0 || xlbVar.P1 == -1) {
            return false;
        }
        xlbVar.C0.switchCamera();
        xlbVar.P0.d(180.0f);
        mj7.e1().edit().putBoolean("stories_camera", xlbVar.C0.isFrontface()).apply();
        if (xlbVar.q0()) {
            xlbVar.s.c(null);
            return true;
        }
        xlbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        clb clbVar = this.a.f0.C0;
        if (clbVar == null) {
            return false;
        }
        clbVar.O = null;
        clbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        wlb wlbVar = this.a;
        wlbVar.d0 = 0.0f;
        wlbVar.e0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        b3a b3aVar;
        clb clbVar;
        sed sedVar;
        llb llbVar;
        wlb wlbVar = this.a;
        xlb xlbVar = wlbVar.f0;
        ValueAnimator valueAnimator = xlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((b3aVar = xlbVar.E0) != null && (b3aVar.y.i || b3aVar.M)) || xlbVar.P0.y0 || (((clbVar = xlbVar.C0) != null && clbVar.s) || wlbVar.b0 || (((sedVar = xlbVar.W0) != null && (sedVar.G || sedVar.H)) || xlbVar.H())))) {
            return false;
        }
        boolean z = true;
        wlbVar.W = true;
        if (xlbVar.X) {
            if (Math.abs(xlbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && xlbVar.L <= 0.4f) {
                    xlbVar.c();
                } else {
                    xlbVar.p(true);
                }
            } else if (xlbVar.N0 != null && !xlbVar.M0 && xlbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (xlbVar.N0.d.canScrollVertically(-1) && xlbVar.L0)) {
                    xlbVar.d(!xlbVar.R1 && xlbVar.N0.getTranslationY() < ((float) xlbVar.N0.getPadding()));
                } else {
                    xlbVar.d(!xlbVar.R1 && f2 < 0.0f);
                }
            }
            xlbVar.M0 = false;
            xlbVar.X = false;
            xlbVar.Y = false;
            if (z && (llbVar = xlbVar.B0) != null) {
                llbVar.a();
            }
            return z;
        }
        z = false;
        xlbVar.M0 = false;
        xlbVar.X = false;
        xlbVar.Y = false;
        if (z) {
            llbVar.a();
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
        b3a b3aVar;
        clb clbVar;
        sed sedVar;
        iy4 iy4Var;
        float max;
        wlb wlbVar = this.a;
        xlb xlbVar = wlbVar.f0;
        ValueAnimator valueAnimator = xlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || xlbVar.p2 != null || xlbVar.o2 != null || (((b3aVar = xlbVar.E0) != null && (b3aVar.y.i || b3aVar.M)) || xlbVar.P0.y0 || (((clbVar = xlbVar.C0) != null && clbVar.s) || wlbVar.b0 || (((sedVar = xlbVar.W0) != null && (sedVar.G || sedVar.H)) || xlbVar.H() || xlbVar.R1 || xlbVar.Q1 || xlbVar.g0 != 0)))) {
            return false;
        }
        if (!xlbVar.Y) {
            float f3 = wlbVar.d0 + f2;
            wlbVar.d0 = f3;
            if (!xlbVar.X && Math.abs(f3) >= bm.e) {
                llb llbVar = xlbVar.B0;
                if (llbVar != null) {
                    llbVar.a();
                }
                xlbVar.X = true;
            }
        }
        if (xlbVar.X) {
            int measuredHeight = (xlbVar.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m);
            iy4 iy4Var2 = xlbVar.N0;
            if (iy4Var2 != null) {
                float f4 = measuredHeight;
                if (iy4Var2.getTranslationY() < f4) {
                    wlbVar.c0 = xlbVar.N0.getTranslationY() - f4;
                    iy4Var = xlbVar.N0;
                    if (iy4Var != null && iy4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = wlbVar.c0 - f2;
                    wlbVar.c0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    wlbVar.c0 = max;
                    if (xlbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        wlbVar.c0 = max;
                    }
                    if (max < 0.0f) {
                        xlbVar.r.setTranslationY(max);
                        iy4 iy4Var3 = xlbVar.N0;
                        if (iy4Var3 != null) {
                            iy4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        xlbVar.r.setTranslationY(0.0f);
                        if (xlbVar.N0 == null) {
                            xlbVar.s(false);
                        }
                        xlbVar.N0.setTranslationY(measuredHeight + wlbVar.c0);
                    }
                }
            }
            wlbVar.c0 = xlbVar.r.a;
            iy4Var = xlbVar.N0;
            if (iy4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = wlbVar.c0 - f2;
            wlbVar.c0 = f52;
            max = Math.max(-measuredHeight, f52);
            wlbVar.c0 = max;
            if (xlbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!xlbVar.X) {
            float f6 = wlbVar.e0 + f;
            wlbVar.e0 = f6;
            if (!xlbVar.Y && Math.abs(f6) >= bm.e) {
                llb llbVar2 = xlbVar.B0;
                if (llbVar2 != null) {
                    llbVar2.a();
                }
                xlbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        clb clbVar = this.a.f0.C0;
        if (clbVar == null) {
            return false;
        }
        av3 av3Var = clbVar.O;
        if (av3Var == null) {
            return true;
        }
        av3Var.run();
        clbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        xlb xlbVar = this.a.f0;
        xlbVar.X = false;
        xlbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!xlbVar.I() || motionEvent.getY() >= xlbVar.N0.h()) {
            return false;
        }
        xlbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
