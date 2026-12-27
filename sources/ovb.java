// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class ovb implements GestureDetector.OnGestureListener {
    public final /* synthetic */ ewb a;

    public ovb(ewb ewbVar) {
        this.a = ewbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ewb ewbVar = this.a;
        ewbVar.j1 = false;
        return !ewbVar.v(ewbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ewb ewbVar = this.a;
        if (ewbVar.d0 != 0.0f && ewbVar.x1 == null && f2 < -1000.0f && !ewbVar.e0) {
            ewbVar.e0 = true;
            try {
                ewbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            ewbVar.R();
        }
        if (ewbVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                ewbVar.k(true);
            } else if (f2 > 1000.0f) {
                ewbVar.k(false);
            } else {
                ewbVar.k(ewbVar.x.f > 0.5f);
            }
        }
        ewbVar.j1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        q51 q51Var;
        ewb ewbVar = this.a;
        if (!ewbVar.n0) {
            return false;
        }
        if (ewbVar.p0) {
            ewbVar.d0 += f2;
            float M = an.M(200.0f);
            if (ewbVar.d0 > M && !ewbVar.e0) {
                ewbVar.e0 = true;
                ewbVar.R();
                try {
                    ewbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            ewbVar.h0 = Utilities.i(ewbVar.d0 / M, 1.0f, 0.0f);
            if (ewbVar.r0.getCurrentPeerView() != null) {
                ewbVar.r0.getCurrentPeerView().invalidate();
            }
            if (ewbVar.d0 < 0.0f) {
                ewbVar.d0 = 0.0f;
                ewbVar.p0 = false;
            }
            return true;
        }
        if (ewbVar.g0) {
            float f4 = ewbVar.i0;
            if (f4 <= ewbVar.x.c || f2 <= 0.0f) {
                ewbVar.i0 = f4 + f2;
            } else {
                ewbVar.i0 = (0.05f * f2) + f4;
            }
            svb svbVar = ewbVar.s;
            q51 q51Var2 = q51.x;
            if (q51Var2 != null && q51Var2.h == svbVar) {
                q51Var2.b();
            }
            if (ewbVar.r0.getCurrentPeerView() != null) {
                ewbVar.r0.getCurrentPeerView().invalidate();
            }
            ewbVar.w.invalidate();
            if (ewbVar.i0 < 0.0f) {
                ewbVar.i0 = 0.0f;
                ewbVar.g0 = false;
            }
            return true;
        }
        if (ewbVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && ewbVar.a0 > 0.0f) || (f5 < 0.0f && ewbVar.a0 < 0.0f)) {
                f3 = 0.3f;
                ewbVar.a0 -= f2 * f3;
                svb svbVar2 = ewbVar.s;
                q51Var = q51.x;
                if (q51Var != null && q51Var.h == svbVar2) {
                    q51Var.b();
                }
                ewbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        ewbVar.a0 -= f2 * f3;
        svb svbVar22 = ewbVar.s;
        q51Var = q51.x;
        if (q51Var != null) {
            q51Var.b();
        }
        ewbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fn8 currentPeerView;
        ewb ewbVar = this.a;
        if (ewbVar.i0 == 0.0f && ewbVar.j0) {
            if (ewbVar.y || ewbVar.O0 || ewbVar.p1 || ewbVar.l1 || ewbVar.m1) {
                uvb uvbVar = ewbVar.r0;
                if (uvbVar != null && (currentPeerView = uvbVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                fn8 x = ewbVar.x();
                if (x == null || !x.s1.f) {
                    boolean z = motionEvent.getX() > ((float) ewbVar.w.getMeasuredWidth()) * 0.33f;
                    fn8 currentPeerView2 = ewbVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (ewbVar.r0.E(z)) {
                            uvb uvbVar2 = ewbVar.r0;
                            uvbVar2.P0 = true;
                            uvbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            d3b d3bVar = uvbVar2.Q0;
                            an.r(d3bVar);
                            an.i3(d3bVar, 150L);
                            return false;
                        }
                        if (z) {
                            ewbVar.o(true);
                            return false;
                        }
                        dwb dwbVar = ewbVar.D0;
                        if (dwbVar != null) {
                            dwbVar.loopBack();
                            return false;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
