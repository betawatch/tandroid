// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class rlb extends jz4 {
    public final /* synthetic */ tlb a;

    public rlb(tlb tlbVar) {
        this.a = tlbVar;
    }

    @Override // jz4
    public final boolean a() {
        zkb zkbVar;
        ulb ulbVar = this.a.f0;
        if (ulbVar.g0 != 0 || (zkbVar = ulbVar.C0) == null || ulbVar.T1 || !zkbVar.isInited() || ulbVar.Q1 || ulbVar.P0.y0) {
            return false;
        }
        a3a a3aVar = ulbVar.E0;
        return (a3aVar == null || !(a3aVar.y.i || a3aVar.M)) && !ulbVar.I() && ulbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        ulb ulbVar = this.a.f0;
        zkb zkbVar = ulbVar.C0;
        if (zkbVar == null || ulbVar.T1 || ulbVar.Q1 || !zkbVar.isInited() || ulbVar.g0 != 0 || ulbVar.P1 == -1) {
            return false;
        }
        ulbVar.C0.switchCamera();
        ulbVar.P0.d(180.0f);
        lj7.e1().edit().putBoolean("stories_camera", ulbVar.C0.isFrontface()).apply();
        if (ulbVar.q0()) {
            ulbVar.s.c(null);
            return true;
        }
        ulbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        zkb zkbVar = this.a.f0.C0;
        if (zkbVar == null) {
            return false;
        }
        zkbVar.O = null;
        zkbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        tlb tlbVar = this.a;
        tlbVar.d0 = 0.0f;
        tlbVar.e0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        a3a a3aVar;
        zkb zkbVar;
        qed qedVar;
        ilb ilbVar;
        tlb tlbVar = this.a;
        ulb ulbVar = tlbVar.f0;
        ValueAnimator valueAnimator = ulbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((a3aVar = ulbVar.E0) != null && (a3aVar.y.i || a3aVar.M)) || ulbVar.P0.y0 || (((zkbVar = ulbVar.C0) != null && zkbVar.s) || tlbVar.b0 || (((qedVar = ulbVar.W0) != null && (qedVar.G || qedVar.H)) || ulbVar.H())))) {
            return false;
        }
        boolean z = true;
        tlbVar.W = true;
        if (ulbVar.X) {
            if (Math.abs(ulbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && ulbVar.L <= 0.4f) {
                    ulbVar.c();
                } else {
                    ulbVar.p(true);
                }
            } else if (ulbVar.N0 != null && !ulbVar.M0 && ulbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (ulbVar.N0.d.canScrollVertically(-1) && ulbVar.L0)) {
                    ulbVar.d(!ulbVar.R1 && ulbVar.N0.getTranslationY() < ((float) ulbVar.N0.getPadding()));
                } else {
                    ulbVar.d(!ulbVar.R1 && f2 < 0.0f);
                }
            }
            ulbVar.M0 = false;
            ulbVar.X = false;
            ulbVar.Y = false;
            if (z && (ilbVar = ulbVar.B0) != null) {
                ilbVar.a();
            }
            return z;
        }
        z = false;
        ulbVar.M0 = false;
        ulbVar.X = false;
        ulbVar.Y = false;
        if (z) {
            ilbVar.a();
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
        a3a a3aVar;
        zkb zkbVar;
        qed qedVar;
        hy4 hy4Var;
        float max;
        tlb tlbVar = this.a;
        ulb ulbVar = tlbVar.f0;
        ValueAnimator valueAnimator = ulbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || ulbVar.p2 != null || ulbVar.o2 != null || (((a3aVar = ulbVar.E0) != null && (a3aVar.y.i || a3aVar.M)) || ulbVar.P0.y0 || (((zkbVar = ulbVar.C0) != null && zkbVar.s) || tlbVar.b0 || (((qedVar = ulbVar.W0) != null && (qedVar.G || qedVar.H)) || ulbVar.H() || ulbVar.R1 || ulbVar.Q1 || ulbVar.g0 != 0)))) {
            return false;
        }
        if (!ulbVar.Y) {
            float f3 = tlbVar.d0 + f2;
            tlbVar.d0 = f3;
            if (!ulbVar.X && Math.abs(f3) >= bm.e) {
                ilb ilbVar = ulbVar.B0;
                if (ilbVar != null) {
                    ilbVar.a();
                }
                ulbVar.X = true;
            }
        }
        if (ulbVar.X) {
            int measuredHeight = (ulbVar.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m);
            hy4 hy4Var2 = ulbVar.N0;
            if (hy4Var2 != null) {
                float f4 = measuredHeight;
                if (hy4Var2.getTranslationY() < f4) {
                    tlbVar.c0 = ulbVar.N0.getTranslationY() - f4;
                    hy4Var = ulbVar.N0;
                    if (hy4Var != null && hy4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = tlbVar.c0 - f2;
                    tlbVar.c0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    tlbVar.c0 = max;
                    if (ulbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        tlbVar.c0 = max;
                    }
                    if (max < 0.0f) {
                        ulbVar.r.setTranslationY(max);
                        hy4 hy4Var3 = ulbVar.N0;
                        if (hy4Var3 != null) {
                            hy4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        ulbVar.r.setTranslationY(0.0f);
                        if (ulbVar.N0 == null) {
                            ulbVar.s(false);
                        }
                        ulbVar.N0.setTranslationY(measuredHeight + tlbVar.c0);
                    }
                }
            }
            tlbVar.c0 = ulbVar.r.a;
            hy4Var = ulbVar.N0;
            if (hy4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = tlbVar.c0 - f2;
            tlbVar.c0 = f52;
            max = Math.max(-measuredHeight, f52);
            tlbVar.c0 = max;
            if (ulbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!ulbVar.X) {
            float f6 = tlbVar.e0 + f;
            tlbVar.e0 = f6;
            if (!ulbVar.Y && Math.abs(f6) >= bm.e) {
                ilb ilbVar2 = ulbVar.B0;
                if (ilbVar2 != null) {
                    ilbVar2.a();
                }
                ulbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        zkb zkbVar = this.a.f0.C0;
        if (zkbVar == null) {
            return false;
        }
        zu3 zu3Var = zkbVar.O;
        if (zu3Var == null) {
            return true;
        }
        zu3Var.run();
        zkbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ulb ulbVar = this.a.f0;
        ulbVar.X = false;
        ulbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!ulbVar.I() || motionEvent.getY() >= ulbVar.N0.h()) {
            return false;
        }
        ulbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
