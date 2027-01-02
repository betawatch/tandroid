// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class c9b extends cw4 {
    public final /* synthetic */ d9b a;

    public c9b(d9b d9bVar) {
        this.a = d9bVar;
    }

    @Override // cw4
    public final boolean a() {
        k8b k8bVar;
        e9b e9bVar = this.a.i0;
        if (e9bVar.j0 != 0 || (k8bVar = e9bVar.F0) == null || e9bVar.W1 || !k8bVar.isInited() || e9bVar.T1 || e9bVar.S0.B0) {
            return false;
        }
        wt9 wt9Var = e9bVar.H0;
        return (wt9Var == null || !(wt9Var.y.i || wt9Var.P)) && !e9bVar.I() && e9bVar.t2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        e9b e9bVar = this.a.i0;
        k8b k8bVar = e9bVar.F0;
        if (k8bVar == null || e9bVar.W1 || e9bVar.T1 || !k8bVar.isInited() || e9bVar.j0 != 0 || e9bVar.S1 == -1) {
            return false;
        }
        e9bVar.F0.switchCamera();
        e9bVar.S0.d(180.0f);
        rd7.g1().edit().putBoolean("stories_camera", e9bVar.F0.isFrontface()).apply();
        if (e9bVar.q0()) {
            e9bVar.s.c(null);
            return true;
        }
        e9bVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        k8b k8bVar = this.a.i0.F0;
        if (k8bVar == null) {
            return false;
        }
        k8bVar.R = null;
        k8bVar.O = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        d9b d9bVar = this.a;
        d9bVar.g0 = 0.0f;
        d9bVar.h0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        wt9 wt9Var;
        k8b k8bVar;
        qcg qcgVar;
        t8b t8bVar;
        d9b d9bVar = this.a;
        e9b e9bVar = d9bVar.i0;
        ValueAnimator valueAnimator = e9bVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((wt9Var = e9bVar.H0) != null && (wt9Var.y.i || wt9Var.P)) || e9bVar.S0.B0 || (((k8bVar = e9bVar.F0) != null && k8bVar.s) || d9bVar.e0 || (((qcgVar = e9bVar.Z0) != null && (qcgVar.J || qcgVar.K)) || e9bVar.H())))) {
            return false;
        }
        boolean z = true;
        d9bVar.c0 = true;
        if (e9bVar.a0) {
            if (Math.abs(e9bVar.r.a) >= pm.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && e9bVar.O <= 0.4f) {
                    e9bVar.c();
                } else {
                    e9bVar.p(true);
                }
            } else if (e9bVar.Q0 != null && !e9bVar.P0 && e9bVar.S1 != -1) {
                if (Math.abs(f2) <= 200.0f || (e9bVar.Q0.d.canScrollVertically(-1) && e9bVar.O0)) {
                    e9bVar.d(!e9bVar.U1 && e9bVar.Q0.getTranslationY() < ((float) e9bVar.Q0.getPadding()));
                } else {
                    e9bVar.d(!e9bVar.U1 && f2 < 0.0f);
                }
            }
            e9bVar.P0 = false;
            e9bVar.a0 = false;
            e9bVar.b0 = false;
            if (z && (t8bVar = e9bVar.E0) != null) {
                t8bVar.a();
            }
            return z;
        }
        z = false;
        e9bVar.P0 = false;
        e9bVar.a0 = false;
        e9bVar.b0 = false;
        if (z) {
            t8bVar.a();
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
        wt9 wt9Var;
        k8b k8bVar;
        qcg qcgVar;
        av4 av4Var;
        float max;
        d9b d9bVar = this.a;
        e9b e9bVar = d9bVar.i0;
        ValueAnimator valueAnimator = e9bVar.I;
        if ((valueAnimator != null && valueAnimator.isRunning()) || e9bVar.s2 != null || e9bVar.r2 != null || (((wt9Var = e9bVar.H0) != null && (wt9Var.y.i || wt9Var.P)) || e9bVar.S0.B0 || (((k8bVar = e9bVar.F0) != null && k8bVar.s) || d9bVar.e0 || (((qcgVar = e9bVar.Z0) != null && (qcgVar.J || qcgVar.K)) || e9bVar.H() || e9bVar.U1 || e9bVar.T1 || e9bVar.j0 != 0)))) {
            return false;
        }
        if (!e9bVar.b0) {
            float f3 = d9bVar.g0 + f2;
            d9bVar.g0 = f3;
            if (!e9bVar.a0 && Math.abs(f3) >= pm.e) {
                t8b t8bVar = e9bVar.E0;
                if (t8bVar != null) {
                    t8bVar.a();
                }
                e9bVar.a0 = true;
            }
        }
        if (e9bVar.a0) {
            int measuredHeight = (e9bVar.n.getMeasuredHeight() - ((int) (pm.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + pm.m);
            av4 av4Var2 = e9bVar.Q0;
            if (av4Var2 != null) {
                float f4 = measuredHeight;
                if (av4Var2.getTranslationY() < f4) {
                    d9bVar.f0 = e9bVar.Q0.getTranslationY() - f4;
                    av4Var = e9bVar.Q0;
                    if (av4Var != null && av4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = d9bVar.f0 - f2;
                    d9bVar.f0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    d9bVar.f0 = max;
                    if (e9bVar.j0 == 1) {
                        max = Math.max(0.0f, max);
                        d9bVar.f0 = max;
                    }
                    if (max < 0.0f) {
                        e9bVar.r.setTranslationY(max);
                        av4 av4Var3 = e9bVar.Q0;
                        if (av4Var3 != null) {
                            av4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        e9bVar.r.setTranslationY(0.0f);
                        if (e9bVar.Q0 == null) {
                            e9bVar.s(false);
                        }
                        e9bVar.Q0.setTranslationY(measuredHeight + d9bVar.f0);
                    }
                }
            }
            d9bVar.f0 = e9bVar.r.a;
            av4Var = e9bVar.Q0;
            if (av4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = d9bVar.f0 - f2;
            d9bVar.f0 = f52;
            max = Math.max(-measuredHeight, f52);
            d9bVar.f0 = max;
            if (e9bVar.j0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!e9bVar.a0) {
            float f6 = d9bVar.h0 + f;
            d9bVar.h0 = f6;
            if (!e9bVar.b0 && Math.abs(f6) >= pm.e) {
                t8b t8bVar2 = e9bVar.E0;
                if (t8bVar2 != null) {
                    t8bVar2.a();
                }
                e9bVar.b0 = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        k8b k8bVar = this.a.i0.F0;
        if (k8bVar == null) {
            return false;
        }
        ps3 ps3Var = k8bVar.R;
        if (ps3Var == null) {
            return true;
        }
        ps3Var.run();
        k8bVar.R = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        e9b e9bVar = this.a.i0;
        e9bVar.a0 = false;
        e9bVar.b0 = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!e9bVar.I() || motionEvent.getY() >= e9bVar.Q0.h()) {
            return false;
        }
        e9bVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
