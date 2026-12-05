// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class ejb implements GestureDetector.OnGestureListener {
    public final /* synthetic */ ujb a;

    public ejb(ujb ujbVar) {
        this.a = ujbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ujb ujbVar = this.a;
        ujbVar.g1 = false;
        return !ujbVar.v(ujbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ujb ujbVar = this.a;
        if (ujbVar.a0 != 0.0f && ujbVar.u1 == null && f2 < -1000.0f && !ujbVar.b0) {
            ujbVar.b0 = true;
            try {
                ujbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            ujbVar.R();
        }
        if (ujbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                ujbVar.k(true);
            } else if (f2 > 1000.0f) {
                ujbVar.k(false);
            } else {
                ujbVar.k(ujbVar.x.f > 0.5f);
            }
        }
        ujbVar.g1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        u31 u31Var;
        ujb ujbVar = this.a;
        if (!ujbVar.k0) {
            return false;
        }
        if (ujbVar.m0) {
            ujbVar.a0 += f2;
            float M = pl.M(200.0f);
            if (ujbVar.a0 > M && !ujbVar.b0) {
                ujbVar.b0 = true;
                ujbVar.R();
                try {
                    ujbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            ujbVar.e0 = Utilities.i(ujbVar.a0 / M, 1.0f, 0.0f);
            if (ujbVar.o0.getCurrentPeerView() != null) {
                ujbVar.o0.getCurrentPeerView().invalidate();
            }
            if (ujbVar.a0 < 0.0f) {
                ujbVar.a0 = 0.0f;
                ujbVar.m0 = false;
            }
            return true;
        }
        if (ujbVar.d0) {
            float f4 = ujbVar.f0;
            if (f4 <= ujbVar.x.c || f2 <= 0.0f) {
                ujbVar.f0 = f4 + f2;
            } else {
                ujbVar.f0 = (0.05f * f2) + f4;
            }
            ijb ijbVar = ujbVar.s;
            u31 u31Var2 = u31.x;
            if (u31Var2 != null && u31Var2.h == ijbVar) {
                u31Var2.b();
            }
            if (ujbVar.o0.getCurrentPeerView() != null) {
                ujbVar.o0.getCurrentPeerView().invalidate();
            }
            ujbVar.w.invalidate();
            if (ujbVar.f0 < 0.0f) {
                ujbVar.f0 = 0.0f;
                ujbVar.d0 = false;
            }
            return true;
        }
        if (ujbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && ujbVar.X > 0.0f) || (f5 < 0.0f && ujbVar.X < 0.0f)) {
                f3 = 0.3f;
                ujbVar.X -= f2 * f3;
                ijb ijbVar2 = ujbVar.s;
                u31Var = u31.x;
                if (u31Var != null && u31Var.h == ijbVar2) {
                    u31Var.b();
                }
                ujbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        ujbVar.X -= f2 * f3;
        ijb ijbVar22 = ujbVar.s;
        u31Var = u31.x;
        if (u31Var != null) {
            u31Var.b();
        }
        ujbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        wc8 currentPeerView;
        ujb ujbVar = this.a;
        if (ujbVar.f0 == 0.0f && ujbVar.g0) {
            if (ujbVar.y || ujbVar.L0 || ujbVar.m1 || ujbVar.i1 || ujbVar.j1) {
                kjb kjbVar = ujbVar.o0;
                if (kjbVar != null && (currentPeerView = kjbVar.getCurrentPeerView()) != null) {
                    currentPeerView.k0();
                }
            } else {
                wc8 x = ujbVar.x();
                if (x == null || !x.I1.f) {
                    boolean z = motionEvent.getX() > ((float) ujbVar.w.getMeasuredWidth()) * 0.33f;
                    wc8 currentPeerView2 = ujbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.b1(z)) {
                        if (ujbVar.o0.E(z)) {
                            kjb kjbVar2 = ujbVar.o0;
                            kjbVar2.M0 = true;
                            kjbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            wqa wqaVar = kjbVar2.N0;
                            pl.r(wqaVar);
                            pl.f3(wqaVar, 150L);
                            return false;
                        }
                        if (z) {
                            ujbVar.o(true);
                            return false;
                        }
                        tjb tjbVar = ujbVar.A0;
                        if (tjbVar != null) {
                            tjbVar.loopBack();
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
