// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class kub extends l45 {
    public final /* synthetic */ mub a;

    public kub(mub mubVar) {
        this.a = mubVar;
    }

    @Override // l45
    public final boolean a() {
        stb stbVar;
        nub nubVar = this.a.i0;
        if (nubVar.j0 != 0 || (stbVar = nubVar.F0) == null || nubVar.W1 || !stbVar.isInited() || nubVar.T1 || nubVar.S0.B0) {
            return false;
        }
        aba abaVar = nubVar.H0;
        return (abaVar == null || !(abaVar.y.i || abaVar.P)) && !nubVar.I() && nubVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        nub nubVar = this.a.i0;
        stb stbVar = nubVar.F0;
        if (stbVar == null || nubVar.W1 || nubVar.T1 || !stbVar.isInited() || nubVar.j0 != 0 || nubVar.S1 == -1) {
            return false;
        }
        nubVar.F0.switchCamera();
        nubVar.S0.d(180.0f);
        wp7.g1().edit().putBoolean("stories_camera", nubVar.F0.isFrontface()).apply();
        if (nubVar.q0()) {
            nubVar.s.c(null);
            return true;
        }
        nubVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        stb stbVar = this.a.i0.F0;
        if (stbVar == null) {
            return false;
        }
        stbVar.R = null;
        stbVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        mub mubVar = this.a;
        mubVar.g0 = 0.0f;
        mubVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        aba abaVar;
        stb stbVar;
        l9f l9fVar;
        bub bubVar;
        mub mubVar = this.a;
        nub nubVar = mubVar.i0;
        ValueAnimator valueAnimator = nubVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((abaVar = nubVar.H0) != null && (abaVar.y.i || abaVar.P)) || nubVar.S0.B0 || (((stbVar = nubVar.F0) != null && stbVar.s) || mubVar.e0 || (((l9fVar = nubVar.Z0) != null && (l9fVar.J || l9fVar.K)) || nubVar.H())))) {
            return false;
        }
        boolean z = true;
        mubVar.c0 = true;
        if (nubVar.a0) {
            if (Math.abs(nubVar.r.a) >= an.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && nubVar.O <= 0.4f) {
                    nubVar.c();
                } else {
                    nubVar.p(true);
                }
            } else if (nubVar.Q0 != null && !nubVar.P0 && nubVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (nubVar.Q0.d.canScrollVertically(-1) && nubVar.O0)) {
                    nubVar.d(!nubVar.U1 && nubVar.Q0.getTranslationY() < ((float) nubVar.Q0.getPadding()));
                } else {
                    nubVar.d(!nubVar.U1 && f2 < 0.0f);
                }
            }
            nubVar.P0 = false;
            nubVar.a0 = false;
            nubVar.b0 = false;
            if (z && (bubVar = nubVar.E0) != null) {
                bubVar.a();
            }
            return z;
        }
        z = false;
        nubVar.P0 = false;
        nubVar.a0 = false;
        nubVar.b0 = false;
        if (z) {
            bubVar.a();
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
        aba abaVar;
        stb stbVar;
        l9f l9fVar;
        j35 j35Var;
        float max;
        mub mubVar = this.a;
        nub nubVar = mubVar.i0;
        ValueAnimator valueAnimator = nubVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || nubVar.s2 != null || nubVar.r2 != null || (((abaVar = nubVar.H0) != null && (abaVar.y.i || abaVar.P)) || nubVar.S0.B0 || (((stbVar = nubVar.F0) != null && stbVar.s) || mubVar.e0 || (((l9fVar = nubVar.Z0) != null && (l9fVar.J || l9fVar.K)) || nubVar.H() || nubVar.U1 || nubVar.T1 || nubVar.j0 != 0)))) {
            return false;
        }
        if (!nubVar.b0) {
            float f3 = mubVar.g0 + f2;
            mubVar.g0 = f3;
            if (!nubVar.a0 && Math.abs(f3) >= an.e) {
                bub bubVar = nubVar.E0;
                if (bubVar != null) {
                    bubVar.a();
                }
                nubVar.a0 = true;
            }
        }
        if (nubVar.a0) {
            int measuredHeight = (nubVar.n.getMeasuredHeight() - ((int) (an.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + an.m);
            j35 j35Var2 = nubVar.Q0;
            if (j35Var2 != null) {
                float f4 = measuredHeight;
                if (j35Var2.getTranslationY() < f4) {
                    mubVar.f0 = nubVar.Q0.getTranslationY() - f4;
                    j35Var = nubVar.Q0;
                    if (j35Var != null && j35Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = mubVar.f0 - f2;
                    mubVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    mubVar.f0 = max;
                    if (nubVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        mubVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        nubVar.r.setTranslationY(max);
                        j35 j35Var3 = nubVar.Q0;
                        if (j35Var3 != null) {
                            j35Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        nubVar.r.setTranslationY(0.0f);
                        if (nubVar.Q0 == null) {
                            nubVar.s(false);
                        }
                        nubVar.Q0.setTranslationY(measuredHeight + mubVar.f0);
                    }
                }
            }
            mubVar.f0 = nubVar.r.a;
            j35Var = nubVar.Q0;
            if (j35Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = mubVar.f0 - f2;
            mubVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            mubVar.f0 = max;
            if (nubVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!nubVar.a0) {
            float f6 = mubVar.h0 + f;
            mubVar.h0 = f6;
            if (!nubVar.b0 && Math.abs(f6) >= an.e) {
                bub bubVar2 = nubVar.E0;
                if (bubVar2 != null) {
                    bubVar2.a();
                }
                nubVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        stb stbVar = this.a.i0.F0;
        if (stbVar == null) {
            return false;
        }
        oy3 oy3Var = stbVar.R;
        if (oy3Var == null) {
            return true;
        }
        oy3Var.run();
        stbVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nub nubVar = this.a.i0;
        nubVar.a0 = false;
        nubVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!nubVar.I() || motionEvent.getY() >= nubVar.Q0.h()) {
            return false;
        }
        nubVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
