// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class plb extends m05 {
    public final /* synthetic */ qlb a;

    public plb(qlb qlbVar) {
        this.a = qlbVar;
    }

    @Override // m05
    public final boolean a() {
        xkb xkbVar;
        rlb rlbVar = this.a.i0;
        if (rlbVar.j0 != 0 || (xkbVar = rlbVar.F0) == null || rlbVar.W1 || !xkbVar.isInited() || rlbVar.T1 || rlbVar.S0.B0) {
            return false;
        }
        c4a c4aVar = rlbVar.H0;
        return (c4aVar == null || !(c4aVar.y.i || c4aVar.P)) && !rlbVar.I() && rlbVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        rlb rlbVar = this.a.i0;
        xkb xkbVar = rlbVar.F0;
        if (xkbVar == null || rlbVar.W1 || rlbVar.T1 || !xkbVar.isInited() || rlbVar.j0 != 0 || rlbVar.S1 == -1) {
            return false;
        }
        rlbVar.F0.switchCamera();
        rlbVar.S0.d(180.0f);
        mk7.g1().edit().putBoolean("stories_camera", rlbVar.F0.isFrontface()).apply();
        if (rlbVar.q0()) {
            rlbVar.s.c(null);
            return true;
        }
        rlbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        xkb xkbVar = this.a.i0.F0;
        if (xkbVar == null) {
            return false;
        }
        xkbVar.R = null;
        xkbVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        qlb qlbVar = this.a;
        qlbVar.g0 = 0.0f;
        qlbVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        c4a c4aVar;
        xkb xkbVar;
        e5g e5gVar;
        glb glbVar;
        qlb qlbVar = this.a;
        rlb rlbVar = qlbVar.i0;
        ValueAnimator valueAnimator = rlbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((c4aVar = rlbVar.H0) != null && (c4aVar.y.i || c4aVar.P)) || rlbVar.S0.B0 || (((xkbVar = rlbVar.F0) != null && xkbVar.s) || qlbVar.e0 || (((e5gVar = rlbVar.Z0) != null && (e5gVar.J || e5gVar.K)) || rlbVar.H())))) {
            return false;
        }
        boolean z = true;
        qlbVar.c0 = true;
        if (rlbVar.a0) {
            if (Math.abs(rlbVar.r.a) >= nm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && rlbVar.O <= 0.4f) {
                    rlbVar.c();
                } else {
                    rlbVar.p(true);
                }
            } else if (rlbVar.Q0 != null && !rlbVar.P0 && rlbVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (rlbVar.Q0.d.canScrollVertically(-1) && rlbVar.O0)) {
                    rlbVar.d(!rlbVar.U1 && rlbVar.Q0.getTranslationY() < ((float) rlbVar.Q0.getPadding()));
                } else {
                    rlbVar.d(!rlbVar.U1 && f2 < 0.0f);
                }
            }
            rlbVar.P0 = false;
            rlbVar.a0 = false;
            rlbVar.b0 = false;
            if (z && (glbVar = rlbVar.E0) != null) {
                glbVar.a();
            }
            return z;
        }
        z = false;
        rlbVar.P0 = false;
        rlbVar.a0 = false;
        rlbVar.b0 = false;
        if (z) {
            glbVar.a();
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
        c4a c4aVar;
        xkb xkbVar;
        e5g e5gVar;
        kz4 kz4Var;
        float max;
        qlb qlbVar = this.a;
        rlb rlbVar = qlbVar.i0;
        ValueAnimator valueAnimator = rlbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || rlbVar.s2 != null || rlbVar.r2 != null || (((c4aVar = rlbVar.H0) != null && (c4aVar.y.i || c4aVar.P)) || rlbVar.S0.B0 || (((xkbVar = rlbVar.F0) != null && xkbVar.s) || qlbVar.e0 || (((e5gVar = rlbVar.Z0) != null && (e5gVar.J || e5gVar.K)) || rlbVar.H() || rlbVar.U1 || rlbVar.T1 || rlbVar.j0 != 0)))) {
            return false;
        }
        if (!rlbVar.b0) {
            float f3 = qlbVar.g0 + f2;
            qlbVar.g0 = f3;
            if (!rlbVar.a0 && Math.abs(f3) >= nm.e) {
                glb glbVar = rlbVar.E0;
                if (glbVar != null) {
                    glbVar.a();
                }
                rlbVar.a0 = true;
            }
        }
        if (rlbVar.a0) {
            int measuredHeight = (rlbVar.n.getMeasuredHeight() - ((int) (nm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + nm.m);
            kz4 kz4Var2 = rlbVar.Q0;
            if (kz4Var2 != null) {
                float f4 = measuredHeight;
                if (kz4Var2.getTranslationY() < f4) {
                    qlbVar.f0 = rlbVar.Q0.getTranslationY() - f4;
                    kz4Var = rlbVar.Q0;
                    if (kz4Var != null && kz4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = qlbVar.f0 - f2;
                    qlbVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    qlbVar.f0 = max;
                    if (rlbVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        qlbVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        rlbVar.r.setTranslationY(max);
                        kz4 kz4Var3 = rlbVar.Q0;
                        if (kz4Var3 != null) {
                            kz4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        rlbVar.r.setTranslationY(0.0f);
                        if (rlbVar.Q0 == null) {
                            rlbVar.s(false);
                        }
                        rlbVar.Q0.setTranslationY(measuredHeight + qlbVar.f0);
                    }
                }
            }
            qlbVar.f0 = rlbVar.r.a;
            kz4Var = rlbVar.Q0;
            if (kz4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = qlbVar.f0 - f2;
            qlbVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            qlbVar.f0 = max;
            if (rlbVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!rlbVar.a0) {
            float f6 = qlbVar.h0 + f;
            qlbVar.h0 = f6;
            if (!rlbVar.b0 && Math.abs(f6) >= nm.e) {
                glb glbVar2 = rlbVar.E0;
                if (glbVar2 != null) {
                    glbVar2.a();
                }
                rlbVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        xkb xkbVar = this.a.i0.F0;
        if (xkbVar == null) {
            return false;
        }
        pv3 pv3Var = xkbVar.R;
        if (pv3Var == null) {
            return true;
        }
        pv3Var.run();
        xkbVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        rlb rlbVar = this.a.i0;
        rlbVar.a0 = false;
        rlbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!rlbVar.I() || motionEvent.getY() >= rlbVar.Q0.h()) {
            return false;
        }
        rlbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
