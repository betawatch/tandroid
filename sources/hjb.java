// default package

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class hjb extends ry4 {
    public final /* synthetic */ jjb a;

    public hjb(jjb jjbVar) {
        this.a = jjbVar;
    }

    @Override // ry4
    public final boolean a() {
        pib pibVar;
        kjb kjbVar = this.a.e0;
        if (kjbVar.g0 != 0 || (pibVar = kjbVar.C0) == null || kjbVar.T1 || !pibVar.isInited() || kjbVar.Q1 || kjbVar.P0.y0) {
            return false;
        }
        f1a f1aVar = kjbVar.E0;
        return (f1aVar == null || !(f1aVar.y.i || f1aVar.M)) && !kjbVar.I() && kjbVar.q2 == null;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        kjb kjbVar = this.a.e0;
        pib pibVar = kjbVar.C0;
        if (pibVar == null || kjbVar.T1 || kjbVar.Q1 || !pibVar.isInited() || kjbVar.g0 != 0 || kjbVar.P1 == -1) {
            return false;
        }
        kjbVar.C0.switchCamera();
        kjbVar.P0.d(180.0f);
        qh7.e1().edit().putBoolean("stories_camera", kjbVar.C0.isFrontface()).apply();
        if (kjbVar.q0()) {
            kjbVar.s.c(null);
            return true;
        }
        kjbVar.s.d();
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        pib pibVar = this.a.e0.C0;
        if (pibVar == null) {
            return false;
        }
        pibVar.O = null;
        pibVar.L = -1L;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        jjb jjbVar = this.a;
        jjbVar.c0 = 0.0f;
        jjbVar.d0 = 0.0f;
        return false;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        f1a f1aVar;
        pib pibVar;
        dcd dcdVar;
        yib yibVar;
        jjb jjbVar = this.a;
        kjb kjbVar = jjbVar.e0;
        ValueAnimator valueAnimator = kjbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || (((f1aVar = kjbVar.E0) != null && (f1aVar.y.i || f1aVar.M)) || kjbVar.P0.y0 || (((pibVar = kjbVar.C0) != null && pibVar.s) || jjbVar.a0 || (((dcdVar = kjbVar.W0) != null && (dcdVar.G || dcdVar.H)) || kjbVar.H())))) {
            return false;
        }
        boolean z = true;
        jjbVar.V = true;
        if (kjbVar.X) {
            if (Math.abs(kjbVar.r.a) >= ul.M(1.0f)) {
                if ((f2 <= 0.0f || Math.abs(f2) <= 2000.0f || Math.abs(f2) <= Math.abs(f)) && kjbVar.L <= 0.4f) {
                    kjbVar.c();
                } else {
                    kjbVar.p(true);
                }
            } else if (kjbVar.N0 != null && !kjbVar.M0 && kjbVar.P1 != -1) {
                if (Math.abs(f2) <= 200.0f || (kjbVar.N0.d.canScrollVertically(-1) && kjbVar.L0)) {
                    kjbVar.d(!kjbVar.R1 && kjbVar.N0.getTranslationY() < ((float) kjbVar.N0.getPadding()));
                } else {
                    kjbVar.d(!kjbVar.R1 && f2 < 0.0f);
                }
            }
            kjbVar.M0 = false;
            kjbVar.X = false;
            kjbVar.Y = false;
            if (z && (yibVar = kjbVar.B0) != null) {
                yibVar.a();
            }
            return z;
        }
        z = false;
        kjbVar.M0 = false;
        kjbVar.X = false;
        kjbVar.Y = false;
        if (z) {
            yibVar.a();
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
        f1a f1aVar;
        pib pibVar;
        dcd dcdVar;
        px4 px4Var;
        float max;
        jjb jjbVar = this.a;
        kjb kjbVar = jjbVar.e0;
        ValueAnimator valueAnimator = kjbVar.F;
        if ((valueAnimator != null && valueAnimator.isRunning()) || kjbVar.p2 != null || kjbVar.o2 != null || (((f1aVar = kjbVar.E0) != null && (f1aVar.y.i || f1aVar.M)) || kjbVar.P0.y0 || (((pibVar = kjbVar.C0) != null && pibVar.s) || jjbVar.a0 || (((dcdVar = kjbVar.W0) != null && (dcdVar.G || dcdVar.H)) || kjbVar.H() || kjbVar.R1 || kjbVar.Q1 || kjbVar.g0 != 0)))) {
            return false;
        }
        if (!kjbVar.Y) {
            float f3 = jjbVar.c0 + f2;
            jjbVar.c0 = f3;
            if (!kjbVar.X && Math.abs(f3) >= ul.e) {
                yib yibVar = kjbVar.B0;
                if (yibVar != null) {
                    yibVar.a();
                }
                kjbVar.X = true;
            }
        }
        if (kjbVar.X) {
            int measuredHeight = (kjbVar.n.getMeasuredHeight() - ((int) (ul.q.y * 0.35f))) - (a.getCurrentActionBarHeight() + ul.m);
            px4 px4Var2 = kjbVar.N0;
            if (px4Var2 != null) {
                float f4 = measuredHeight;
                if (px4Var2.getTranslationY() < f4) {
                    jjbVar.b0 = kjbVar.N0.getTranslationY() - f4;
                    px4Var = kjbVar.N0;
                    if (px4Var != null && px4Var.d.canScrollVertically(-1)) {
                        f2 = Math.max(0.0f, f2);
                    }
                    float f5 = jjbVar.b0 - f2;
                    jjbVar.b0 = f5;
                    max = Math.max(-measuredHeight, f5);
                    jjbVar.b0 = max;
                    if (kjbVar.g0 == 1) {
                        max = Math.max(0.0f, max);
                        jjbVar.b0 = max;
                    }
                    if (max < 0.0f) {
                        kjbVar.r.setTranslationY(max);
                        px4 px4Var3 = kjbVar.N0;
                        if (px4Var3 != null) {
                            px4Var3.setTranslationY(measuredHeight);
                        }
                    } else {
                        kjbVar.r.setTranslationY(0.0f);
                        if (kjbVar.N0 == null) {
                            kjbVar.s(false);
                        }
                        kjbVar.N0.setTranslationY(measuredHeight + jjbVar.b0);
                    }
                }
            }
            jjbVar.b0 = kjbVar.r.a;
            px4Var = kjbVar.N0;
            if (px4Var != null) {
                f2 = Math.max(0.0f, f2);
            }
            float f52 = jjbVar.b0 - f2;
            jjbVar.b0 = f52;
            max = Math.max(-measuredHeight, f52);
            jjbVar.b0 = max;
            if (kjbVar.g0 == 1) {
            }
            if (max < 0.0f) {
            }
        }
        if (!kjbVar.X) {
            float f6 = jjbVar.d0 + f;
            jjbVar.d0 = f6;
            if (!kjbVar.Y && Math.abs(f6) >= ul.e) {
                yib yibVar2 = kjbVar.B0;
                if (yibVar2 != null) {
                    yibVar2.a();
                }
                kjbVar.Y = true;
            }
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        pib pibVar = this.a.e0.C0;
        if (pibVar == null) {
            return false;
        }
        hu3 hu3Var = pibVar.O;
        if (hu3Var == null) {
            return true;
        }
        hu3Var.run();
        pibVar.O = null;
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        kjb kjbVar = this.a.e0;
        kjbVar.X = false;
        kjbVar.Y = false;
        if (!a() && onSingleTapConfirmed(motionEvent)) {
            return true;
        }
        if (!kjbVar.I() || motionEvent.getY() >= kjbVar.N0.h()) {
            return false;
        }
        kjbVar.d(false);
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
