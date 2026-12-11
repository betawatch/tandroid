// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ekb implements GestureDetector.OnGestureListener {
    public final /* synthetic */ ukb a;

    public ekb(ukb ukbVar) {
        this.a = ukbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        ukb ukbVar = this.a;
        ukbVar.g1 = false;
        return !ukbVar.v(ukbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        ukb ukbVar = this.a;
        if (ukbVar.a0 != 0.0f && ukbVar.u1 == null && f2 < -1000.0f && !ukbVar.b0) {
            ukbVar.b0 = true;
            try {
                ukbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            ukbVar.R();
        }
        if (ukbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                ukbVar.k(true);
            } else if (f2 > 1000.0f) {
                ukbVar.k(false);
            } else {
                ukbVar.k(ukbVar.x.f > 0.5f);
            }
        }
        ukbVar.g1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        e41 e41Var;
        ukb ukbVar = this.a;
        if (!ukbVar.k0) {
            return false;
        }
        if (ukbVar.m0) {
            ukbVar.a0 += f2;
            float M = am.M(200.0f);
            if (ukbVar.a0 > M && !ukbVar.b0) {
                ukbVar.b0 = true;
                ukbVar.R();
                try {
                    ukbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            ukbVar.e0 = Utilities.i(ukbVar.a0 / M, 1.0f, 0.0f);
            if (ukbVar.o0.getCurrentPeerView() != null) {
                ukbVar.o0.getCurrentPeerView().invalidate();
            }
            if (ukbVar.a0 < 0.0f) {
                ukbVar.a0 = 0.0f;
                ukbVar.m0 = false;
            }
            return true;
        }
        if (ukbVar.d0) {
            float f4 = ukbVar.f0;
            if (f4 <= ukbVar.x.c || f2 <= 0.0f) {
                ukbVar.f0 = f4 + f2;
            } else {
                ukbVar.f0 = (0.05f * f2) + f4;
            }
            ikb ikbVar = ukbVar.s;
            e41 e41Var2 = e41.x;
            if (e41Var2 != null && e41Var2.h == ikbVar) {
                e41Var2.b();
            }
            if (ukbVar.o0.getCurrentPeerView() != null) {
                ukbVar.o0.getCurrentPeerView().invalidate();
            }
            ukbVar.w.invalidate();
            if (ukbVar.f0 < 0.0f) {
                ukbVar.f0 = 0.0f;
                ukbVar.d0 = false;
            }
            return true;
        }
        if (ukbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && ukbVar.X > 0.0f) || (f5 < 0.0f && ukbVar.X < 0.0f)) {
                f3 = 0.3f;
                ukbVar.X -= f2 * f3;
                ikb ikbVar2 = ukbVar.s;
                e41Var = e41.x;
                if (e41Var != null && e41Var.h == ikbVar2) {
                    e41Var.b();
                }
                ukbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        ukbVar.X -= f2 * f3;
        ikb ikbVar22 = ukbVar.s;
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.b();
        }
        ukbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        zd8 currentPeerView;
        ukb ukbVar = this.a;
        if (ukbVar.f0 == 0.0f && ukbVar.g0) {
            if (ukbVar.y || ukbVar.L0 || ukbVar.m1 || ukbVar.i1 || ukbVar.j1) {
                kkb kkbVar = ukbVar.o0;
                if (kkbVar != null && (currentPeerView = kkbVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                zd8 w = ukbVar.w();
                if (w == null || !w.o1.f) {
                    boolean z = motionEvent.getX() > ((float) ukbVar.w.getMeasuredWidth()) * 0.33f;
                    zd8 currentPeerView2 = ukbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (ukbVar.o0.E(z)) {
                            kkb kkbVar2 = ukbVar.o0;
                            kkbVar2.M0 = true;
                            kkbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            osa osaVar = kkbVar2.N0;
                            am.r(osaVar);
                            am.g3(osaVar, 150L);
                            return false;
                        }
                        if (z) {
                            ukbVar.o(true);
                            return false;
                        }
                        tkb tkbVar = ukbVar.A0;
                        if (tkbVar != null) {
                            tkbVar.loopBack();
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
