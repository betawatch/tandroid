// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class jvb extends m45 {
    public final /* synthetic */ kvb a;

    public jvb(kvb kvbVar) {
        this.a = kvbVar;
    }

    @Override // m45
    public final boolean a() {
        rub rubVar;
        lvb lvbVar = this.a.i0;
        if (lvbVar.j0 != 0 || (rubVar = lvbVar.F0) == null || lvbVar.W1 || !rubVar.isInited() || lvbVar.T1 || lvbVar.S0.B0) {
            return false;
        }
        zba zbaVar = lvbVar.H0;
        return (zbaVar == null || !(zbaVar.y.i || zbaVar.P)) && !lvbVar.I() && lvbVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        lvb lvbVar = this.a.i0;
        rub rubVar = lvbVar.F0;
        if (rubVar == null || lvbVar.W1 || lvbVar.T1 || !rubVar.isInited() || lvbVar.j0 != 0 || lvbVar.S1 == -1) {
            return false;
        }
        lvbVar.F0.switchCamera();
        lvbVar.S0.d(180.0f);
        kq7.g1().edit().putBoolean("stories_camera", lvbVar.F0.isFrontface()).apply();
        if (lvbVar.q0()) {
            lvbVar.s.c(null);
            return true;
        }
        lvbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        rub rubVar = this.a.i0.F0;
        if (rubVar == null) {
            return false;
        }
        rubVar.R = null;
        rubVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        kvb kvbVar = this.a;
        kvbVar.g0 = 0.0f;
        kvbVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zba zbaVar;
        rub rubVar;
        abf abfVar;
        avb avbVar;
        kvb kvbVar = this.a;
        lvb lvbVar = kvbVar.i0;
        ValueAnimator valueAnimator = lvbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((zbaVar = lvbVar.H0) != null && (zbaVar.y.i || zbaVar.P)) || lvbVar.S0.B0 || (((rubVar = lvbVar.F0) != null && rubVar.s) || kvbVar.e0 || (((abfVar = lvbVar.Z0) != null && (abfVar.J || abfVar.K)) || lvbVar.H())))) {
            return false;
        }
        boolean z = true;
        kvbVar.c0 = true;
        if (lvbVar.a0) {
            if (Math.abs(lvbVar.r.a) >= an.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && lvbVar.O <= 0.4f) {
                    lvbVar.c();
                } else {
                    lvbVar.p(true);
                }
            } else if (lvbVar.Q0 != null && !lvbVar.P0 && lvbVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (lvbVar.Q0.d.canScrollVertically(-1) && lvbVar.O0)) {
                    lvbVar.d(!lvbVar.U1 && lvbVar.Q0.getTranslationY() < ((float) lvbVar.Q0.getPadding()));
                } else {
                    lvbVar.d(!lvbVar.U1 && f2 < 0.0f);
                }
            }
            lvbVar.P0 = false;
            lvbVar.a0 = false;
            lvbVar.b0 = false;
            if (z && (avbVar = lvbVar.E0) != null) {
                avbVar.a();
            }
            return z;
        }
        z = false;
        lvbVar.P0 = false;
        lvbVar.a0 = false;
        lvbVar.b0 = false;
        if (z) {
            avbVar.a();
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
        zba zbaVar;
        rub rubVar;
        abf abfVar;
        k35 k35Var;
        float max;
        kvb kvbVar = this.a;
        lvb lvbVar = kvbVar.i0;
        ValueAnimator valueAnimator = lvbVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || lvbVar.s2 != null || lvbVar.r2 != null || (((zbaVar = lvbVar.H0) != null && (zbaVar.y.i || zbaVar.P)) || lvbVar.S0.B0 || (((rubVar = lvbVar.F0) != null && rubVar.s) || kvbVar.e0 || (((abfVar = lvbVar.Z0) != null && (abfVar.J || abfVar.K)) || lvbVar.H() || lvbVar.U1 || lvbVar.T1 || lvbVar.j0 != 0)))) {
            return false;
        }
        if (!lvbVar.b0) {
            float f3 = kvbVar.g0 + f2;
            kvbVar.g0 = f3;
            if (!lvbVar.a0 && Math.abs(f3) >= an.e) {
                avb avbVar = lvbVar.E0;
                if (avbVar != null) {
                    avbVar.a();
                }
                lvbVar.a0 = true;
            }
        }
        if (lvbVar.a0) {
            int measuredHeight = (lvbVar.n.getMeasuredHeight() - ((int) (an.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + an.m);
            k35 k35Var2 = lvbVar.Q0;
            if (k35Var2 != null) {
                float f4 = measuredHeight;
                if (k35Var2.getTranslationY() < f4) {
                    kvbVar.f0 = lvbVar.Q0.getTranslationY() - f4;
                    k35Var = lvbVar.Q0;
                    if (k35Var != null && k35Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = kvbVar.f0 - f2;
                    kvbVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    kvbVar.f0 = max;
                    if (lvbVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        kvbVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        lvbVar.r.setTranslationY(max);
                        k35 k35Var3 = lvbVar.Q0;
                        if (k35Var3 != null) {
                            k35Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        lvbVar.r.setTranslationY(0.0f);
                        if (lvbVar.Q0 == null) {
                            lvbVar.s(false);
                        }
                        lvbVar.Q0.setTranslationY(measuredHeight + kvbVar.f0);
                    }
                }
            }
            kvbVar.f0 = lvbVar.r.a;
            k35Var = lvbVar.Q0;
            if (k35Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = kvbVar.f0 - f2;
            kvbVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            kvbVar.f0 = max;
            if (lvbVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!lvbVar.a0) {
            float f6 = kvbVar.h0 + f;
            kvbVar.h0 = f6;
            if (!lvbVar.b0 && Math.abs(f6) >= an.e) {
                avb avbVar2 = lvbVar.E0;
                if (avbVar2 != null) {
                    avbVar2.a();
                }
                lvbVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        rub rubVar = this.a.i0.F0;
        if (rubVar == null) {
            return false;
        }
        py3 py3Var = rubVar.R;
        if (py3Var == null) {
            return true;
        }
        py3Var.run();
        rubVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        lvb lvbVar = this.a.i0;
        lvbVar.a0 = false;
        lvbVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!lvbVar.I() || motionEvent.getY() >= lvbVar.Q0.h()) {
            return false;
        }
        lvbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
