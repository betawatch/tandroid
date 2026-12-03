// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class khb extends by4 {
    public final /* synthetic */ mhb a;

    public khb(mhb mhbVar) {
        this.a = mhbVar;
    }

    @Override // by4
    public final boolean a() {
        sgb sgbVar;
        nhb nhbVar = this.a.y0;
        if (nhbVar.g0 != 0 || (sgbVar = nhbVar.C0) == null || nhbVar.T1 || !sgbVar.isInited() || nhbVar.Q1 || nhbVar.P0.y0) {
            return false;
        }
        mz9 mz9Var = nhbVar.E0;
        return (mz9Var == null || !(mz9Var.y.i || mz9Var.M)) && !nhbVar.I() && nhbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        nhb nhbVar = this.a.y0;
        sgb sgbVar = nhbVar.C0;
        if (sgbVar == null || nhbVar.T1 || nhbVar.Q1 || !sgbVar.isInited() || nhbVar.g0 != 0 || nhbVar.P1 == -1) {
            return false;
        }
        nhbVar.C0.switchCamera();
        nhbVar.P0.d(180.0f);
        yg7.e1().edit().putBoolean("stories_camera", nhbVar.C0.isFrontface()).apply();
        if (nhbVar.q0()) {
            nhbVar.s.c(null);
            return true;
        }
        nhbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        sgb sgbVar = this.a.y0.C0;
        if (sgbVar == null) {
            return false;
        }
        sgbVar.O = null;
        sgbVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        mhb mhbVar = this.a;
        mhbVar.w0 = 0.0f;
        mhbVar.x0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        mz9 mz9Var;
        sgb sgbVar;
        iad iadVar;
        bhb bhbVar;
        mhb mhbVar = this.a;
        nhb nhbVar = mhbVar.y0;
        ValueAnimator valueAnimator = nhbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((mz9Var = nhbVar.E0) != null && (mz9Var.y.i || mz9Var.M)) || nhbVar.P0.y0 || (((sgbVar = nhbVar.C0) != null && sgbVar.s) || mhbVar.u0 || (((iadVar = nhbVar.W0) != null && (iadVar.G || iadVar.H)) || nhbVar.H())))) {
            return false;
        }
        boolean z = true;
        mhbVar.s0 = true;
        if (nhbVar.X) {
            if (Math.abs(nhbVar.r.a) >= ol.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && nhbVar.L <= 0.4f) {
                    nhbVar.c();
                } else {
                    nhbVar.p(true);
                }
            } else if (nhbVar.N0 != null && !nhbVar.M0 && nhbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (nhbVar.N0.d.canScrollVertically(-1) && nhbVar.L0)) {
                    nhbVar.d(!nhbVar.R1 && nhbVar.N0.getTranslationY() < ((float) nhbVar.N0.getPadding()));
                } else {
                    nhbVar.d(!nhbVar.R1 && f2 < 0.0f);
                }
            }
            nhbVar.M0 = false;
            nhbVar.X = false;
            nhbVar.Y = false;
            if (z && (bhbVar = nhbVar.B0) != null) {
                bhbVar.a();
            }
            return z;
        }
        z = false;
        nhbVar.M0 = false;
        nhbVar.X = false;
        nhbVar.Y = false;
        if (z) {
            bhbVar.a();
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
        mz9 mz9Var;
        sgb sgbVar;
        iad iadVar;
        zw4 zw4Var;
        float max;
        mhb mhbVar = this.a;
        nhb nhbVar = mhbVar.y0;
        ValueAnimator valueAnimator = nhbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || nhbVar.p2 != null || nhbVar.o2 != null || (((mz9Var = nhbVar.E0) != null && (mz9Var.y.i || mz9Var.M)) || nhbVar.P0.y0 || (((sgbVar = nhbVar.C0) != null && sgbVar.s) || mhbVar.u0 || (((iadVar = nhbVar.W0) != null && (iadVar.G || iadVar.H)) || nhbVar.H() || nhbVar.R1 || nhbVar.Q1 || nhbVar.g0 != 0)))) {
            return false;
        }
        if (!nhbVar.Y) {
            float f3 = mhbVar.w0 + f2;
            mhbVar.w0 = f3;
            if (!nhbVar.X && Math.abs(f3) >= ol.e) {
                bhb bhbVar = nhbVar.B0;
                if (bhbVar != null) {
                    bhbVar.a();
                }
                nhbVar.X = true;
            }
        }
        if (nhbVar.X) {
            int measuredHeight = (nhbVar.n.getMeasuredHeight() - ((int) (ol.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + ol.m);
            zw4 zw4Var2 = nhbVar.N0;
            if (zw4Var2 != null) {
                float f4 = measuredHeight;
                if (zw4Var2.getTranslationY() < f4) {
                    mhbVar.v0 = nhbVar.N0.getTranslationY() - f4;
                    zw4Var = nhbVar.N0;
                    if (zw4Var != null && zw4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = mhbVar.v0 - f2;
                    mhbVar.v0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    mhbVar.v0 = max;
                    if (nhbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        mhbVar.v0 = max;
                    }
                    if (max < 0.0f) {
                        nhbVar.r.setTranslationY(max);
                        zw4 zw4Var3 = nhbVar.N0;
                        if (zw4Var3 != null) {
                            zw4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        nhbVar.r.setTranslationY(0.0f);
                        if (nhbVar.N0 == null) {
                            nhbVar.s(false);
                        }
                        nhbVar.N0.setTranslationY(measuredHeight + mhbVar.v0);
                    }
                }
            }
            mhbVar.v0 = nhbVar.r.a;
            zw4Var = nhbVar.N0;
            if (zw4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = mhbVar.v0 - f2;
            mhbVar.v0 = f52;
            max = Math.max(-measuredHeight, f52);
            mhbVar.v0 = max;
            if (nhbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!nhbVar.X) {
            float f6 = mhbVar.x0 + f;
            mhbVar.x0 = f6;
            if (!nhbVar.Y && Math.abs(f6) >= ol.e) {
                bhb bhbVar2 = nhbVar.B0;
                if (bhbVar2 != null) {
                    bhbVar2.a();
                }
                nhbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        sgb sgbVar = this.a.y0.C0;
        if (sgbVar == null) {
            return false;
        }
        bu3 bu3Var = sgbVar.O;
        if (bu3Var == null) {
            return true;
        }
        bu3Var.run();
        sgbVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        nhb nhbVar = this.a.y0;
        nhbVar.X = false;
        nhbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!nhbVar.I() || motionEvent.getY() >= nhbVar.N0.h()) {
            return false;
        }
        nhbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
