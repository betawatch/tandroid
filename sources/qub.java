// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class qub implements GestureDetector.OnGestureListener {
    public final /* synthetic */ gvb a;

    public qub(gvb gvbVar) {
        this.a = gvbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        gvb gvbVar = this.a;
        gvbVar.j1 = false;
        return !gvbVar.v(gvbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        gvb gvbVar = this.a;
        if (gvbVar.d0 != 0.0f && gvbVar.x1 == null && f2 < -1000.0f && !gvbVar.e0) {
            gvbVar.e0 = true;
            try {
                gvbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            gvbVar.R();
        }
        if (gvbVar.i0 != 0.0f) {
            if (f2 < -1000.0f) {
                gvbVar.k(true);
            } else if (f2 > 1000.0f) {
                gvbVar.k(false);
            } else {
                gvbVar.k(gvbVar.x.f > 0.5f);
            }
        }
        gvbVar.j1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        p51 p51Var;
        gvb gvbVar = this.a;
        if (!gvbVar.n0) {
            return false;
        }
        if (gvbVar.p0) {
            gvbVar.d0 += f2;
            float M = an.M(200.0f);
            if (gvbVar.d0 > M && !gvbVar.e0) {
                gvbVar.e0 = true;
                gvbVar.R();
                try {
                    gvbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            gvbVar.h0 = Utilities.i(gvbVar.d0 / M, 1.0f, 0.0f);
            if (gvbVar.r0.getCurrentPeerView() != null) {
                gvbVar.r0.getCurrentPeerView().invalidate();
            }
            if (gvbVar.d0 < 0.0f) {
                gvbVar.d0 = 0.0f;
                gvbVar.p0 = false;
            }
            return true;
        }
        if (gvbVar.g0) {
            float f4 = gvbVar.i0;
            if (f4 <= gvbVar.x.c || f2 <= 0.0f) {
                gvbVar.i0 = f4 + f2;
            } else {
                gvbVar.i0 = (0.05f * f2) + f4;
            }
            uub uubVar = gvbVar.s;
            p51 p51Var2 = p51.x;
            if (p51Var2 != null && p51Var2.h == uubVar) {
                p51Var2.b();
            }
            if (gvbVar.r0.getCurrentPeerView() != null) {
                gvbVar.r0.getCurrentPeerView().invalidate();
            }
            gvbVar.w.invalidate();
            if (gvbVar.i0 < 0.0f) {
                gvbVar.i0 = 0.0f;
                gvbVar.g0 = false;
            }
            return true;
        }
        if (gvbVar.Z > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && gvbVar.a0 > 0.0f) || (f5 < 0.0f && gvbVar.a0 < 0.0f)) {
                f3 = 0.3f;
                gvbVar.a0 -= f2 * f3;
                uub uubVar2 = gvbVar.s;
                p51Var = p51.x;
                if (p51Var != null && p51Var.h == uubVar2) {
                    p51Var.b();
                }
                gvbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        gvbVar.a0 -= f2 * f3;
        uub uubVar22 = gvbVar.s;
        p51Var = p51.x;
        if (p51Var != null) {
            p51Var.b();
        }
        gvbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        fm8 currentPeerView;
        gvb gvbVar = this.a;
        if (gvbVar.i0 == 0.0f && gvbVar.j0) {
            if (gvbVar.y || gvbVar.O0 || gvbVar.p1 || gvbVar.l1 || gvbVar.m1) {
                wub wubVar = gvbVar.r0;
                if (wubVar != null && (currentPeerView = wubVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                fm8 x = gvbVar.x();
                if (x == null || !x.s1.f) {
                    boolean z = motionEvent.getX() > ((float) gvbVar.w.getMeasuredWidth()) * 0.33f;
                    fm8 currentPeerView2 = gvbVar.r0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (gvbVar.r0.E(z)) {
                            wub wubVar2 = gvbVar.r0;
                            wubVar2.P0 = true;
                            wubVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            e2b e2bVar = wubVar2.Q0;
                            an.r(e2bVar);
                            an.i3(e2bVar, 150L);
                            return false;
                        }
                        if (z) {
                            gvbVar.o(true);
                            return false;
                        }
                        fvb fvbVar = gvbVar.D0;
                        if (fvbVar != null) {
                            fvbVar.loopBack();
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
