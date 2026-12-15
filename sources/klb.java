// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class klb extends hz4 {
    public final /* synthetic */ mlb a;

    public klb(mlb mlbVar) {
        this.a = mlbVar;
    }

    @Override // hz4
    public final boolean a() {
        skb skbVar;
        nlb nlbVar = this.a.f0;
        if (nlbVar.g0 != 0 || (skbVar = nlbVar.C0) == null || nlbVar.T1 || !skbVar.isInited() || nlbVar.Q1 || nlbVar.P0.y0) {
            return false;
        }
        x2a x2aVar = nlbVar.E0;
        return (x2aVar == null || !(x2aVar.y.i || x2aVar.M)) && !nlbVar.I() && nlbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        nlb nlbVar = this.a.f0;
        skb skbVar = nlbVar.C0;
        if (skbVar == null || nlbVar.T1 || nlbVar.Q1 || !skbVar.isInited() || nlbVar.g0 != 0 || nlbVar.P1 == -1) {
            return false;
        }
        nlbVar.C0.switchCamera();
        nlbVar.P0.d(180.0f);
        ij7.e1().edit().putBoolean("stories_camera", nlbVar.C0.isFrontface()).apply();
        if (nlbVar.q0()) {
            nlbVar.s.c(null);
            return true;
        }
        nlbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        skb skbVar = this.a.f0.C0;
        if (skbVar == null) {
            return false;
        }
        skbVar.O = null;
        skbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        mlb mlbVar = this.a;
        mlbVar.d0 = 0.0f;
        mlbVar.e0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        x2a x2aVar;
        skb skbVar;
        hed hedVar;
        blb blbVar;
        mlb mlbVar = this.a;
        nlb nlbVar = mlbVar.f0;
        ValueAnimator valueAnimator = nlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((x2aVar = nlbVar.E0) != null && (x2aVar.y.i || x2aVar.M)) || nlbVar.P0.y0 || (((skbVar = nlbVar.C0) != null && skbVar.s) || mlbVar.b0 || (((hedVar = nlbVar.W0) != null && (hedVar.G || hedVar.H)) || nlbVar.H())))) {
            return false;
        }
        boolean z = true;
        mlbVar.W = true;
        if (nlbVar.X) {
            if (Math.abs(nlbVar.r.a) >= bm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && nlbVar.L <= 0.4f) {
                    nlbVar.c();
                } else {
                    nlbVar.p(true);
                }
            } else if (nlbVar.N0 != null && !nlbVar.M0 && nlbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (nlbVar.N0.d.canScrollVertically(-1) && nlbVar.L0)) {
                    nlbVar.d(!nlbVar.R1 && nlbVar.N0.getTranslationY() < ((float) nlbVar.N0.getPadding()));
                } else {
                    nlbVar.d(!nlbVar.R1 && f2 < 0.0f);
                }
            }
            nlbVar.M0 = false;
            nlbVar.X = false;
            nlbVar.Y = false;
            if (z && (blbVar = nlbVar.B0) != null) {
                blbVar.a();
            }
            return z;
        }
        z = false;
        nlbVar.M0 = false;
        nlbVar.X = false;
        nlbVar.Y = false;
        if (z) {
            blbVar.a();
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
        x2a x2aVar;
        skb skbVar;
        hed hedVar;
        fy4 fy4Var;
        float max;
        mlb mlbVar = this.a;
        nlb nlbVar = mlbVar.f0;
        ValueAnimator valueAnimator = nlbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || nlbVar.p2 != null || nlbVar.o2 != null || (((x2aVar = nlbVar.E0) != null && (x2aVar.y.i || x2aVar.M)) || nlbVar.P0.y0 || (((skbVar = nlbVar.C0) != null && skbVar.s) || mlbVar.b0 || (((hedVar = nlbVar.W0) != null && (hedVar.G || hedVar.H)) || nlbVar.H() || nlbVar.R1 || nlbVar.Q1 || nlbVar.g0 != 0)))) {
            return false;
        }
        if (!nlbVar.Y) {
            float f3 = mlbVar.d0 + f2;
            mlbVar.d0 = f3;
            if (!nlbVar.X && Math.abs(f3) >= bm.e) {
                blb blbVar = nlbVar.B0;
                if (blbVar != null) {
                    blbVar.a();
                }
                nlbVar.X = true;
            }
        }
        if (nlbVar.X) {
            int measuredHeight = (nlbVar.n.getMeasuredHeight() - ((int) (bm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + bm.m);
            fy4 fy4Var2 = nlbVar.N0;
            if (fy4Var2 != null) {
                float f4 = measuredHeight;
                if (fy4Var2.getTranslationY() < f4) {
                    mlbVar.c0 = nlbVar.N0.getTranslationY() - f4;
                    fy4Var = nlbVar.N0;
                    if (fy4Var != null && fy4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = mlbVar.c0 - f2;
                    mlbVar.c0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    mlbVar.c0 = max;
                    if (nlbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        mlbVar.c0 = max;
                    }
                    if (max < 0.0f) {
                        nlbVar.r.setTranslationY(max);
                        fy4 fy4Var3 = nlbVar.N0;
                        if (fy4Var3 != null) {
                            fy4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        nlbVar.r.setTranslationY(0.0f);
                        if (nlbVar.N0 == null) {
                            nlbVar.s(false);
                        }
                        nlbVar.N0.setTranslationY(measuredHeight + mlbVar.c0);
                    }
                }
            }
            mlbVar.c0 = nlbVar.r.a;
            fy4Var = nlbVar.N0;
            if (fy4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = mlbVar.c0 - f2;
            mlbVar.c0 = f52;
            max = Math.max(-measuredHeight, f52);
            mlbVar.c0 = max;
            if (nlbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!nlbVar.X) {
            float f6 = mlbVar.e0 + f;
            mlbVar.e0 = f6;
            if (!nlbVar.Y && Math.abs(f6) >= bm.e) {
                blb blbVar2 = nlbVar.B0;
                if (blbVar2 != null) {
                    blbVar2.a();
                }
                nlbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        skb skbVar = this.a.f0.C0;
        if (skbVar == null) {
            return false;
        }
        xu3 xu3Var = skbVar.O;
        if (xu3Var == null) {
            return true;
        }
        xu3Var.run();
        skbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nlb nlbVar = this.a.f0;
        nlbVar.X = false;
        nlbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!nlbVar.I() || motionEvent.getY() >= nlbVar.N0.h()) {
            return false;
        }
        nlbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
