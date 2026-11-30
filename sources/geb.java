// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class geb extends qv4 {
    public final /* synthetic */ ieb a;

    public geb(ieb iebVar) {
        this.a = iebVar;
    }

    @Override // qv4
    public final boolean a() {
        odb odbVar;
        jeb jebVar = this.a.o0;
        if (jebVar.g0 != 0 || (odbVar = jebVar.C0) == null || jebVar.T1 || !odbVar.isInited() || jebVar.Q1 || jebVar.P0.y0) {
            return false;
        }
        mw9 mw9Var = jebVar.E0;
        return (mw9Var == null || !(mw9Var.y.i || mw9Var.M)) && !jebVar.I() && jebVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        jeb jebVar = this.a.o0;
        odb odbVar = jebVar.C0;
        if (odbVar == null || jebVar.T1 || jebVar.Q1 || !odbVar.isInited() || jebVar.g0 != 0 || jebVar.P1 == -1) {
            return false;
        }
        jebVar.C0.switchCamera();
        jebVar.P0.d(180.0f);
        ce7.e1().edit().putBoolean("stories_camera", jebVar.C0.isFrontface()).apply();
        if (jebVar.q0()) {
            jebVar.s.c(null);
            return true;
        }
        jebVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        odb odbVar = this.a.o0.C0;
        if (odbVar == null) {
            return false;
        }
        odbVar.O = null;
        odbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ieb iebVar = this.a;
        iebVar.m0 = 0.0f;
        iebVar.n0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mw9 mw9Var;
        odb odbVar;
        o6d o6dVar;
        xdb xdbVar;
        ieb iebVar = this.a;
        jeb jebVar = iebVar.o0;
        ValueAnimator valueAnimator = jebVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((mw9Var = jebVar.E0) != null && (mw9Var.y.i || mw9Var.M)) || jebVar.P0.y0 || (((odbVar = jebVar.C0) != null && odbVar.s) || iebVar.k0 || (((o6dVar = jebVar.W0) != null && (o6dVar.G || o6dVar.H)) || jebVar.H())))) {
            return false;
        }
        boolean z = true;
        iebVar.i0 = true;
        if (jebVar.X) {
            if (Math.abs(jebVar.r.a) >= gl.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && jebVar.L <= 0.4f) {
                    jebVar.c();
                } else {
                    jebVar.p(true);
                }
            } else if (jebVar.N0 != null && !jebVar.M0 && jebVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (jebVar.N0.d.canScrollVertically(-1) && jebVar.L0)) {
                    jebVar.d(!jebVar.R1 && jebVar.N0.getTranslationY() < ((float) jebVar.N0.getPadding()));
                } else {
                    jebVar.d(!jebVar.R1 && f2 < 0.0f);
                }
            }
            jebVar.M0 = false;
            jebVar.X = false;
            jebVar.Y = false;
            if (z && (xdbVar = jebVar.B0) != null) {
                xdbVar.a();
            }
            return z;
        }
        z = false;
        jebVar.M0 = false;
        jebVar.X = false;
        jebVar.Y = false;
        if (z) {
            xdbVar.a();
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
        mw9 mw9Var;
        odb odbVar;
        o6d o6dVar;
        wu4 wu4Var;
        float max;
        ieb iebVar = this.a;
        jeb jebVar = iebVar.o0;
        ValueAnimator valueAnimator = jebVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || jebVar.p2 != null || jebVar.o2 != null || (((mw9Var = jebVar.E0) != null && (mw9Var.y.i || mw9Var.M)) || jebVar.P0.y0 || (((odbVar = jebVar.C0) != null && odbVar.s) || iebVar.k0 || (((o6dVar = jebVar.W0) != null && (o6dVar.G || o6dVar.H)) || jebVar.H() || jebVar.R1 || jebVar.Q1 || jebVar.g0 != 0)))) {
            return false;
        }
        if (!jebVar.Y) {
            float f3 = iebVar.m0 + f2;
            iebVar.m0 = f3;
            if (!jebVar.X && Math.abs(f3) >= gl.e) {
                xdb xdbVar = jebVar.B0;
                if (xdbVar != null) {
                    xdbVar.a();
                }
                jebVar.X = true;
            }
        }
        if (jebVar.X) {
            int measuredHeight = (jebVar.n.getMeasuredHeight() - ((int) (gl.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + gl.m);
            wu4 wu4Var2 = jebVar.N0;
            if (wu4Var2 != null) {
                float f4 = measuredHeight;
                if (wu4Var2.getTranslationY() < f4) {
                    iebVar.l0 = jebVar.N0.getTranslationY() - f4;
                    wu4Var = jebVar.N0;
                    if (wu4Var != null && wu4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = iebVar.l0 - f2;
                    iebVar.l0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    iebVar.l0 = max;
                    if (jebVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        iebVar.l0 = max;
                    }
                    if (max < 0.0f) {
                        jebVar.r.setTranslationY(max);
                        wu4 wu4Var3 = jebVar.N0;
                        if (wu4Var3 != null) {
                            wu4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        jebVar.r.setTranslationY(0.0f);
                        if (jebVar.N0 == null) {
                            jebVar.s(false);
                        }
                        jebVar.N0.setTranslationY(measuredHeight + iebVar.l0);
                    }
                }
            }
            iebVar.l0 = jebVar.r.a;
            wu4Var = jebVar.N0;
            if (wu4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = iebVar.l0 - f2;
            iebVar.l0 = f52;
            max = Math.max(-measuredHeight, f52);
            iebVar.l0 = max;
            if (jebVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!jebVar.X) {
            float f6 = iebVar.n0 + f;
            iebVar.n0 = f6;
            if (!jebVar.Y && Math.abs(f6) >= gl.e) {
                xdb xdbVar2 = jebVar.B0;
                if (xdbVar2 != null) {
                    xdbVar2.a();
                }
                jebVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        odb odbVar = this.a.o0.C0;
        if (odbVar == null) {
            return false;
        }
        js3 js3Var = odbVar.O;
        if (js3Var == null) {
            return true;
        }
        js3Var.run();
        odbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        jeb jebVar = this.a.o0;
        jebVar.X = false;
        jebVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!jebVar.I() || motionEvent.getY() >= jebVar.N0.g()) {
            return false;
        }
        jebVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
