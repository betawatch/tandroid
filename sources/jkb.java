// default package

import android.view.GestureDetector;
import android.view.MotionEvent;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jkb implements GestureDetector.OnGestureListener {
    public final /* synthetic */ zkb a;

    public jkb(zkb zkbVar) {
        this.a = zkbVar;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        zkb zkbVar = this.a;
        zkbVar.g1 = false;
        return !zkbVar.v(zkbVar.s, motionEvent.getX(), motionEvent.getY(), false);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        zkb zkbVar = this.a;
        if (zkbVar.a0 != 0.0f && zkbVar.u1 == null && f2 < -1000.0f && !zkbVar.b0) {
            zkbVar.b0 = true;
            try {
                zkbVar.s.performHapticFeedback(3);
            } catch (Exception unused) {
            }
            zkbVar.R();
        }
        if (zkbVar.f0 != 0.0f) {
            if (f2 < -1000.0f) {
                zkbVar.k(true);
            } else if (f2 > 1000.0f) {
                zkbVar.k(false);
            } else {
                zkbVar.k(zkbVar.x.f > 0.5f);
            }
        }
        zkbVar.g1 = true;
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        float f3;
        e41 e41Var;
        zkb zkbVar = this.a;
        if (!zkbVar.k0) {
            return false;
        }
        if (zkbVar.m0) {
            zkbVar.a0 += f2;
            float M = bm.M(200.0f);
            if (zkbVar.a0 > M && !zkbVar.b0) {
                zkbVar.b0 = true;
                zkbVar.R();
                try {
                    zkbVar.s.performHapticFeedback(3);
                } catch (Exception unused) {
                }
            }
            zkbVar.e0 = Utilities.i(zkbVar.a0 / M, 1.0f, 0.0f);
            if (zkbVar.o0.getCurrentPeerView() != null) {
                zkbVar.o0.getCurrentPeerView().invalidate();
            }
            if (zkbVar.a0 < 0.0f) {
                zkbVar.a0 = 0.0f;
                zkbVar.m0 = false;
            }
            return true;
        }
        if (zkbVar.d0) {
            float f4 = zkbVar.f0;
            if (f4 <= zkbVar.x.c || f2 <= 0.0f) {
                zkbVar.f0 = f4 + f2;
            } else {
                zkbVar.f0 = (0.05f * f2) + f4;
            }
            nkb nkbVar = zkbVar.s;
            e41 e41Var2 = e41.x;
            if (e41Var2 != null && e41Var2.h == nkbVar) {
                e41Var2.b();
            }
            if (zkbVar.o0.getCurrentPeerView() != null) {
                zkbVar.o0.getCurrentPeerView().invalidate();
            }
            zkbVar.w.invalidate();
            if (zkbVar.f0 < 0.0f) {
                zkbVar.f0 = 0.0f;
                zkbVar.d0 = false;
            }
            return true;
        }
        if (zkbVar.W > 0.8f) {
            float f5 = -f2;
            if ((f5 > 0.0f && zkbVar.X > 0.0f) || (f5 < 0.0f && zkbVar.X < 0.0f)) {
                f3 = 0.3f;
                zkbVar.X -= f2 * f3;
                nkb nkbVar2 = zkbVar.s;
                e41Var = e41.x;
                if (e41Var != null && e41Var.h == nkbVar2) {
                    e41Var.b();
                }
                zkbVar.V();
                return true;
            }
        }
        f3 = 0.6f;
        zkbVar.X -= f2 * f3;
        nkb nkbVar22 = zkbVar.s;
        e41Var = e41.x;
        if (e41Var != null) {
            e41Var.b();
        }
        zkbVar.V();
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        ie8 currentPeerView;
        zkb zkbVar = this.a;
        if (zkbVar.f0 == 0.0f && zkbVar.g0) {
            if (zkbVar.y || zkbVar.L0 || zkbVar.m1 || zkbVar.i1 || zkbVar.j1) {
                pkb pkbVar = zkbVar.o0;
                if (pkbVar != null && (currentPeerView = pkbVar.getCurrentPeerView()) != null) {
                    currentPeerView.c0();
                }
            } else {
                ie8 w = zkbVar.w();
                if (w == null || !w.o1.f) {
                    boolean z = motionEvent.getX() > ((float) zkbVar.w.getMeasuredWidth()) * 0.33f;
                    ie8 currentPeerView2 = zkbVar.o0.getCurrentPeerView();
                    if (currentPeerView2 != null && !currentPeerView2.T0(z)) {
                        if (zkbVar.o0.E(z)) {
                            pkb pkbVar2 = zkbVar.o0;
                            pkbVar2.M0 = true;
                            pkbVar2.onTouchEvent(MotionEvent.obtain(0L, 0L, 3, 0.0f, 0.0f, 0));
                            fsa fsaVar = pkbVar2.N0;
                            bm.r(fsaVar);
                            bm.g3(fsaVar, 150L);
                            return false;
                        }
                        if (z) {
                            zkbVar.o(true);
                            return false;
                        }
                        ykb ykbVar = zkbVar.A0;
                        if (ykbVar != null) {
                            ykbVar.loopBack();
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
